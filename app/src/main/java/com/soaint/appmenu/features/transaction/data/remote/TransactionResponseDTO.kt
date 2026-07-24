package com.soaint.appmenu.features.transaction.data.remote

data class TransactionResponseDTO(val date: String,
                                  val status: String,
                                  val description: String,
                                  val noTransaction: String,
                                  val typeCard: String,
                                  val brandCard: String)
