plugins {
    alias(kei.plugins.multisrc)
}

keiyoushi {
    baseVersionCode = 4

    deeplink {
        path("/manga/..*")
        path("/chapter/..*")
    }
}
