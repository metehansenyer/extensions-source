import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "MangaDenizi"
    versionCode = 4
    contentWarning = ContentWarning.MIXED

    deeplink {
        path("/manga/..*")
    }

    source {
        lang = "tr"
        baseUrl = "https://mangadenizi.net"
    }
}
