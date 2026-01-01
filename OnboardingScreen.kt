@Composable
fun OnboardingScreen(onContinue: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Welcome to SAFETY APP", style = MaterialTheme.typography.h4)
        Spacer(modifier = Modifier.height(16.dp))
        Text("We'll need your permission to access:\n\n- Location\n- Phone Calls\n- Send SMS\n\nThese are required for your safety in emergencies.")
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = { onContinue() }) {
            Text("Continue")
        }
    }
}