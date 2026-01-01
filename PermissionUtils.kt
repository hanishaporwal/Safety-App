fun hasAskedPermissions(context: Context): Boolean {
    val prefs = context.getSharedPreferences("safety_app_prefs", Context.MODE_PRIVATE)
    return prefs.getBoolean("permissionsAsked", false)
}

fun setPermissionsAsked(context: Context) {
    val prefs = context.getSharedPreferences("safety_app_prefs", Context.MODE_PRIVATE)
    prefs.edit().putBoolean("permissionsAsked", true).apply()
}