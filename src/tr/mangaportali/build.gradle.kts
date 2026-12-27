import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "Manga Portalı"
    versionCode = 2
    contentWarning = ContentWarning.SAFE

    source {
        baseUrl = "https://www.mangaportali.com"
        lang = "tr"
    }

    deeplink {
        path("/series/..*")
    }
}
