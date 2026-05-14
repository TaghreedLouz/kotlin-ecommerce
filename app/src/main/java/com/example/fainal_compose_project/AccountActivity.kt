package com.example.fainal_compose_project

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountScreen(
    navController:     NavController,
    viewModel: ProductModel
) {
    var showSheet by remember { mutableStateOf(false) }

    var name  by remember { mutableStateOf("Mona Fadl Al-Harthy") }
    var phone by remember { mutableStateOf("009665211043") }
    var email by remember { mutableStateOf("Mona.Fadl@gmail.com") }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Account", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color(0xFFF5F5F5)
                )
            )
        },
        bottomBar = {
            BottomNavBar(
                navController = navController,
                cartCount     = viewModel.cartCount
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(padding)
                .padding(20.dp)
        ) {

            AccountInfo(
                name        = name,
                phone       = phone,
                email       = email,
                onEditClick = { showSheet = true }
            )

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 10.dp),
                color    = Color.Gray
            )

            AccountListItem(
                icon  = R.drawable.ic_my_order,
                title = "My Orders",
                badge = if (viewModel.orders.isNotEmpty()) "${viewModel.orders.size}" else "",
                onClick = { navController.navigate("orders") }
            )

            AccountListItem(icon = R.drawable.ic_payment_method, title = "Payment method")
            AccountListItem(icon = R.drawable.ic_shipping_address, title = "Shipping address")

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 10.dp),
                color    = Color.LightGray
            )

            AccountListItem(R.drawable.ic_fqa, "FQA")
            AccountListItem(R.drawable.ic_invite_friends, "Invite friends")
            AccountListItem(R.drawable.settings, "Settings")

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 10.dp),
                color    = Color.LightGray
            )

            AccountListItem(
                icon    = R.drawable.ic_logout,
                title   = "Logout",
                onClick = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }

    if (showSheet) {
        EditProfileBottomSheet(
            name      = name,
            phone     = phone,
            email     = email,
            onDismiss = { showSheet = false },
            onDone    = { n, p, e ->
                name  = n
                phone = p
                email = e
                showSheet = false
            }
        )
    }
}

@Composable
private fun AccountInfo(
    name:        String,
    phone:       String,
    email:       String,
    onEditClick: () -> Unit
) {
    Row(
        modifier          = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Bottom
    ) {
        AccountProfileImg()
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f).padding(bottom = 10.dp)) {
            Text(name,  fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Spacer(Modifier.height(15.dp))
            Text(phone, fontSize = 12.sp, color = Color.Gray)
            Spacer(Modifier.height(15.dp))
            Text(email, fontSize = 12.sp, color = Color.Gray)
        }
        Icon(
            imageVector        = Icons.Default.Edit,
            contentDescription = "Edit",
            tint               = Color.Blue,
            modifier           = Modifier.clickable { onEditClick() }
        )
    }
}

@Composable
private fun AccountListItem(
    icon:    Int,
    title:   String,
    badge:   String = "",
    onClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter            = painterResource(icon),
            contentDescription = title,
            modifier           = Modifier.size(22.dp)
        )
        Spacer(Modifier.width(12.dp))
        Text(title, modifier = Modifier.weight(1f))
        if (badge.isNotEmpty()) {
            Text(badge, color = Color.Red, fontWeight = FontWeight.Bold)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun EditProfileBottomSheet(
    name:      String,
    phone:     String,
    email:     String,
    onDismiss: () -> Unit,
    onDone:    (String, String, String) -> Unit
) {
    var n     by remember { mutableStateOf(name) }
    var p     by remember { mutableStateOf(phone) }
    var e     by remember { mutableStateOf(email) }
    var error by remember { mutableStateOf("") }

    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier            = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditProfileField("Name",  n) { n = it }
            EditProfileField("Phone", p) { p = it }
            EditProfileField("Email", e) { e = it }

            if (error.isNotEmpty()) Text(error, color = Color.Red)

            Button(
                colors   = ButtonDefaults.buttonColors(containerColor = Color(0xFF8B1A1A)),
                onClick  = {
                    error = ""
                    if (n.isBlank())                       { error = "Name required"; return@Button }
                    if (!p.matches(Regex("^[0-9]{8,}$"))) { error = "Invalid phone"; return@Button }
                    if (!e.contains("@"))                  { error = "Invalid email"; return@Button }
                    onDone(n, p, e)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Done")
            }
        }
    }
}

@Composable
fun AccountProfileImg() {
    Box {
        Image(
            painter            = painterResource(R.drawable.profile_img),
            contentDescription = "Profile",
            contentScale       = ContentScale.Crop,
            modifier           = Modifier
                .size(90.dp)
                .clip(RoundedCornerShape(15.dp))
        )
        Box(
            modifier         = Modifier
                .align(Alignment.BottomEnd)
                .size(26.dp)
                .clip(CircleShape)
                .background(Color(0xFF8B1A1A)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter            = painterResource(R.drawable.ic_camera),
                contentDescription = "Change Photo",
                tint               = Color.White,
                modifier           = Modifier.size(14.dp)
            )
        }
    }
}

@Composable
fun EditProfileField(
    label:         String,
    value:         String,
    onValueChange: (String) -> Unit
) {
    Column {
        Text(label, fontSize = 13.sp)
        OutlinedTextField(
            value         = value,
            onValueChange = onValueChange,
            modifier      = Modifier.fillMaxWidth(),
            shape         = RoundedCornerShape(10.dp),
            colors        = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor    = Color.Transparent,
                focusedBorderColor      = Color(0xFF8B1A1A),
                unfocusedContainerColor = Color(0xFFF5F0F0),
                focusedContainerColor   = Color(0xFFF5F0F0)
            )
        )
    }
}