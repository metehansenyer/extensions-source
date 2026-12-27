plugins {
    alias(kei.plugins.multisrc)
}

keiyoushi {
    baseVersionCode = 2

    deeplink {
        path("/image/..*")
        path("/story/..*")
    }
}
