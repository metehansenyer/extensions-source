import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "Türkçe Manga Oku"
    versionCode = 2
    contentWarning = ContentWarning.SAFE
    theme = "madara"

    source {
        lang = "tr"
        baseUrl = "https://trmangaoku.com"
    }
}
