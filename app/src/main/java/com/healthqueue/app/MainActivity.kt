package com.healthqueue.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Teal = Color(0xFF078F8B)
private val DeepTeal = Color(0xFF087B78)
private val Navy = Color(0xFF142B4A)
private val Pale = Color(0xFFF3F8FA)
private val Muted = Color(0xFF687887)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HealthQueueApp() }
    }
}

@Composable
fun HealthQueueApp() {
    var page by remember { mutableStateOf("Welcome") }
    var selectedService by remember { mutableStateOf("General Checkup") }
    var selectedDoctor by remember { mutableStateOf("Dr. Maria Reyes") }
    var selectedDate by remember { mutableStateOf("Dec 10, 2026") }
    var selectedTime by remember { mutableStateOf("9:00 AM") }
    var booked by remember { mutableStateOf(false) }
    var patientName by remember { mutableStateOf("Angelie B. Suwa") }
    var age by remember { mutableStateOf("21") }
    var history by remember { mutableStateOf("No known allergies") }

    MaterialTheme(colorScheme = lightColorScheme(primary = Teal, secondary = DeepTeal, background = Pale, surface = Color.White)) {
        Surface(Modifier.fillMaxSize(), color = Pale) {
            AnimatedContent(
                targetState = page,
                transitionSpec = {
                    (fadeIn(tween(220)) + slideInHorizontally(tween(220)) { it / 12 }) togetherWith
                        (fadeOut(tween(160)) + slideOutHorizontally(tween(160)) { -it / 12 })
                },
                label = "HealthQueue screen transition"
            ) { targetPage ->
                when (targetPage) {
                    "Welcome" -> WelcomeScreen(onStart = { page = "Login" }, onGuest = { page = "Home" })
                    "Login" -> LoginScreen(onLogin = { page = "Home" }, onCreate = { page = "Register" })
                    "Register" -> RegisterScreen(onDone = { page = "Home" })
                    "Book Appointment" -> BookingScreen(selectedService, { selectedService = it }, selectedDoctor, { selectedDoctor = it }, selectedDate, { selectedDate = it }, selectedTime, { selectedTime = it }, onContinue = { booked = true; page = "Appointment Confirmed" })
                    "Appointment Confirmed" -> ConfirmationScreen(selectedService, selectedDoctor, selectedDate, selectedTime, onTicket = { page = "Digital Ticket" }, onHome = { page = "Home" })
                    else -> MainShell(targetPage, { page = it }, selectedService, { selectedService = it }, selectedDoctor, selectedDate, selectedTime, booked, patientName, { patientName = it }, age, { age = it }, history, { history = it }, onBook = { page = "Book Appointment" })
                }
            }
        }
    }
}

@Composable
fun HealthQueueLogo(size: Int = 88) {
    val pulse = rememberInfiniteTransition(label = "logo pulse")
    val scale = pulse.animateFloat(
        initialValue = 1f,
        targetValue = 1.045f,
        animationSpec = infiniteRepeatable(animation = tween(1250), repeatMode = RepeatMode.Reverse),
        label = "logo scale"
    )
    Box(
        modifier = Modifier.size(size.dp).graphicsLayer { scaleX = scale.value; scaleY = scale.value },
        contentAlignment = Alignment.Center
    ) {
        Box(Modifier.fillMaxSize().background(Color(0xFFE2F3F2), CircleShape), contentAlignment = Alignment.Center) {
            Icon(Icons.Default.Favorite, contentDescription = "HealthQueue heart logo", tint = Teal, modifier = Modifier.size((size * .78).dp))
            Box(Modifier.size((size * .34).dp).background(Color.White, CircleShape), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.Add, contentDescription = null, tint = DeepTeal, modifier = Modifier.size((size * .31).dp))
            }
        }
    }
}

@Composable
fun WelcomeScreen(onStart: () -> Unit, onGuest: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(28.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        HealthQueueLogo(size = 104)
        Spacer(Modifier.height(18.dp))
        Text("HealthQueue", fontSize = 34.sp, fontWeight = FontWeight.Bold, color = Navy)
        Text("Book • Queue • Care", color = Teal, fontSize = 16.sp, fontWeight = FontWeight.Medium)
        Spacer(Modifier.height(30.dp))
        Text("Your community health center, made easier.", color = Muted)
        Text("Book appointments, check your queue, and manage your health profile in one place.", color = Muted)
        Spacer(Modifier.height(28.dp))
        PrimaryButton("Get Started", onStart)
        Spacer(Modifier.height(10.dp))
        OutlinedButton(onClick = onGuest, modifier = Modifier.fillMaxWidth()) { Text("Explore as Guest") }
    }
}

