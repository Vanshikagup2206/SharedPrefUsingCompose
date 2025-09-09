package com.vanshika.sharedprefusingcompose

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.vanshika.sharedprefusingcompose.ui.theme.SharedPrefUsingComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SharedPrefUsingComposeTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LoginScreen()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(){
    val context = LocalContext.current
    val sharedPreferences = context.getSharedPreferences("", Context.MODE_PRIVATE)
    var username by remember { mutableStateOf(sharedPreferences.getString("username","")) }
    var password by remember { mutableStateOf("") }
    var rememberMe by remember { mutableStateOf(sharedPreferences.getBoolean("remember", false)) }
    var loginMessage by remember { mutableStateOf("") }
    
    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(
            value = username.toString(),
            onValueChange = {username = it},
            label = { Text(text = "Username")},
            modifier = Modifier.fillMaxWidth()
        )
        
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {password = it},
            label = { Text(text = "Password")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = rememberMe,
                onCheckedChange = {rememberMe = it}
            )
            
            Text(text = "Remember Me")
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Button(onClick = {
            if(username == "admin" && password == "1234"){
                loginMessage = "Login successfully...."
                if(rememberMe){
                    sharedPreferences.edit().apply{
                        putString("username", username)
                        putBoolean("remember", true)
                    }
                }else{
                    sharedPreferences.edit().clear().apply()
                }
            }else{
                loginMessage = "Invalid credentials....."
            }
        },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Login")
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(text = loginMessage)
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SharedPrefUsingComposeTheme {
        LoginScreen()
    }
}