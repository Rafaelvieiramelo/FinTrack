package org.example.project

class WasmJsPlatform : Platform {
    override val name: String = "Web (WasmJS)"
}

actual fun getPlatform(): Platform = WasmJsPlatform()