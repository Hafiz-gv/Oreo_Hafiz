package com.example.mars_hafiz.data.api

import com.example.mars_hafiz.data.model.MenuSupabaseModel
import com.example.mars_hafiz.data.model.OrderModel
import com.example.mars_hafiz.data.model.UserModel
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // === USERS ===
    @GET("users")
    suspend fun loginUser(
        @Query("email") emailFilter: String,
        @Query("password") passwordFilter: String
    ): Response<List<UserModel>>

    @POST("users")
    suspend fun registerUser(
        @Body user: UserModel
    ): Response<List<UserModel>>

    // === MENUS ===
    @GET("menus")
    suspend fun getMenus(
        @Query("select") select: String = "*"
    ): Response<List<MenuSupabaseModel>>

    @POST("menus")
    suspend fun createMenu(
        @Body menu: MenuSupabaseModel
    ): Response<List<MenuSupabaseModel>>

    @PATCH("menus")
    suspend fun updateMenu(
        @Query("id") idFilter: String,
        @Body menu: MenuSupabaseModel
    ): Response<List<MenuSupabaseModel>>

    @DELETE("menus")
    suspend fun deleteMenu(
        @Query("id") idFilter: String
    ): Response<ResponseBody>

    // === ORDERS ===
    @GET("orders")
    suspend fun getOrders(
        @Query("select") select: String = "*"
    ): Response<List<OrderModel>>

    @POST("orders")
    suspend fun createOrder(
        @Body order: OrderModel
    ): Response<List<OrderModel>>

    @PATCH("orders")
    suspend fun updateOrder(
        @Query("id") idFilter: String,
        @Body order: OrderModel
    ): Response<List<OrderModel>>

    @DELETE("orders")
    suspend fun deleteOrder(
        @Query("id") idFilter: String
    ): Response<ResponseBody>
}