@Composable
fun LoginScreen(onLogin: () -> Unit, onCreate: () -> Unit) {
    var email by remember { mutableStateOf("") }; var password by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        HealthQueueLogo(size = 76)
        Text("Welcome Back!", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Navy)
        Text("Login to continue", color = Muted)
        Spacer(Modifier.height(22.dp))
        OutlinedTextField(email, { email = it }, label = { Text("Email or Phone") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        OutlinedTextField(password, { password = it }, label = { Text("Password") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        Spacer(Modifier.height(16.dp)); PrimaryButton("Login", onLogin)
        TextButton(onClick = onCreate) { Text("Create an Account") }
        Text("Demo prototype: any login details will continue.", color = Muted, fontSize = 12.sp)
    }
}

@Composable
fun RegisterScreen(onDone: () -> Unit) {
    var name by remember { mutableStateOf("") }; var phone by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center) {
        Text("Create Account", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Navy)
        OutlinedTextField(name, { name = it }, label = { Text("Full name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(phone, { phone = it }, label = { Text("Mobile number") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(16.dp)); PrimaryButton("Create Account", onDone)
    }
}

@Composable
fun MainShell(page: String, navigate: (String) -> Unit, service: String, setService: (String) -> Unit, doctor: String, date: String, time: String, booked: Boolean, name: String, setName: (String) -> Unit, age: String, setAge: (String) -> Unit, history: String, setHistory: (String) -> Unit, onBook: () -> Unit) {
    Scaffold(bottomBar = {
        NavigationBar(containerColor = Color.White) {
            listOf(Triple("Home", Icons.Default.Home, "Home"), Triple("Queue", Icons.Default.Groups, "Queue"), Triple("Bookings", Icons.Default.CalendarMonth, "Bookings"), Triple("Profile", Icons.Default.Person, "Profile")).forEach { item ->
                NavigationBarItem(selected = page == item.first || (page == "Digital Ticket" && item.first == "Queue"), onClick = { navigate(item.first) }, icon = { Icon(item.second, null) }, label = { Text(item.third) })
            }
        }
    }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {
            when (page) {
                "Home" -> HomeScreen(name, booked, service, date, time, onBook, navigate)
                "Services" -> ServicesScreen(onSelect = { setService(it); navigate("Book Appointment") })
                "Queue" -> QueueScreen(onTicket = { navigate("Digital Ticket") })
                "Bookings" -> BookingsScreen(booked, service, date, time, doctor, onBook)
                "Digital Ticket" -> TicketScreen(service, doctor, date, time)
                "Reminders" -> RemindersScreen()
                "Visit History" -> HistoryScreen()
                "Profile" -> ProfileScreen(name, setName, age, setAge, history, setHistory, navigate)
                "Settings" -> SettingsScreen()
                else -> HomeScreen(name, booked, service, date, time, onBook, navigate)
            }
        }
    }
}

@Composable
fun HomeScreen(name: String, booked: Boolean, service: String, date: String, time: String, onBook: () -> Unit, navigate: (String) -> Unit) {
    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 18.dp), contentPadding = PaddingValues(top = 22.dp, bottom = 20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { Text("Hello, $name 👋", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Navy); Text("Welcome to your community health center", color = Muted) }
        item { Card(colors = CardDefaults.cardColors(containerColor = Teal), shape = RoundedCornerShape(18.dp)) { Column(Modifier.fillMaxWidth().padding(18.dp)) { Text("NEXT APPOINTMENT", color = Color.White.copy(alpha = .8f), fontSize = 12.sp); Text(if (booked) service else "No appointment yet", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold); Text(if (booked) "$date  •  $time" else "Book a clinic service when you are ready", color = Color.White); Spacer(Modifier.height(10.dp)); Button(onClick = onBook, colors = ButtonDefaults.buttonColors(containerColor = Color.White)) { Text(if (booked) "Book Another" else "Book Appointment", color = DeepTeal) } } } }
        item { Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF245A9A)), shape = RoundedCornerShape(18.dp)) { Row(Modifier.fillMaxWidth().padding(18.dp), verticalAlignment = Alignment.CenterVertically) { Column(Modifier.weight(1f)) { Text("LIVE QUEUE", color = Color.White.copy(alpha = .8f)); Text("#A-12", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold); Text("Estimated wait: 20 mins", color = Color.White) }; Icon(Icons.Default.Groups, null, tint = Color.White, modifier = Modifier.size(38.dp)) } } }
        item { Text("Quick Access", fontWeight = FontWeight.Bold, color = Navy, fontSize = 18.sp) }
        item { Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) { QuickTile("Services", Icons.Default.MedicalServices, Modifier.weight(1f)) { navigate("Services") }; QuickTile("My Queue", Icons.Default.Groups, Modifier.weight(1f)) { navigate("Queue") }; QuickTile("Reminders", Icons.Default.Notifications, Modifier.weight(1f)) { navigate("Reminders") } } }
        item { Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) { QuickTile("My Ticket", Icons.Default.QrCode, Modifier.weight(1f)) { navigate("Digital Ticket") }; QuickTile("Visit History", Icons.Default.History, Modifier.weight(1f)) { navigate("Visit History") }; QuickTile("Settings", Icons.Default.Settings, Modifier.weight(1f)) { navigate("Settings") } } }
        item { Text("Health tip", fontWeight = FontWeight.Bold, color = Navy); Text("Stay hydrated and arrive a little before your scheduled appointment.", color = Muted) }
    }
}

