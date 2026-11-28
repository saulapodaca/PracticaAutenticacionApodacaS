package apodaca.saul.practicaautenticacionapodacas.view.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import apodaca.saul.practicaautenticacionapodacas.R
import apodaca.saul.practicaautenticacionapodacas.ui.theme.Black
import apodaca.saul.practicaautenticacionapodacas.ui.theme.Gray
import apodaca.saul.practicaautenticacionapodacas.ui.theme.Green
import apodaca.saul.practicaautenticacionapodacas.view.components.CustomButton

@Composable
fun MainScreen(
    innerPaddingValues: PaddingValues,
    onNavigateToLogin: () -> Unit = {},
    onNavigateToSignUp: () -> Unit = {}
){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPaddingValues)
            .padding(15.dp)
            .background(Brush.verticalGradient(listOf(Gray, Black), startY = 0f, endY = 600f)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.weight(1f))
        Image(
            painter = painterResource(R.drawable.spotify),
            contentDescription = "spotify logo",
            modifier = Modifier.clip(CircleShape)
        )
        Spacer(Modifier.weight(1f))
        Text(
            text = "Millions of Songs.",
            color = Color.White,
            fontSize = 38.sp,
            fontWeight = FontWeight.Bold
            )
        Text(
            text = "Free on Sporify",
            color = Color.White,
            fontSize = 38.sp,
            fontWeight = FontWeight.Bold)
        Spacer(Modifier.weight(1f))
        Button(
            onClick = {onNavigateToSignUp()},
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Green)
        ) {
            Text(
                text = "Sign up free",
                color = Black,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        CustomButton(Modifier.clickable { }, painterResource(id = R.drawable.google), "Continue with Google")
        Spacer(modifier = Modifier.height(8.dp))
        CustomButton(Modifier.clickable { }, painterResource(id = R.drawable.facebook), "Continue with Facebook")
        Text(
            text = "Log In",
            color = Color.White,
            modifier = Modifier.padding(24.dp)
                .clickable{onNavigateToLogin()},
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.weight(1f))
        
    }
}

@Preview
@Composable
fun MainScreenPreview(){
    MainScreen(PaddingValues())
}