import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "Manga Ruhu"
    theme = "initmanga"
    versionCode = 0
    contentWarning = ContentWarning.SAFE

    source {
        baseUrl = "https://ruhmanga.net"
        lang = "tr"
        versionId = 2
    }
}
