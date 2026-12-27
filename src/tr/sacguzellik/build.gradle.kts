import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "Saç Güzellik"
    theme = "madara"
    versionCode = 1
    contentWarning = ContentWarning.SAFE

    source {
        baseUrl = "https://www.sacguzellik.com"
        lang = "tr"
    }
}
