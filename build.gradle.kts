// Top-level build file where you can add configuration options common to all sub-projects/modules.
/*plugins {
    alias(libs.plugins.android.application) apply false
    id 'com.google.gms.google-services'
}

dependencies {
    // Firebase Core (analytics, required for most Firebase features)
    implementation platform('com.google.firebase:firebase-bom:32.2.2')
    implementation 'com.google.firebase:firebase-analytics'

    // Add other Firebase dependencies as needed
    // Example: Realtime DB
    // implementation 'com.google.firebase:firebase-database'
}*/

plugins {
    alias(libs.plugins.android.application) apply false
}

buildscript {
    dependencies {
        classpath("com.google.gms:google-services:4.3.15")
    }
}


