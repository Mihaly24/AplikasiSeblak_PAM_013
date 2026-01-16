package com.example.aplikasiseblak.view.route

import com.example.aplikasiseblak.R

object DestinasiAdminHome : DestinasiNavigasi {
    override val route = "admin_home"
    override val titleRes = R.string.app_name
}

object DestinasiEntry : DestinasiNavigasi {
    override val route = "item_entry"
    override val titleRes = R.string.entry_title
}

object DestinasiEdit : DestinasiNavigasi {
    override val route = "item_edit"
    override val titleRes = R.string.edit_title
    const val itemIdArg = "itemId"
    val routeWithArgs = "$route/{$itemIdArg}"
}

object DestinasiRiwayat : DestinasiNavigasi {
    override val route = "riwayat"
    override val titleRes = R.string.app_name
}