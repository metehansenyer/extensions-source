plugins {
    alias(kei.plugins.multisrc)
}

keiyoushi {
    baseVersionCode = 4

    deeplink {
        path("/read/..*")
        path("/manga/..*")
        path("/raw-manga/..*")
    }
}
