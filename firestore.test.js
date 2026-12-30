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

// --- MODERATED COMMUNITY BULLETIN BOARD & DIRECT CHAT ---

test("Community topics require auth + moderationPassed=true; author can delete, others cannot", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = new Date(Date.now() - 1000);

  await assertFails(
    unauthDb.collection("communityTopics").where("moderationPassed", "==", true).get()
  );

  // Reject unmoderated post
  await assertFails(
    aliceDb.collection("communityTopics").doc("topic_bad").set({
      authorId: ALICE_UID,
      authorName: "Alice",
      title: "Unchecked Topic",
      body: "Trying to bypass moderation flag.",
      category: "PRAYER_REQUEST",
      moderationPassed: false,
      createdAt: now,
    })
  );

  // Valid moderated faith topic succeeds
  await assertSucceeds(
    aliceDb.collection("communityTopics").doc("topic_1").set({
      authorId: ALICE_UID,
      authorName: "Alice",
      title: "Praying the Rosary for Peace",
      body: "Please join our family in praying for peace and care for creation tonight.",
      category: "PRAYER_REQUEST",
      moderationPassed: true,
      createdAt: now,
    })
  );

  // Bob can read moderated topics and post a moderated reply
  await assertSucceeds(
    bobDb
      .collection("communityTopics")
      .where("moderationPassed", "==", true)
      .orderBy("createdAt", "desc")
      .get()
  );

  await assertSucceeds(
    bobDb
      .collection("communityTopics")
      .doc("topic_1")
      .collection("replies")
      .doc("rep_1")
      .set({
        topicId: "topic_1",
        authorId: BOB_UID,
        authorName: "Bob",
        body: "Praying with you and your family tonight! God bless you.",
        moderationPassed: true,
        createdAt: now,
      })
  );

  // Bob cannot delete Alice's topic; Alice can
  await assertFails(bobDb.collection("communityTopics").doc("topic_1").delete());
  await assertSucceeds(aliceDb.collection("communityTopics").doc("topic_1").delete());
});

test("Direct message rooms enforce strict 2-member isolation; third user denied", async () => {
  const CHARLIE_UID = "charlie_sacred_789";
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const charlieDb = testEnv.authenticatedContext(CHARLIE_UID).firestore();
  const now = new Date(Date.now() - 1000);
  const members = [ALICE_UID, BOB_UID].sort();

  // Alice creates a 1-on-1 DM room with Bob
  await assertSucceeds(
    aliceDb.collection("communityChats").doc("dm_alice_bob").set({
      title: "Alice & Bob",
      roomType: "DIRECT_MESSAGE",
      memberUids: members,
      memberNames: ["Alice", "Bob"],
      createdBy: ALICE_UID,
      moderationPassed: true,
      createdAt: now,
    })
  );

  // Alice sends a moderated message in the DM room
  await assertSucceeds(
    aliceDb
      .collection("communityChats")
      .doc("dm_alice_bob")
      .collection("messages")
      .doc("cmsg_1")
      .set({
        roomId: "dm_alice_bob",
        roomType: "DIRECT_MESSAGE",
        memberUids: members,
        senderId: ALICE_UID,
        senderName: "Alice",
        body: "Peace be with you Bob! Thanks for sharing that Psalm.",
        moderationPassed: true,
        createdAt: now,
      })
  );

  // Bob can query his DM rooms and read the DM messages
  await assertSucceeds(
    bobDb
      .collection("communityChats")
      .where("moderationPassed", "==", true)
      .where("roomType", "==", "DIRECT_MESSAGE")
      .where("memberUids", "array-contains", BOB_UID)
      .get()
  );
  await assertSucceeds(
    bobDb
      .collection("communityChats")
      .doc("dm_alice_bob")
      .collection("messages")
      .where("moderationPassed", "==", true)
      .where("roomType", "==", "DIRECT_MESSAGE")
      .where("memberUids", "array-contains", BOB_UID)
      .get()
  );

  // Charlie (not a member) is strictly denied reading the room or its messages
  await assertFails(charlieDb.collection("communityChats").doc("dm_alice_bob").get());
  await assertFails(
    charlieDb
      .collection("communityChats")
      .doc("dm_alice_bob")
      .collection("messages")
      .doc("cmsg_1")
      .get()
  );
});

// --- PERMANENT FEEDBACK, SUGGESTIONS & PER-SUGGESTION POLLS ---

