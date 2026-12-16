import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "Ragnar Scans"
    versionCode = 2
    contentWarning = ContentWarning.SAFE
    theme = "initmanga"

    source {
        lang = "tr"
        baseUrl = "https://ragnarscans2.com"
        versionId = 2
    }
}
