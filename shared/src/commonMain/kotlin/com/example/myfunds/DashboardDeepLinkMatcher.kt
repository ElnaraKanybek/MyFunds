package com.example.myfunds

import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.deeplink.DeepLinkUri
import androidx.navigation3.runtime.deeplink.UriDeepLinkMatcher
import kotlinx.serialization.Serializable
import kotlinx.serialization.serializer

@Serializable
data object DashboardScreenKey : NavKey

val dashboardMatcher = UriDeepLinkMatcher(
    uriPattern = DeepLinkUri("example://compose.deeplink/dashboard"),
    serializer = serializer<DashboardScreenKey>()
)