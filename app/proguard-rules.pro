# Add project specific ProGuard rules here.

# Keep FFmpegKit classes
-keep class com.arthenica.ffmpegkit.** { *; }
-keep class com.arthenica.smartexception.** { *; }

# Keep ExoPlayer classes
-keep class androidx.media3.** { *; }

# Keep Room entities
-keep class com.capcutpro.editor.data.local.entity.** { *; }

# Keep Kotlin serialization
-keepattributes *Annotation*
-keepattributes Signature
-keepattributes Exceptions
-keepattributes InnerClasses
-keepattributes EnclosingMethod

# Keep model classes
-keep class com.capcutpro.editor.domain.model.** { *; }
-keep class com.capcutpro.editor.data.model.** { *; }

# Gson
-keep class com.google.gson.** { *; }

# Hilt
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }
