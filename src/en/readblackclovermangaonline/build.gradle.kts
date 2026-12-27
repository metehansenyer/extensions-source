import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "Read Black Clover Manga Online"
    versionCode = 1
    contentWarning = ContentWarning.SAFE
    theme = "mangacatalog"

    source {
        lang = "en"
        baseUrl = "https://readblackclover.com"
    }
}
