import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "Kayn Scans"
    versionCode = 0
    contentWarning = ContentWarning.SAFE
    theme = "vinetheme"

    source {
        baseUrl = "https://kaynscans.com"
        lang = "en"
        versionId = 2
    }
}
