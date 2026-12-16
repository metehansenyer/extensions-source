import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "Tenshi Manga"
    versionCode = 3
    contentWarning = ContentWarning.SAFE
    theme = "uzaymanga"

    source {
        lang = "tr"
        baseUrl = "https://tenshimanga.com"
        versionId = 2
    }
}
