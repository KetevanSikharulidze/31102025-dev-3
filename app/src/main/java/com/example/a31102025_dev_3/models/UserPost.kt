package com.example.a31102025_dev_3.models

data class UserPost (
    val name : String,
    val details : String,
    val image : String ?= null
        )