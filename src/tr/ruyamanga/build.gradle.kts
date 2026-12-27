import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "Rüya Manga"
    versionCode = 3
    contentWarning = ContentWarning.SAFE
    theme = "madara"

    source {
        lang = "tr"
        baseUrl = "https://www.ruyamanga2.com"
    }
}
