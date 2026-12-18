package hr.restaurantdiary

import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import hr.restaurantdiary.ui.theme.RestaurantDiaryTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )

        // Pokretanje aplikacije i prikaz početnog zaslona.
        setContent {
            RestaurantDiaryTheme {
                HomeScreen(
                    onAddRestaurant = {
                        // Otvaranje zaslona za unos restorana dolazi u sljedećoj verziji.
                        Toast.makeText(
                            this,
                            "Dodavanje restorana dolazi u sljedećoj verziji.",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                )
            }
        }
    }
}
