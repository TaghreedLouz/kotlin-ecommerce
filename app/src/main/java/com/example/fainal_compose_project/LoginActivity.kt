package com.example.fainal_compose_project

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private fun validatePhone(phone: String): String? {
    if (phone.isBlank()) return "Enter phone number"

    if (!phone.matches(Regex("^[0-9]{8,}$"))) {
        return "Phone number must contain at least 8 digits and numbers only"
    }

    return null
}



@Composable
fun LoginScreen(onLoginClick: () -> Unit = {}) {
    var phoneNumber by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xffCFD0C3))
    ) {
        LoginHeaderImage()

        LoginFormSection(
            phoneNumber = phoneNumber,
            errorMessage = errorMessage,
            onPhoneNumberChange = {
                phoneNumber = it
                errorMessage = null
            },
            onLoginClick = {
                val error = validatePhone(phoneNumber)

                if (error != null) {
                    errorMessage = error
                } else {
                    errorMessage = null
                    onLoginClick()
                }
            }
        )
    }
}


@Composable
private fun LoginHeaderImage() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(280.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.login_img),
            contentDescription = "Login Image",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )


        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .align(Alignment.BottomCenter)
                .background(
                    brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color(0xffCFD0C3).copy(alpha = 50f)
                        )
                    )
                )
        )
    }
}



@Composable
private fun LoginFormSection(
    phoneNumber: String,
    errorMessage: String?,
    onPhoneNumberChange: (String) -> Unit,
    onLoginClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .padding(vertical = 15.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        LoginPhoneField(
            phoneNumber = phoneNumber,
            onPhoneNumberChange = onPhoneNumberChange,
            isError = errorMessage != null
        )

        errorMessage?.let { msg ->
            Text(
                text = msg,
                color = Color.Red,
                fontSize = 13.sp,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }

        LoginActions(onLoginClick = onLoginClick)
        LoginDivider()
        LoginSocialButtons()
    }
}

@Composable
private fun LoginPhoneField(
    phoneNumber: String,
    onPhoneNumberChange: (String) -> Unit,
    isError: Boolean
) {
    Text(
        text = "Your Phone number",
        fontSize = 16.sp,
        fontWeight = FontWeight.Medium,
        color = Color(0xFF333333),
        modifier = Modifier.padding(horizontal = 20.dp)
    )

    OutlinedTextField(
        value = phoneNumber,
        onValueChange = onPhoneNumberChange,
        placeholder = {
            Text(
                text = "Enter Your Phone Number",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Gray
            )
        },
        leadingIcon = {
            Text(
                text = "+972",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black,
                modifier = Modifier.padding(start = 12.dp, end = 4.dp)
            )
        },
        isError = isError,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
        singleLine = true,
        shape = RoundedCornerShape(8.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = Color.White,
            focusedContainerColor = Color.White,
            errorContainerColor = Color(0xFFFFF0F0),
            unfocusedBorderColor = Color.Transparent,
            focusedBorderColor = Color(0xFFAD2629),
            errorBorderColor = Color.Red
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
    )
}

@Composable
private fun LoginActions(onLoginClick: () -> Unit) {
    Text(
        text = "Sign in with Email",
        color = Color(0xFFAD2629),
        fontSize = 13.sp,
        fontWeight = FontWeight.Medium,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth()
    )

    Button(
        onClick = onLoginClick,
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFAD2629)),
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .padding(horizontal = 20.dp)
    ) {
        Text(text = "Login", fontSize = 16.sp, color = Color.White)
    }

    Text(
        modifier = Modifier.padding(horizontal = 20.dp),
        text = buildAnnotatedString {
            append("By clicking login you agree to our ")

            withStyle(SpanStyle(color = Color(0xFF1877F2))) {
                append("terms & conditions")
            }

            append("\nand ")

            withStyle(SpanStyle(color = Color(0xFF1877F2))) {
                append("privacy policy")
            }
        },
        fontSize = 16.sp,
        color = Color(0xFF555555),
        lineHeight = 18.sp
    )
}



@Composable
private fun LoginDivider() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 20.dp, bottom = 50.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        HorizontalDivider(modifier = Modifier.weight(1f), color = Color.White)
        Text(text = " OR ", fontSize = 18.sp, color = Color.Black)
        HorizontalDivider(modifier = Modifier.weight(1f), color = Color.White)
    }
}



@Composable
private fun LoginSocialButtons() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        LoginSocialButton(R.drawable.google, "Google") {}
        Spacer(Modifier.width(20.dp))
        LoginSocialButton(R.drawable.facebook, "Facebook") {}
        Spacer(Modifier.width(20.dp))
        LoginSocialButton(R.drawable.twitter, "Twitter") {}
    }
}

@Composable
private fun LoginSocialButton(
    iconRes: Int,
    description: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(52.dp)
            .clip(CircleShape)
            .background(Color.White)
            .border(1.dp, Color(0xFFE0E0E0), CircleShape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = description,
            modifier = Modifier.size(24.dp)
        )
    }
}