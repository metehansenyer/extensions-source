import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "Shijie Scans"
    versionCode = 2
    contentWarning = ContentWarning.SAFE
    theme = "mangathemesia"

    source {
        lang = "tr"
        baseUrl = "https://shijiescans.com"
    }
}
