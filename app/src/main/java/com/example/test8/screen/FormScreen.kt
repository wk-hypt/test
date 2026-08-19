package com.example.test8.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.stylusHoverIcon
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.test8.data.BookingData
import com.example.test8.model.Booking

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormScreen (
    navController: NavController
){
    var name by remember { mutableStateOf("") }
    var ic by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var selectedVenue by remember { mutableStateOf(BookingData.venues[0]) }
    var selectedType by remember { mutableStateOf(BookingData.types[0]) }
    var addOn by remember { mutableStateOf(false) }
    var safety by remember { mutableStateOf(false) }
    var dropDownExpanded by remember { mutableStateOf(false) }

    //error
    var errorName by remember { mutableStateOf<String?>(null) }
    var errorIC by remember { mutableStateOf<String?>(null) }
    var errorEmail by remember { mutableStateOf<String?>(null) }
    var errorPhone by remember { mutableStateOf<String?>(null) }
    var errorSafety by remember { mutableStateOf<String?>(null) }

    fun validate(): Boolean{
        errorName = when{
            name.length< 3 -> "Invalid"
            !name.all { it.isLetter() || it.isWhitespace() } -> "Invalid"
            else -> null
        }
        errorIC = when{
            ic.length != 12-> "Invalid"
            !ic.all { it.isDigit() } -> "Invalid"
            else -> null
        }
        errorEmail = when{
            !email.contains("@") && !email.contains("gmail.com")-> "Invalid"
            else -> null
        }
        errorPhone = when{
            phone.length >11 || phone.length<10 -> "Invalid"
            !phone.all { it.isDigit() } -> "Invalid"
            else -> null
        }
        errorSafety = if(!safety) "Need to be checked" else null

        return errorName == null && errorIC == null && errorEmail == null && errorPhone == null && errorSafety == null
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Book Equipment", style = MaterialTheme.typography.headlineMedium)
                },
                navigationIcon = {
                    IconButton(onClick = {
                        navController.popBackStack()
                    }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) {padding ->
        Card(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(modifier = Modifier.fillMaxWidth().padding(16.dp).verticalScroll(
                rememberScrollState()
            ), verticalArrangement = Arrangement.spacedBy(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        errorName = null
                    },
                    label = {Text("Name")},
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {Icon(Icons.Filled.Person, contentDescription = null)},
                    singleLine = true,
                    isError = (errorName != null),
                    supportingText = {errorName?.let { Text(it) }
                    }
                )

                OutlinedTextField(
                    value = ic,
                    onValueChange = {input ->
                        if (input.all { it.isDigit() }&& input.length <= 12) {
                            ic = input
                            errorIC = null
                        }
                    },
                    label = {Text("IC Number")},
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    isError = (errorIC != null),
                    supportingText = {errorIC?.let { Text(it) }
                    }
                )

                OutlinedTextField(
                    value = email,
                    onValueChange = {
                        email = it
                        errorEmail = null
                    },
                    label = {Text("Email Address")},
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {Icon(Icons.Filled.Email, contentDescription = null)},
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    isError = (errorEmail != null),
                    supportingText = {errorEmail?.let { Text(it) }
                    }
                )

                OutlinedTextField(
                    value = phone,
                    onValueChange = {
                        phone = it
                        errorPhone = null
                    },
                    label = {Text("Phone Number")},
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {Icon(Icons.Filled.Phone, contentDescription = null)},
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    isError = (errorPhone != null),
                    supportingText = {errorPhone?.let { Text(it) }
                    }
                )

                ExposedDropdownMenuBox(
                    expanded = dropDownExpanded,
                    onExpandedChange = {dropDownExpanded = !dropDownExpanded}
                ) {
                    OutlinedTextField(
                        value = selectedVenue,
                        onValueChange = {},
                        label = {Text("Sport Venue")},
                        modifier = Modifier.menuAnchor().fillMaxWidth(),
                        leadingIcon = {Icon(Icons.Filled.Sports, contentDescription = null)},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropDownExpanded)}
                    )

                    ExposedDropdownMenu(
                        expanded = dropDownExpanded,
                        onDismissRequest = {dropDownExpanded = false}
                    ) {
                        BookingData.venues.forEach {
                            venue ->
                            DropdownMenuItem(
                                text = {Text(venue)},
                                onClick = {
                                    selectedVenue = venue
                                    dropDownExpanded = false
                                }
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    BookingData.types.forEach { type ->
                        Row(
                            modifier = Modifier.fillMaxWidth().selectable(
                                selected = (selectedType == type),
                                role = Role.RadioButton,
                                onClick = {selectedType = type}
                            )
                        ) {
                            RadioButton(selected = (selectedType == type), onClick = {selectedType = type})
                            Spacer(Modifier.width(16.dp))
                            Text(type, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth().selectable(
                        selected = (addOn),
                        role = Role.Checkbox,
                        onClick = {addOn = !addOn}
                    )
                ) {
                    Checkbox(checked = addOn, onCheckedChange = {addOn = it})
                    Spacer(Modifier.width(16.dp))
                    Text("Request Day Locker Pass (+RM5)", style = MaterialTheme.typography.bodyMedium)
                }

                Row(
                    modifier = Modifier.fillMaxWidth().selectable(
                        selected = (safety),
                        role = Role.Checkbox,
                        onClick = {safety = !safety}
                    )
                ) {
                    Checkbox(checked = safety, onCheckedChange = {safety = it})
                    Spacer(Modifier.width(16.dp))
                    Text("I agree to the Equipment Damage & Safety Rules", style = MaterialTheme.typography.bodyMedium)
                }

                errorSafety?.let{
                    Text(it, style = MaterialTheme.typography.bodyMedium, color = Color.Red, fontWeight = FontWeight.Bold)
                }

                Button(onClick = {
                    if (validate()){
                    val nextId = (BookingData.data.maxOfOrNull { it.id }?:0)+1
                    val new = Booking(
                        id = nextId,
                        name = name,
                        ic = ic,
                        email = email,
                        phone = phone,
                        venue = selectedVenue,
                        type = selectedType,
                        addOn = addOn,
                        safety = safety
                    )
                    BookingData.addData(new)
                    navController.navigate("detail/${new.id}")
                }},
                    enabled = name.isNotBlank() && ic.isNotBlank() && email.isNotBlank() && phone.isNotBlank()) {
                    Text("Confirm Booking")
                }
            }
        }
    }
}