class MainActivity : AppCompatActivity() {

    private val permissions = arrayOf(
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.CALL_PHONE,
        Manifest.permission.SEND_SMS,
        Manifest.permission.READ_CONTACTS
    )

    private val PERMISSION_REQUEST_CODE = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (!hasAskedPermissions(this)) {
            // Show your custom explanation screen
            showPermissionExplanationDialog()
        } else {
            // Proceed with your app flow
            startSafetyApp()
        }
    }

    private fun showPermissionExplanationDialog() {
        AlertDialog.Builder(this)
            .setTitle("Permissions Needed")
            .setMessage("This app needs Location, Call, and SMS permissions to work in emergencies.")
            .setPositiveButton("Allow") { _, _ ->
                ActivityCompat.requestPermissions(this, permissions, PERMISSION_REQUEST_CODE)
            }
            .setCancelable(false)
            .show()
    }

    override fun onRequestPermissionsResult(
        requestCode: Int, permissions: Array<out String>, grantResults: IntArray
    ) {
        if (requestCode == PERMISSION_REQUEST_CODE) {
            setPermissionsAsked(this)
            // You can check which permissions were granted/denied here
            startSafetyApp()
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
    }
}