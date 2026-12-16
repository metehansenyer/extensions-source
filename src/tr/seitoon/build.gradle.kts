import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "Seitoon"
    versionCode = 1
    contentWarning = ContentWarning.SAFE

    source {
        lang = "tr"
        baseUrl = "https://seitoon.com.tr"
    }

    deeplink {
        host("seitoon.com.tr")
        host("www.seitoon.com.tr")
        path("/comics/..*")
        path("/series/..*")
    }
}
