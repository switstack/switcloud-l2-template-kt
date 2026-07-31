# Annotation to identify methods after obfuscation
-keepattributes RuntimeVisibleAnnotations

-keepclassmembers,allowobfuscation class io.switstack.switcloud.samplel2.SampleL2 {
    <methods>;
}

-keepclassmembers,allowobfuscation class io.switstack.switcloud.switcloudl2.helpers.CardInterfaceOrErrorType {
    *** fromInt(...);
 }

# Exceptions constructors
-keepclassmembers class io.switstack.switcloud.switcloudl2.exception.* {
    public <init>(...);
}

# Helpers constructors
-keepclassmembers class io.switstack.switcloud.switcloudl2.helpers.* {
    public <init>(...);
}

-keepclassmembers class io.switstack.switcloud.switcloudl2.helpers.*$* {
    public <init>(...);
}

-keep,allowobfuscation interface io.switstack.switcloud.switcloudl2.IRdrCallback {
    public <methods>; 
}

-keep,allowobfuscation class * implements io.switstack.switcloud.switcloudl2.IRdrCallback {
    public <methods>; 
}

-keep,allowobfuscation interface io.switstack.switcloud.switcloudl2.IRngCallback {
    public <methods>; 
}

-keep,allowobfuscation class * implements io.switstack.switcloud.switcloudl2.IRngCallback {
    public <methods>; 
}