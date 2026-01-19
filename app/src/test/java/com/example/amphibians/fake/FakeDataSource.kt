package com.example.amphibians.fake

import com.example.amphibians.model.Amphibian

object FakeDataSource {
    const val name1 = "nameFirst"
    const val name2 = "nameSecond"
    const val type1 = "typeFirst"
    const val type2 = "typeSecond"
    const val descript1 = "descriptionFirst"
    const val descript2 = "descriptionSecond"
    const val img1 = "url.1"
    const val img2 = "url.2"
    var amphibianList  = listOf(

        Amphibian(
            name = name1,
            type = type1,
            description = descript1,
            imgSrc = img1

        ),

        Amphibian(
            name = name2,
            type = type2,
            description = descript2,
            imgSrc = img2
        )

    )

}