@Composable
fun QuickTile(label: String, icon: ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) { Card(modifier.height(94.dp).clickable { onClick() }, colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(14.dp)) { Column(Modifier.fillMaxSize().padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) { Icon(icon, null, tint = Teal); Spacer(Modifier.height(6.dp)); Text(label, fontSize = 11.sp, color = Navy) } } }

@Composable
fun ServicesScreen(onSelect: (String) -> Unit) {
    val services = listOf("General Checkup" to "15 mins • Basic health assessment", "Dental Care" to "20 mins • Oral health services", "Vaccination" to "10 mins • Immunization", "Maternal Care" to "20 mins • Maternal health consultation", "Laboratory Test" to "15 mins • Basic laboratory services")
    Column(Modifier.fillMaxSize().padding(18.dp)) { PageTitle("Our Services", "Choose a service to book an appointment") ; LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) { items(services) { (title, desc) -> Card(Modifier.fillMaxWidth().clickable { onSelect(title) }, colors = CardDefaults.cardColors(containerColor = Color.White)) { Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) { Icon(Icons.Default.MedicalServices, null, tint = Teal, modifier = Modifier.size(30.dp)); Spacer(Modifier.width(14.dp)); Column(Modifier.weight(1f)) { Text(title, fontWeight = FontWeight.Bold, color = Navy); Text(desc, color = Muted, fontSize = 12.sp) }; Icon(Icons.Default.ChevronRight, null) } } } } }
}

@Composable
fun BookingScreen(service: String, setService: (String) -> Unit, doctor: String, setDoctor: (String) -> Unit, date: String, setDate: (String) -> Unit, time: String, setTime: (String) -> Unit, onContinue: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        PageTitle("Book Appointment", "Select your service and preferred schedule")
        Text("1  ━━━━━  2  ━━━━━  3", color = Teal, fontWeight = FontWeight.Bold)
        Text("Service", fontWeight = FontWeight.SemiBold, color = Navy)
        ChoiceField(service, listOf("General Checkup", "Dental Care", "Vaccination", "Maternal Care", "Laboratory Test"), setService)
        Text("Doctor / Health Worker", fontWeight = FontWeight.SemiBold, color = Navy)
        ChoiceField(doctor, listOf("Dr. Maria Reyes", "Nurse Ana Santos", "Dr. Juan Cruz"), setDoctor)
        Text("Preferred Date", fontWeight = FontWeight.SemiBold, color = Navy)
        ChoiceField(date, listOf("Dec 10, 2026", "Dec 11, 2026", "Dec 12, 2026", "Dec 14, 2026"), setDate)
        Text("Available Time Slot", fontWeight = FontWeight.SemiBold, color = Navy)
        ChoiceField(time, listOf("9:00 AM", "10:00 AM", "1:00 PM", "2:00 PM"), setTime)
        Text("Slots shown are sample data. Live availability requires a server connection.", color = Muted, fontSize = 12.sp)
        Spacer(Modifier.weight(1f)); PrimaryButton("Continue", onContinue)
    }
}

