package pnm.tigad.a30daysapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.annotation.DrawableRes


// --------------------------------------------------------------
// DATA CLASS
// --------------------------------------------------------------
data class FoodTask(
    val day: Int,
    val title: String,
    val description: String,
    @DrawableRes val imageRes: Int
)

// --------------------------------------------------------------
// DATA DUMMY (Menggunakan Composable untuk mengambil String Resources)
// --------------------------------------------------------------
@Composable
fun getFoodTasks(): List<FoodTask> {
    val descriptions = stringArrayResource(id = R.array.food_descriptions)

    val titles = listOf(
        "BAKSO", "STEAK", "RISOL", "KIMBAB", "NASI GORENG",
        "TAKOYAKI", "SUSHI", "AYAM PENYET", "SOTO BETAWI", "IGA BAKAR",
        "MANGO STICKY RICE", "GULAI AYAM", "BURGER", "AYAM CRISPY", "WAFFLE",
        "DIMSUM", "DORAYAKI", "PEMPEK", "PASTEL", "CHICKEN KATSU CURRY RICE",
        "TOPPOKI", "MARTABAK MANIS", "MOCHI STRAWBERRY", "COOKIES", "DONAT",
        "PISANG AROMA", "TELUR GULUNG", "CIRENG", "LUPIS", "ROTI MARYAM"
    )

    val imageResources = listOf(
        R.drawable.foto1, R.drawable.foto2, R.drawable.foto3, R.drawable.foto4, R.drawable.foto5,
        R.drawable.foto6, R.drawable.foto7, R.drawable.foto8, R.drawable.foto9, R.drawable.foto10,
        R.drawable.foto11, R.drawable.foto12, R.drawable.foto13, R.drawable.foto14, R.drawable.foto15,
        R.drawable.foto16, R.drawable.foto17, R.drawable.foto18, R.drawable.foto19, R.drawable.foto20,
        R.drawable.foto21, R.drawable.foto22, R.drawable.foto23, R.drawable.foto24, R.drawable.foto25,
        R.drawable.foto26, R.drawable.foto27, R.drawable.foto28, R.drawable.foto29, R.drawable.foto30
    )

    return (1..30).map { day ->
        FoodTask(
            day = day,
            title = titles[day - 1],
            description = descriptions[day - 1],
            imageRes = imageResources[day - 1]
        )
    }
}


// --------------------------------------------------------------
// ITEM CARD + ANIMASI HOVER-LIKE
// --------------------------------------------------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodItem(task: FoodTask, modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }
    var isPressed by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 1.03f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "Card Scale"
    )

    val elevation by animateDpAsState(
        targetValue = if (isPressed) 10.dp else 2.dp,
        label = "Card Elevation"
    )

    Card(
        modifier = modifier
            .padding(12.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = {
                        isPressed = true
                        tryAwaitRelease()
                        isPressed = false
                        expanded = !expanded
                    }
                )
            }
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = Spring.StiffnessLow
                )
            ),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = elevation)
    ) {

        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = stringResource(R.string.day_format, task.day),
                style = MaterialTheme.typography.labelLarge
            )

            Text(
                text = task.title,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Image(
                painter = painterResource(task.imageRes),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
                    .clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Crop
            )

            if (expanded) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = task.description,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}


// --------------------------------------------------------------
// LIST
// --------------------------------------------------------------
@Composable
fun FoodList(tasks: List<FoodTask>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(tasks) { task ->
            FoodItem(task = task)
        }
    }
}

// --------------------------------------------------------------
// APP CONTAINER
// --------------------------------------------------------------
@Composable
fun FoodApp() {
    val foodTasks = getFoodTasks()

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.padding(top = 16.dp)) {

                Text(
                    text = stringResource(R.string.main_header),
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                FoodList(tasks = foodTasks)
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun FoodPreview() {
    FoodApp()
}


// --------------------------------------------------------------
// MAIN ACTIVITY
// --------------------------------------------------------------
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FoodApp()
        }
    }
}