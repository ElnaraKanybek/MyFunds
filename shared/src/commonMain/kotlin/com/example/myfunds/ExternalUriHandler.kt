package com.example.myfunds


object ExternalUriHandler {

    private var cached: String? = null

    var listener: ((uri: String) -> Unit)? = null
        set(value) {
            field = value

            if (value != null) {
                cached?.let { uri ->
                    value.invoke(uri)
                }

                cached = null
            }
        }

    fun onNewUri(uri: String) {
        cached = uri

        listener?.let {
            it.invoke(uri)
            cached = null
        }
    }
}
