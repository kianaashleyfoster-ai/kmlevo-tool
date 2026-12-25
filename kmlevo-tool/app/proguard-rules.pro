# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   https://developer.android.com/topic/performance/shrinking

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renameloopclass a

# Keep native methods
-keepclassesWithMemberMembers class * {
    native <methods>;
}

# Keep enum classes
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# Keep Parcelable implementations
-keepclassmembers class * implements android.os.Parcelable {
    static ** CREATOR;
}

# Keep Serializable implementations
-keepclassmembers class * implements java.io.Serializable {
    static final long serialVersionUID;
    private static final java.io.ObjectStreamField[] serialPersistentFields;
    !static !transient <fields>;
    !private <fields>;
    !private <methods>;
    private void writeObject(java.io.ObjectOutputStream);
    private void readObject(java.io.ObjectInputStream);
    java.lang.Object writeReplace();
    java.lang.Object readResolve();
}

# Keep Hilt generated classes
-keep class ** extends androidx.hilt.** { *; }
-keep class **Hilt_** { *; }
-keep class **$Factory** extends ** { *; }
-keep class **$_Impl** extends ** { *; }
-keep class ** extends dagger.hilt.** { *; }
-keep class **$Factory** extends ** { *; }
-keepclassmembers class * extends androidx.hilt.** {
    <init>(...);
}

# Keep Compose generated classes
-keep public class androidx.compose.* { *; }
-keep class **$Composable** { *; }
-keep class **$remember** { *; }

# Keep ViewModel
-keep class * extends androidx.lifecycle.ViewModel { *; }

# Keep SavedStateHandle
-keep class androidx.savedstate.** { *; }