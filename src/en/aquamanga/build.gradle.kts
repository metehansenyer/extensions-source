import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "Aqua Manga"
    versionCode = 0
    contentWarning = ContentWarning.SAFE
    theme = "madara"

    source {
        lang = "en"
        baseUrl = "https://aquamanga.io"
    }
}