@Composable
fun ChoiceField(value: String, options: List<String>, onChoose: (String) -> Unit) { var expanded by remember { mutableStateOf(false) }; Box { OutlinedButton(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) { Text(value, modifier = Modifier.weight(1f), color = Navy); Icon(Icons.Default.ArrowDropDown, null) }; DropdownMenu(expanded, { expanded = false }) { options.forEach { DropdownMenuItem(text = { Text(it) }, onClick = { onChoose(it); expanded = false }) } } } }

@Composable
fun ConfirmationScreen(service: String, doctor: String, date: String, time: String, onTicket: () -> Unit, onHome: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Icon(Icons.Default.CheckCircle, null, tint = Teal, modifier = Modifier.size(76.dp)); Text("Appointment Confirmed!", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Navy); Text("You are all set. We look forward to seeing you.", color = Muted)
        Spacer(Modifier.height(22.dp)); Card(colors = CardDefaults.cardColors(containerColor = Color.White)) { Column(Modifier.fillMaxWidth().padding(18.dp)) { Text(service, fontWeight = FontWeight.Bold, color = Navy); Text(doctor); Text(date); Text(time); Spacer(Modifier.height(12.dp)); Text("Queue Number", color = Muted); Text("#A-12", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Teal) } }
        Spacer(Modifier.height(18.dp)); PrimaryButton("View Digital Ticket", onTicket); OutlinedButton(onClick = onHome, modifier = Modifier.fillMaxWidth()) { Text("Back to Home") }
    }
}

@Composable
fun QueueScreen(onTicket: () -> Unit) { Column(Modifier.fillMaxSize().padding(20.dp)) { PageTitle("Live Queue", "Your queue status at the health center"); Card(colors = CardDefaults.cardColors(containerColor = Teal), shape = RoundedCornerShape(20.dp)) { Column(Modifier.fillMaxWidth().padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally) { Text("YOU ARE NOW", color = Color.White); Text("#A-12", color = Color.White, fontSize = 42.sp, fontWeight = FontWeight.Bold); Text("Now serving: #A-08", color = Color.White); Text("Estimated wait time: 20 mins", color = Color.White) } }; Spacer(Modifier.height(18.dp)); Text("Queue progress", fontWeight = FontWeight.Bold, color = Navy); LinearProgressIndicator(progress = { .65f }, modifier = Modifier.fillMaxWidth(), color = Teal); Spacer(Modifier.height(12.dp)); Text("Please stay near the waiting area. Queue updates shown here are sample values until real-time data is connected.", color = Muted); Spacer(Modifier.height(18.dp)); PrimaryButton("View Digital Ticket", onTicket) } }

@Composable
fun TicketScreen(service: String, doctor: String, date: String, time: String) { Column(Modifier.fillMaxSize().padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally) { PageTitle("My Digital Ticket", "Present this ticket at the clinic"); Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(20.dp)) { Column(Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) { Text(service, fontWeight = FontWeight.Bold, color = Navy); Text(doctor, color = Muted); Spacer(Modifier.height(10.dp)); Text("QUEUE NUMBER", color = Muted); Text("#A-12", fontSize = 38.sp, fontWeight = FontWeight.Bold, color = Teal); Spacer(Modifier.height(14.dp)); Icon(Icons.Default.QrCode2, null, tint = Navy, modifier = Modifier.size(130.dp)); Text("Demo QR placeholder", color = Muted, fontSize = 11.sp); Spacer(Modifier.height(12.dp)); Text("$date • $time", color = Navy); Text("Status: Checked-in", color = Teal, fontWeight = FontWeight.SemiBold) } }; Spacer(Modifier.height(16.dp)); Text("Arrive before your scheduled appointment.", color = Muted) } }

@Composable
fun RemindersScreen() { Column(Modifier.fillMaxSize().padding(18.dp)) { PageTitle("Reminders & Alerts", "Stay updated with appointment notifications"); listOf(Triple(Icons.Default.CalendarMonth, "Upcoming Appointment", "General Checkup • Dec 10, 2026 • 9:00 AM"), Triple(Icons.Default.NotificationsActive, "Queue Turn Approaching", "You will be served soon. Queue #A-12"), Triple(Icons.Default.Favorite, "Health Tip", "Drink water and take care of your health.")).forEach { (ic, title, desc) -> InfoRow(ic, title, desc) } } }

