# Sacred Light ProGuard / R8 Rules
# Skip slow multi-pass bytecode optimization to prevent cloud publish 504 timeouts while still shrinking & emitting mapping.txt
-dontoptimize
# Preserve stack trace line numbers & source files for Play Console crash analysis
-keepattributes SourceFile,LineNumberTable,*Annotation*,Signature,InnerClasses,EnclosingMethod

# Keep all Firestore / JSON / Offline data models & @Keep-annotated classes intact
-keep @androidx.annotation.Keep class * { *; }
-keepclassmembers class * {
    @androidx.annotation.Keep *;
}
-keep class com.example.data.model.** { *; }
-keep class com.example.data.community.** { *; }
-keep class com.example.data.offline.** { *; }
-keep class com.example.media.MidiArrangement { *; }
-keep class com.example.media.MidiTrack { *; }
-keep class com.example.media.MidiNoteEvent { *; }
-keep class com.example.media.MidiInstrument { *; }
-keep class com.example.media.SacredMusicTrack { *; }

# Keep Firebase & Google Credential Manager reflection entry points
-keep class com.google.firebase.** { *; }
-keep class com.google.android.libraries.identity.googleid.** { *; }
-keep class androidx.credentials.** { *; }

# Keep BroadcastReceiver & Service declared in AndroidManifest.xml
-keep class com.example.notifications.DailyReminderReceiver { *; }
-keep class com.example.media.HandsFreeCompanionService { *; }

# Keep kotlinx.serialization serializers if used by dependencies
-keepattributes RuntimeVisibleAnnotations,AnnotationDefault
-dontwarn org.bouncycastle.**
-dontwarn java.lang.invoke.**
