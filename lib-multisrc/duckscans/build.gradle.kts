plugins {
    alias(kei.plugins.multisrc)
}

keiyoushi {
    baseVersionCode = 2

    deeplink {
        path("/seri/..*")
    }
}

dependencies {
    api(project(":lib:ece"))
}
