const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_sacred_123";
const BOB_UID = "bob_sacred_456";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

// --- JOURNAL ENTRIES ---

test("Unauthenticated user cannot read or write journalEntries", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("journalEntries").get()
  );
  await assertFails(
    unauthDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("journalEntries")
      .doc("entry_1")
      .set({
        userId: ALICE_UID,
        title: "Unauthorized",
        content: "Should fail",
        category: "GRATITUDE",
        mood: "PEACEFUL",
        familyShared: false,
        createdAt: new Date(Date.now() - 1000),
        updatedAt: new Date(Date.now() - 1000),
      })
  );
});

test("Owner can create, list, partial update, and delete journalEntries", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 10000);
  const col = aliceDb.collection("users").doc(ALICE_UID).collection("journalEntries");

  await assertSucceeds(
    col.doc("entry_1").set({
      userId: ALICE_UID,
      title: "Morning Gratitude for Creation",
      content: "Thankful for the sunrise, birdsong, and peaceful breakfast with family.",
      category: "EARTH_CARE",
      mood: "GRATEFUL",
      scriptureRef: "Psalm 24:1",
      familyShared: true,
      createdAt: created,
      updatedAt: created,
    })
  );

  // List matches Kotlin query: collection("users").document(uid).collection("journalEntries").orderBy("createdAt", DESCENDING)
  await assertSucceeds(col.orderBy("createdAt", "desc").get());

  // Partial update preserving createdAt and userId
  await assertSucceeds(
    col.doc("entry_1").update({
      title: "Morning Gratitude & Stewardship",
      content: "Planted lavender together and prayed the Canticle of the Sun.",
      category: "FAMILY",
      mood: "JOYFUL",
      familyShared: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject mutating immutable createdAt
  await assertFails(
    col.doc("entry_1").update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject shadow/ghost field or @DocumentId 'id'
  await assertFails(
    col.doc("entry_2").set({
      id: "entry_2",
      userId: ALICE_UID,
      title: "Has Forbidden ID Field",
      content: "Should be denied",
      category: "PRAYER",
      mood: "PEACEFUL",
      familyShared: false,
      createdAt: created,
      updatedAt: created,
    })
  );

  // Reject future timestamp
  await assertFails(
    col.doc("entry_3").set({
      userId: ALICE_UID,
      title: "Future Date",
      content: "Should fail temporal check",
      category: "PRAYER",
      mood: "PEACEFUL",
      familyShared: false,
      createdAt: new Date(Date.now() + 60000),
      updatedAt: new Date(Date.now() + 60000),
    })
  );

  // Reject invalid category
  await assertFails(
    col.doc("entry_4").set({
      userId: ALICE_UID,
      title: "Bad Category",
      content: "Invalid enum",
      category: "INVALID_CAT",
      mood: "PEACEFUL",
      familyShared: false,
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(col.doc("entry_1").delete());
});

test("Cross-user isolation on journalEntries", async () => {
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    const created = new Date(Date.now() - 10000);
    await ctx
      .firestore()
      .collection("users")
      .doc(BOB_UID)
      .collection("journalEntries")
      .doc("bob_entry")
      .set({
        userId: BOB_UID,
        title: "Bob Private Prayer",
        content: "Private",
        category: "PRAYER",
        mood: "SEEKING",
        familyShared: false,
        createdAt: created,
        updatedAt: created,
      });
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobCol = aliceDb.collection("users").doc(BOB_UID).collection("journalEntries");
  await assertFails(bobCol.get());
  await assertFails(bobCol.doc("bob_entry").get());
  await assertFails(bobCol.doc("bob_entry").delete());
});

// --- CHAT MESSAGES ---

test("Owner can create, list, and delete chatMessages; updates denied", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const col = aliceDb.collection("users").doc(ALICE_UID).collection("chatMessages");
  const now = new Date(Date.now() - 1000);

  await assertSucceeds(
    col.doc("msg_1").set({
      userId: ALICE_UID,
      sender: "USER",
      text: "How can our family practice kindness and care for the earth this week?",
      conversationMode: "BOTH",
      kidsFriendly: false,
      createdAt: now,
    })
  );

  await assertSucceeds(
    col.doc("msg_2").set({
      userId: ALICE_UID,
      sender: "JESUS",
      text: "Peace be with you, dear friend. Love begins at your own table and extends to every neighbor and living creature.",
      conversationMode: "BOTH",
      scriptureRef: "Matthew 22:39",
      kidsFriendly: false,
      createdAt: now,
    })
  );

  await assertSucceeds(
    col.doc("msg_3").set({
      userId: ALICE_UID,
      sender: "MARY",
      text: "My Son speaks so tenderly. In Nazareth we treasured small daily acts of care and gratitude.",
      conversationMode: "BOTH",
      scriptureRef: "Luke 1:46-55",
      kidsFriendly: false,
      createdAt: now,
    })
  );

  await assertSucceeds(col.orderBy("createdAt", "asc").get());
  await assertFails(col.doc("msg_1").update({ text: "Tampered" }));
  await assertSucceeds(col.doc("msg_1").delete());

  // Cross-user denied
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("chatMessages").get()
  );
});

// --- SAVED BOOKMARKS ---

test("Owner can create, list, and delete savedBookmarks; cross-user denied", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const col = aliceDb.collection("users").doc(ALICE_UID).collection("savedBookmarks");
  const now = new Date(Date.now() - 1000);

  await assertSucceeds(
    col.doc("bm_scripture_beatitudes").set({
      userId: ALICE_UID,
      itemId: "scripture_beatitudes",
      itemType: "SCRIPTURE",
      title: "The Beatitudes",
      subtitle: "Matthew 5:3-12",
      createdAt: now,
    })
  );

  await assertSucceeds(col.orderBy("createdAt", "desc").get());
  await assertFails(col.doc("bm_scripture_beatitudes").update({ title: "Modified" }));
  await assertSucceeds(col.doc("bm_scripture_beatitudes").delete());

  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  await assertFails(
    bobDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("savedBookmarks")
      .doc("bm_1")
      .set({
        userId: ALICE_UID,
        itemId: "saint_francis",
        itemType: "SAINT",
        title: "St. Francis of Assisi",
        subtitle: "Patron of Ecology",
        createdAt: now,
      })
  );
});
