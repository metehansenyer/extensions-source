import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "Manga Diyarı"
    versionCode = 1
    contentWarning = ContentWarning.SAFE

    source {
        baseUrl = "https://mangadiyari.com"
        lang = "tr"
    }

    deeplink {
        path("/series/..*")
        path("/seri/..*")
    }
}