test("Community suggestions & per-user poll votes enforce auth, moderationPassed, and 1-vote-per-UID isolation", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = new Date(Date.now() - 1000);

  // Unauthenticated reads/writes denied
  await assertFails(
    unauthDb.collection("communitySuggestions").where("moderationPassed", "==", true).get()
  );

  // Reject unmoderated suggestion
  await assertFails(
    aliceDb.collection("communitySuggestions").doc("sug_bad").set({
      authorId: ALICE_UID,
      authorName: "Alice",
      title: "Unchecked Petition",
      body: "Trying to skip auto-moderation.",
      category: "NEW_FEATURE",
      moderationPassed: false,
      createdAt: now,
    })
  );

  // Valid suggestion succeeds
  await assertSucceeds(
    aliceDb.collection("communitySuggestions").doc("sug_1").set({
      authorId: ALICE_UID,
      authorName: "Alice",
      title: "Add Latin Gregorian Chant Audio Mode",
      body: "Please add an offline chant audio track for Salve Regina and Tantum Ergo.",
      category: "MUSIC_ART",
      moderationPassed: true,
      createdAt: now,
    })
  );

  // Bob can list suggestions
  await assertSucceeds(
    bobDb
      .collection("communitySuggestions")
      .where("moderationPassed", "==", true)
      .orderBy("createdAt", "desc")
      .get()
  );

  // Alice votes YES on her own UID doc, then switches to MAYBE
  const aliceVoteRef = aliceDb
    .collection("communitySuggestions")
    .doc("sug_1")
    .collection("votes")
    .doc(ALICE_UID);

  await assertSucceeds(
    aliceVoteRef.set({
      suggestionId: "sug_1",
      voterId: ALICE_UID,
      choice: "YES",
      updatedAt: now,
    })
  );

  await assertSucceeds(
    aliceVoteRef.set({
      suggestionId: "sug_1",
      voterId: ALICE_UID,
      choice: "MAYBE",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Bob votes NO on his own UID doc
  await assertSucceeds(
    bobDb
      .collection("communitySuggestions")
      .doc("sug_1")
      .collection("votes")
      .doc(BOB_UID)
      .set({
        suggestionId: "sug_1",
        voterId: BOB_UID,
        choice: "NO",
        updatedAt: now,
      })
  );

  // Bob CANNOT tamper with Alice's vote doc or cast invalid choice
  await assertFails(
    bobDb
      .collection("communitySuggestions")
      .doc("sug_1")
      .collection("votes")
      .doc(ALICE_UID)
      .set({
        suggestionId: "sug_1",
        voterId: BOB_UID,
        choice: "NO",
        updatedAt: now,
      })
  );
  await assertFails(
    bobDb
      .collection("communitySuggestions")
      .doc("sug_1")
      .collection("votes")
      .doc(BOB_UID)
      .set({
        suggestionId: "sug_1",
        voterId: BOB_UID,
        choice: "SUPER_YES",
        updatedAt: now,
      })
  );

  // Bob can read all votes to render live poll tallies
  await assertSucceeds(
    bobDb.collection("communitySuggestions").doc("sug_1").collection("votes").get()
  );

  // Bob cannot delete Alice's suggestion; Alice can
  await assertFails(bobDb.collection("communitySuggestions").doc("sug_1").delete());
  await assertSucceeds(aliceDb.collection("communitySuggestions").doc("sug_1").delete());
});

// --- COMMUNITY SHARED USER-CREATED MUSIC ---

test("Community shared songs enforce auth, moderationPassed=true, valid instrument/BPM, immutable updates & author-only delete", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = new Date(Date.now() - 1000);

  const validSong = {
    authorId: ALICE_UID,
    authorName: "Alice",
    title: "Song of Still Waters",
    description: "A peaceful psalm hymn written on acoustic guitar.",
    lyrics: "By quiet streams You guide my soul, Your gentle mercy makes me whole.",
    instrument: "ACOUSTIC_GUITAR",
    secondaryInstruments: ["CELESTIAL_HARP"],
    bpm: 96,
    keySignature: "C Major",
    chordsLine: "C - G - Am - F",
    tablature: "e|--0--1--3--5--3--1--0--|\nB|--1--------------------|",
    melodyNotes: "C4 E4 G4 A4 G4 E4 D4 C4",
    moderationPassed: true,
    createdAt: now,
  };

  // Unauthenticated read/write denied
  await assertFails(
    unauthDb.collection("communitySharedSongs").where("moderationPassed", "==", true).get()
  );
  await assertFails(
    unauthDb.collection("communitySharedSongs").doc("song_unauth").set(validSong)
  );

  // Reject unmoderated song
  await assertFails(
    aliceDb.collection("communitySharedSongs").doc("song_bad_mod").set({
      ...validSong,
      moderationPassed: false,
    })
  );

  // Reject invalid instrument
  await assertFails(
    aliceDb.collection("communitySharedSongs").doc("song_bad_inst").set({
      ...validSong,
      instrument: "ELECTRIC_SYNTH_UNKNOWN",
    })
  );

  // Reject out-of-range BPM
  await assertFails(
    aliceDb.collection("communitySharedSongs").doc("song_bad_bpm").set({
      ...validSong,
      bpm: 400,
    })
  );

  // Reject impersonated authorId
  await assertFails(
    bobDb.collection("communitySharedSongs").doc("song_spoof").set(validSong)
  );

  // Valid shared song succeeds
  await assertSucceeds(
    aliceDb.collection("communitySharedSongs").doc("song_1").set(validSong)
  );

  // Bob can list moderated shared songs matching Kotlin observeSharedSongs() query
  await assertSucceeds(
    bobDb
      .collection("communitySharedSongs")
      .where("moderationPassed", "==", true)
      .orderBy("createdAt", "desc")
      .get()
  );

  // Updates are immutable (denied even for author)
  await assertFails(
    aliceDb.collection("communitySharedSongs").doc("song_1").update({ title: "Tampered" })
  );

  // Bob cannot delete Alice's shared song; Alice can
  await assertFails(bobDb.collection("communitySharedSongs").doc("song_1").delete());
  await assertSucceeds(aliceDb.collection("communitySharedSongs").doc("song_1").delete());
});

// --- COMMUNITY PRAYERS, WRITINGS, TESTIMONIES & FAITH EXPERIENCES ---

test("Community prayers & writings enforce auth, moderationPassed=true, valid writingType, immutable updates, author-only delete, and per-UID amens", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = new Date(Date.now() - 1000);

  const validWriting = {
    authorId: ALICE_UID,
    authorName: "Alice",
    writingType: "TESTIMONY_MIRACLE",
    title: "Grateful Testimony to El Elyon",
    body: "After praying with St. Jude and my family, peace returned to our home and healing began. Thank You, Lord!",
    scriptureRef: "Psalm 91:1",
    moderationPassed: true,
    createdAt: now,
  };

  // Unauthenticated reads/writes denied
  await assertFails(
    unauthDb.collection("communityWritings").where("moderationPassed", "==", true).get()
  );
  await assertFails(
    unauthDb.collection("communityWritings").doc("wrt_unauth").set(validWriting)
  );

  // Reject moderationPassed=false
  await assertFails(
    aliceDb.collection("communityWritings").doc("wrt_bad_mod").set({
      ...validWriting,
      moderationPassed: false,
    })
  );

  // Reject invalid writingType
  await assertFails(
    aliceDb.collection("communityWritings").doc("wrt_bad_type").set({
      ...validWriting,
      writingType: "OFF_TOPIC_BLOG",
    })
  );

  // Reject impersonated authorId
  await assertFails(
    bobDb.collection("communityWritings").doc("wrt_spoof").set(validWriting)
  );

  // Valid create succeeds
  await assertSucceeds(
    aliceDb.collection("communityWritings").doc("wrt_1").set(validWriting)
  );

  // Bob lists writings matching Kotlin observeWritings() query
  await assertSucceeds(
    bobDb
      .collection("communityWritings")
      .where("moderationPassed", "==", true)
      .orderBy("createdAt", "desc")
      .get()
  );

  // Bob toggles Amen on his own UID doc, reads amens list, cannot tamper with Alice's amen doc, then removes his amen
  await assertSucceeds(
    bobDb
      .collection("communityWritings")
      .doc("wrt_1")
      .collection("amens")
      .doc(BOB_UID)
      .set({
        writingId: "wrt_1",
        voterId: BOB_UID,
        updatedAt: now,
      })
  );
  await assertSucceeds(
    aliceDb.collection("communityWritings").doc("wrt_1").collection("amens").get()
  );
  await assertFails(
    bobDb
      .collection("communityWritings")
      .doc("wrt_1")
      .collection("amens")
      .doc(ALICE_UID)
      .set({
        writingId: "wrt_1",
        voterId: BOB_UID,
        updatedAt: now,
      })
  );
  await assertSucceeds(
    bobDb
      .collection("communityWritings")
      .doc("wrt_1")
      .collection("amens")
      .doc(BOB_UID)
      .delete()
  );

  // Updates to published writing are immutable; Bob cannot delete Alice's writing; Alice can
  await assertFails(
    aliceDb.collection("communityWritings").doc("wrt_1").update({ title: "Tampered" })
  );
  await assertFails(bobDb.collection("communityWritings").doc("wrt_1").delete());
  await assertSucceeds(aliceDb.collection("communityWritings").doc("wrt_1").delete());
});

