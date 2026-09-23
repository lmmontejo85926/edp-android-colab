package com.example.myapplication.account.data.network.dto

import com.example.myapplication.account.domain.model.User

fun UserDto.toDomain(): User =
    User(
        id = id ?: "",
        fullName = fullname?.trim() ?: "(no name)",
        email = email?.trim() ?: "",
        birthdate = birthdate ?: "(not set)"
    )
