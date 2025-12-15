package com.itinerary.presentation.resources

import io.ktor.resources.Resource
import kotlinx.serialization.Serializable

@Serializable
@Resource("/auth")
class AuthResource {
    @Serializable
    @Resource("login")
    class Login(val parent: AuthResource = AuthResource()) {}

    @Serializable
    @Resource("register")
    class Register(val parent: AuthResource = AuthResource()) {}

    @Serializable
    @Resource("logout")
    class Logout(val parent: AuthResource = AuthResource()) {}

}