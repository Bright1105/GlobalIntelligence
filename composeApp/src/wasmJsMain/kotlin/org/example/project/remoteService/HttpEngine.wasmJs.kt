package org.example.project.remoteService

import io.ktor.client.engine.HttpClientEngineFactory
import io.ktor.client.engine.js.Js

actual fun getPlatformEngine(): HttpClientEngineFactory<*> {
    return Js
}