// --- V34.1 UNIFIED KINDNESS & KIDS ART COMMUNITY POSTS, CHEERS & REPORTS ---

test("CommunityPosts enforce Web+Android parity schema, atomic Amen/Encouragement counters, author/parent delete, and strict report privacy", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const adminDb = testEnv
    .authenticatedContext("admin_uid_1", {
      email: "chovetito12@gmail.com",
      email_verified: true,
    })
    .firestore();
  const now = new Date(Date.now() - 1000);

  const validKidsArt = {
    id: "post_art_1",
    authorId: ALICE_UID,
    authorName: "Little Artist Maya",
    type: "kids-art",
    title: "Noah's Rainbow Ark",
    content: "Painted with stained-glass symmetry!",
    moderationStatus: "approved",
    ageGroup: "kids",
    amenCount: 0,
    encouragementCount: 0,
    visibility: "public",
    artworkDataUrl: "data:image/jpeg;base64,/9j/4AAQSkZJRg==",
    artworkSummary: "Marker • 8x Kaleidoscope",
    createdAt: now,
    updatedAt: now,
  };

  // Unauthenticated read/write denied
  await assertFails(
    unauthDb
      .collection("communityPosts")
      .where("visibility", "==", "public")
      .where("moderationStatus", "==", "approved")
      .get()
  );
  await assertFails(
    unauthDb.collection("communityPosts").doc("post_art_1").set(validKidsArt)
  );

  // Reject oversized artwork (> 180,000 chars) or non-zero starting counters
  await assertFails(
    aliceDb.collection("communityPosts").doc("post_big").set({
      ...validKidsArt,
      id: "post_big",
      amenCount: 99,
    })
  );

  // Valid kids-art publish succeeds
  await assertSucceeds(
    aliceDb.collection("communityPosts").doc("post_art_1").set(validKidsArt)
  );

  // Bob reads public approved posts matching Kotlin observeCommunityPosts()
  await assertSucceeds(
    bobDb
      .collection("communityPosts")
      .where("visibility", "==", "public")
      .where("moderationStatus", "==", "approved")
      .orderBy("createdAt", "desc")
      .get()
  );

  // Bob CANNOT arbitrarily mutate title or jump amenCount without atomic amen doc
  await assertFails(
    bobDb.collection("communityPosts").doc("post_art_1").update({
      title: "Tampered",
      updatedAt: new Date(Date.now() - 500),
    })
  );
  await assertFails(
    bobDb.collection("communityPosts").doc("post_art_1").update({
      amenCount: 1,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Atomic batch Amen succeeds
  const amenBatch = bobDb.batch();
  amenBatch.set(
    bobDb.collection("communityPosts").doc("post_art_1").collection("amens").doc(BOB_UID),
    { userId: BOB_UID, postId: "post_art_1", createdAt: now }
  );
  amenBatch.update(bobDb.collection("communityPosts").doc("post_art_1"), {
    amenCount: 1,
    updatedAt: new Date(Date.now() - 400),
  });
  await assertSucceeds(amenBatch.commit());

  // Atomic batch Encouragement (cheer sticker + kind note <= 180 chars) succeeds
  const encBatch = bobDb.batch();
  encBatch.set(
    bobDb
      .collection("communityPosts")
      .doc("post_art_1")
      .collection("encouragements")
      .doc(BOB_UID),
    {
      userId: BOB_UID,
      postId: "post_art_1",
      authorName: "Brother Bob",
      cheerId: "art",
      message: "What joyful rainbow colors! Keep painting!",
      moderationStatus: "approved",
      createdAt: now,
      updatedAt: now,
    }
  );
  encBatch.update(bobDb.collection("communityPosts").doc("post_art_1"), {
    encouragementCount: 1,
    updatedAt: new Date(Date.now() - 300),
  });
  await assertSucceeds(encBatch.commit());

  // Parent post author (Alice) can moderate & delete Bob's encouragement on her child's post
  await assertSucceeds(
    aliceDb
      .collection("communityPosts")
      .doc("post_art_1")
      .collection("encouragements")
      .doc(BOB_UID)
      .delete()
  );

  // Bob submits a Kindness Report — readable ONLY by Bob and verified Admin, NOT by Alice
  await assertSucceeds(
    bobDb.collection("communityReports").doc("rep_1").set({
      id: "rep_1",
      reporterId: BOB_UID,
      postId: "post_art_1",
      targetType: "post",
      reason: "Please review for kindness",
      status: "pending",
      createdAt: now,
    })
  );
  await assertSucceeds(bobDb.collection("communityReports").doc("rep_1").get());
  await assertSucceeds(adminDb.collection("communityReports").doc("rep_1").get());
  await assertFails(aliceDb.collection("communityReports").doc("rep_1").get());

  // Bob cannot delete Alice's post; Alice can
  await assertFails(bobDb.collection("communityPosts").doc("post_art_1").delete());
  await assertSucceeds(aliceDb.collection("communityPosts").doc("post_art_1").delete());
});




