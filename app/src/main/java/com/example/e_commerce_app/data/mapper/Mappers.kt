package com.example.e_commerce_app.data.mapper

import com.example.e_commerce_app.data.model.QuoteDTO
import com.example.e_commerce_app.domain.model.Quote


fun QuoteDTO.toDomain(worktype:String): Quote{
    return Quote(author,id,quote,worktype)
}