@Composable
fun HistoryScreen() { Column(Modifier.fillMaxSize().padding(18.dp)) { PageTitle("Visit History", "Your previous clinic appointments"); listOf("General Checkup" to "Nov 14, 2026 • Dr. Maria Reyes", "Vaccination" to "Oct 07, 2026 • Nurse Ana", "Dental Care" to "Sep 28, 2026 • Dr. Cruz", "Laboratory Test" to "Sep 16, 2026 • Lab Department").forEach { InfoRow(Icons.Default.History, it.first, it.second + " • Completed") } } }

@Composable
fun ProfileScreen(name: String, setName: (String) -> Unit, age: String, setAge: (String) -> Unit, history: String, setHistory: (String) -> Unit, navigate: (String) -> Unit) {
    Column(Modifier.fillMaxSize().padding(18.dp)) { PageTitle("My Profile", "Manage your personal and health information"); OutlinedTextField(name, setName, label = { Text("Full name") }, modifier = Modifier.fillMaxWidth()); OutlinedTextField(age, setAge, label = { Text("Age") }, modifier = Modifier.fillMaxWidth()); OutlinedTextField(history, setHistory, label = { Text("Basic medical history / allergies") }, modifier = Modifier.fillMaxWidth(), minLines = 2); Spacer(Modifier.height(12.dp)); InfoRow(Icons.Default.MedicalInformation, "Medical Profile", "Essential details for faster clinic check-in"); InfoRow(Icons.Default.History, "Visit History", "View your past appointments", onClick = { navigate("Visit History") }); InfoRow(Icons.Default.Settings, "Settings", "Preferences and privacy", onClick = { navigate("Settings") }); Text("Keep your health details private and updated.", color = Muted, fontSize = 12.sp) }
}

@Composable
fun SettingsScreen() { var notifications by remember { mutableStateOf(true) }; var reminders by remember { mutableStateOf(true) }; Column(Modifier.fillMaxSize().padding(18.dp)) { PageTitle("Settings", "Customize your app preferences"); SettingSwitch("Push notifications", notifications) { notifications = it }; SettingSwitch("Appointment reminders", reminders) { reminders = it }; InfoRow(Icons.Default.Language, "Language", "English"); InfoRow(Icons.Default.Palette, "Theme", "Light"); InfoRow(Icons.Default.Lock, "Privacy Policy", "How your information is handled"); InfoRow(Icons.Default.Description, "Terms & Conditions", "App usage information"); InfoRow(Icons.Default.Help, "Help & Support", "Contact your local health center") } }

@Composable
fun SettingSwitch(label: String, checked: Boolean, onChange: (Boolean) -> Unit) { Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) { Text(label, Modifier.weight(1f), color = Navy); Switch(checked, onChange) } }

@Composable
fun InfoRow(icon: ImageVector, title: String, description: String, onClick: (() -> Unit)? = null) { Row(Modifier.fillMaxWidth().clickable(enabled = onClick != null) { onClick?.invoke() }.padding(vertical = 13.dp), verticalAlignment = Alignment.CenterVertically) { Box(Modifier.size(42.dp).background(Color(0xFFE2F3F2), CircleShape), contentAlignment = Alignment.Center) { Icon(icon, null, tint = Teal) }; Spacer(Modifier.width(12.dp)); Column(Modifier.weight(1f)) { Text(title, fontWeight = FontWeight.SemiBold, color = Navy); Text(description, color = Muted, fontSize = 12.sp) }; Icon(Icons.Default.ChevronRight, null, tint = Muted) }; Divider(color = Color(0xFFE6ECEF)) }

@Composable
fun PageTitle(title: String, subtitle: String) { Text(title, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Navy); Text(subtitle, color = Muted, fontSize = 13.sp, modifier = Modifier.padding(bottom = 14.dp)) }

@Composable
fun PrimaryButton(label: String, onClick: () -> Unit) { Button(onClick = onClick, modifier = Modifier.fillMaxWidth().height(50.dp), shape = RoundedCornerShape(24.dp), colors = ButtonDefaults.buttonColors(containerColor = Teal)) { Text(label, fontWeight = FontWeight.SemiBold) } }
