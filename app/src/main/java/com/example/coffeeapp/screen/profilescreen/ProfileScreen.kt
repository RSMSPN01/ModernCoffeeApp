package com.example.coffeeapp.screen.profilescreen

import com.example.coffeeapp.R
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.coffeeapp.screen.ui_components.AppScaffold
import com.example.coffeeapp.screen.ui_components.PrimaryButton
import com.example.coffeeapp.ui.theme.AppDims
import com.example.coffeeapp.ui.theme.AppShapes
import com.example.coffeeapp.ui.theme.AppTheme
import com.example.coffeeapp.ui.theme.appCard
import com.example.coffeeapp.viewmodel.ProfileViewModel
import com.example.coffeeapp.viewmodel.ThemeMode
import com.example.coffeeapp.viewmodel.ThemeViewModel
import com.example.coffeeapp.viewmodel.emailError
import com.example.coffeeapp.viewmodel.nameError

@Composable
fun ProfileScreen(
    navController: NavHostController,
    profileViewModel: ProfileViewModel,
    themeViewModel: ThemeViewModel
) {
    val profile by profileViewModel.profile.collectAsState()
    val themeMode by themeViewModel.mode.collectAsState()
    var editing by rememberSaveable { mutableStateOf(false) }
    var nameInput by rememberSaveable { mutableStateOf("") }
    var emailInput by rememberSaveable { mutableStateOf("") }
    var nameErr by rememberSaveable { mutableStateOf<String?>(null) }
    var emailErr by rememberSaveable { mutableStateOf<String?>(null) }
    var showThemeDialog by rememberSaveable { mutableStateOf(false) }
    val colors = AppTheme.colors

    AppScaffold(
        navController = navController,
        page = "Profile",
        topBar = { ProfileScreenTopBar() }
    ) { innerpadding ->
      Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerpadding)
            .consumeWindowInsets(innerpadding)
            .imePadding(),
        contentAlignment = Alignment.TopCenter
      ) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .widthIn(max = AppDims.MaxContentWidth)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = AppDims.ScreenPadding)
        ) {

            Spacer(modifier = Modifier.height(32.dp))

            // Profile Picture
            Box(
                modifier = Modifier
                    .size(108.dp)
                    .align(Alignment.CenterHorizontally)
                    .background(
                        color = colors.softFill,
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_profile),
                    contentDescription = "Profile picture",
                    tint = colors.primary,
                    modifier = Modifier.size(58.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (editing) {
                OutlinedTextField(
                    value = nameInput,
                    onValueChange = {
                        nameInput = it
                        nameErr = null
                    },
                    label = { Text("Name") },
                    isError = nameErr != null,
                    supportingText = nameErr?.let { { Text(it) } },
                    singleLine = true,
                    shape = AppShapes.Small,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = emailInput,
                    onValueChange = {
                        emailInput = it
                        emailErr = null
                    },
                    label = { Text("Email") },
                    isError = emailErr != null,
                    supportingText = emailErr?.let { { Text(it) } },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    shape = AppShapes.Small,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = { editing = false },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = AppDims.ButtonHeight),
                        shape = AppShapes.Button,
                        border = BorderStroke(1.dp, colors.outline)
                    ) {
                        Text("Cancel", color = colors.text, fontWeight = FontWeight.SemiBold)
                    }
                    PrimaryButton(
                        text = "Save",
                        onClick = {
                            nameErr = nameError(nameInput)
                            emailErr = emailError(emailInput)
                            if (profileViewModel.save(nameInput, emailInput)) editing = false
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            } else {
                // Name
                Text(
                    text = profile.name,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.text,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Email
                Text(
                    text = profile.email,
                    fontSize = 14.sp,
                    color = colors.mutedText,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                TextButton(
                    onClick = {
                        nameInput = profile.name
                        emailInput = profile.email
                        nameErr = null
                        emailErr = null
                        editing = true
                    },
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text("Edit Profile", color = colors.primary)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Address
            Text(
                text = "Address",
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                color = colors.text
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Kangra,\nHimachal Pradesh\n1777033",
                fontSize = 14.sp,
                lineHeight = 21.sp,
                color = colors.mutedText
            )

            Spacer(modifier = Modifier.height(36.dp))

            // Navigation Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .appCard()
                    .padding(vertical = 8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showThemeDialog = true }
                        .heightIn(min = 56.dp)
                        .padding(horizontal = 18.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_sun),
                        contentDescription = "Change Theme",
                        tint = colors.primary,
                        modifier = Modifier.size(24.dp)
                    )

                    Spacer(modifier = Modifier.width(20.dp))

                    Text(
                        text = "Theme",
                        fontSize = 16.sp,
                        color = colors.text,
                        modifier = Modifier.weight(1f)
                    )

                    Text(
                        text = themeMode.label,
                        fontSize = 14.sp,
                        color = colors.mutedText
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {}
                        .heightIn(min = 56.dp)
                        .padding(horizontal = 18.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_settings),
                        contentDescription = "Change Settings",
                        tint = colors.primary,
                        modifier = Modifier.size(24.dp)
                    )

                    Spacer(modifier = Modifier.width(20.dp))

                    Text(
                        text = "Settings",
                        fontSize = 16.sp,
                        color = colors.text
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
      }
    }

    if (showThemeDialog) {
        AlertDialog(
            onDismissRequest = { showThemeDialog = false },
            title = { Text("Theme") },
            text = {
                Column {
                    ThemeMode.entries.forEach { mode ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .selectable(
                                    selected = mode == themeMode,
                                    role = Role.RadioButton,
                                    onClick = {
                                        themeViewModel.setMode(mode)
                                        showThemeDialog = false
                                    }
                                )
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = mode == themeMode,
                                onClick = null,
                                colors = RadioButtonDefaults.colors(selectedColor = colors.primary)
                            )
                            Spacer(Modifier.width(12.dp))
                            Text(mode.label)
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showThemeDialog = false }) { Text("Close") }
            }
        )
    }
}
