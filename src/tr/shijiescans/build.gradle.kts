import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "Shijie Scans"
    versionCode = 3
    contentWarning = ContentWarning.SAFE
    theme = "mangathemesia"

    source {
        lang = "tr"
        baseUrl = "https://shijiescans.com"
    }
}
