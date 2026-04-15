package com.example.mycity.data.repository

import com.example.mycity.R
import com.example.mycity.data.model.Category
import com.example.mycity.data.model.Place

object CityRepository {

    val categories = listOf(
        Category(
            id = "beaches",
            titleRes = R.string.category_beaches,
            descriptionRes = R.string.category_beaches_desc,
            iconRes = R.drawable.ic_beach
        ),
        Category(
            id = "parks",
            titleRes = R.string.category_parks,
            descriptionRes = R.string.category_parks_desc,
            iconRes = R.drawable.ic_park
        ),
        Category(
            id = "coffee",
            titleRes = R.string.category_coffee,
            descriptionRes = R.string.category_coffee_desc,
            iconRes = R.drawable.ic_coffee
        ),
        Category(
            id = "kids",
            titleRes = R.string.category_kids,
            descriptionRes = R.string.category_kids_desc,
            iconRes = R.drawable.ic_kids
        )
    )

    private val places = listOf(
        Place(
            id = "beach_central",
            categoryId = "beaches",
            titleRes = R.string.beach_central_title,
            descriptionRes = R.string.beach_central_desc,
            iconRes = R.drawable.beach_central,
            imageRes = R.drawable.beach_central
        ),
        Place(
            id = "beach_sady_morey",
            categoryId = "beaches",
            titleRes = R.string.beach_sady_morey_title,
            descriptionRes = R.string.beach_sady_morey_desc,
            iconRes = R.drawable.beach_sady_morey,
            imageRes = R.drawable.beach_sady_morey
        ),
        Place(
            id = "beach_blue_bay",
            categoryId = "beaches",
            titleRes = R.string.beach_blue_bay_title,
            descriptionRes = R.string.beach_blue_bay_desc,
            iconRes = R.drawable.beach_blue_bay,
            imageRes = R.drawable.beach_blue_bay
        ),
        Place(
            id = "beach_tonkiy_mys",
            categoryId = "beaches",
            titleRes = R.string.beach_tonkiy_mys_title,
            descriptionRes = R.string.beach_tonkiy_mys_desc,
            iconRes = R.drawable.beach_tonkiy_mys,
            imageRes = R.drawable.beach_tonkiy_mys
        ),
        Place(
            id = "beach_krucha",
            categoryId = "beaches",
            titleRes = R.string.beach_krucha_title,
            descriptionRes = R.string.beach_krucha_desc,
            iconRes = R.drawable.beach_krucha,
            imageRes = R.drawable.beach_krucha
        ),
        Place(
            id = "park_safari",
            categoryId = "parks",
            titleRes = R.string.park_safari_title,
            descriptionRes = R.string.park_safari_desc,
            iconRes = R.drawable.park_safari,
            imageRes = R.drawable.park_safari
        ),
        Place(
            id = "park_olymp",
            categoryId = "parks",
            titleRes = R.string.park_olymp_title,
            descriptionRes = R.string.park_olymp_desc,
            iconRes = R.drawable.park_olymp,
            imageRes = R.drawable.park_olymp
        ),
        Place(
            id = "park_andreevsky",
            categoryId = "parks",
            titleRes = R.string.park_andreevsky_title,
            descriptionRes = R.string.park_andreevsky_desc,
            iconRes = R.drawable.park_andreevsky,
            imageRes = R.drawable.park_andreevsky
        ),
        Place(
            id = "park_embankment",
            categoryId = "parks",
            titleRes = R.string.park_embankment_title,
            descriptionRes = R.string.park_embankment_desc,
            iconRes = R.drawable.park_embankment,
            imageRes = R.drawable.park_embankment
        ),
        Place(
            id = "park_markotkh",
            categoryId = "parks",
            titleRes = R.string.park_markotkh_title,
            descriptionRes = R.string.park_markotkh_desc,
            iconRes = R.drawable.park_markotkh,
            imageRes = R.drawable.park_markotkh
        ),
        Place(
            id = "coffee_surf",
            categoryId = "coffee",
            titleRes = R.string.coffee_surf_title,
            descriptionRes = R.string.coffee_surf_desc,
            iconRes = R.drawable.coffee_surf,
            imageRes = R.drawable.coffee_surf
        ),
        Place(
            id = "coffee_bakery",
            categoryId = "coffee",
            titleRes = R.string.coffee_bakery_title,
            descriptionRes = R.string.coffee_bakery_desc,
            iconRes = R.drawable.coffee_bakery,
            imageRes = R.drawable.coffee_bakery
        ),
        Place(
            id = "coffee_lobby",
            categoryId = "coffee",
            titleRes = R.string.coffee_lobby_title,
            descriptionRes = R.string.coffee_lobby_desc,
            iconRes = R.drawable.coffee_lobby,
            imageRes = R.drawable.coffee_lobby
        ),
        Place(
            id = "coffee_embankment",
            categoryId = "coffee",
            titleRes = R.string.coffee_embankment_title,
            descriptionRes = R.string.coffee_embankment_desc,
            iconRes = R.drawable.coffee_embankment,
            imageRes = R.drawable.coffee_embankment
        ),
        Place(
            id = "coffee_brunch",
            categoryId = "coffee",
            titleRes = R.string.coffee_brunch_title,
            descriptionRes = R.string.coffee_brunch_desc,
            iconRes = R.drawable.coffee_brunch,
            imageRes = R.drawable.coffee_brunch
        ),
        Place(
            id = "kids_zolotaya_bukhta",
            categoryId = "kids",
            titleRes = R.string.kids_zolotaya_bukhta_title,
            descriptionRes = R.string.kids_zolotaya_bukhta_desc,
            iconRes = R.drawable.kids_zolotaya_bukhta,
            imageRes = R.drawable.kids_zolotaya_bukhta
        ),
        Place(
            id = "kids_dolphinarium",
            categoryId = "kids",
            titleRes = R.string.kids_dolphinarium_title,
            descriptionRes = R.string.kids_dolphinarium_desc,
            iconRes = R.drawable.kids_dolphinarium,
            imageRes = R.drawable.kids_dolphinarium
        ),
        Place(
            id = "kids_oceanarium",
            categoryId = "kids",
            titleRes = R.string.kids_oceanarium_title,
            descriptionRes = R.string.kids_oceanarium_desc,
            iconRes = R.drawable.kids_oceanarium,
            imageRes = R.drawable.kids_oceanarium
        ),
        Place(
            id = "kids_rope_park",
            categoryId = "kids",
            titleRes = R.string.kids_rope_park_title,
            descriptionRes = R.string.kids_rope_park_desc,
            iconRes = R.drawable.kids_rope_park,
            imageRes = R.drawable.kids_rope_park
        ),
        Place(
            id = "kids_interactive",
            categoryId = "kids",
            titleRes = R.string.kids_interactive_title,
            descriptionRes = R.string.kids_interactive_desc,
            iconRes = R.drawable.kids_interactive,
            imageRes = R.drawable.kids_interactive
        )
    )

    fun getCategoryById(id: String): Category? = categories.find { it.id == id }

    fun getPlacesByCategory(categoryId: String): List<Place> =
        places.filter { it.categoryId == categoryId }

    fun getPlaceById(id: String): Place? = places.find { it.id == id }
}
