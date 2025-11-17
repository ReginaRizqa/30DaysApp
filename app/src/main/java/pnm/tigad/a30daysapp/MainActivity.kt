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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview


// --------------------------------------------------------------
// DATA CLASS
// --------------------------------------------------------------
data class WellnessTask(
    val day: Int,
    val title: String,
    val description: String,
    val imageRes: Int
)


// --------------------------------------------------------------
// DATA DUMMY
// --------------------------------------------------------------
val wellnessTasks = listOf(
    WellnessTask(
        day = 1,
        title = "BAKSO",
        description = "Bakso adalah hidangan populer khas Indonesia yang terbuat dari daging sapi giling berbentuk bulat dan disajikan dalam kuah kaldu yang gurih. Makanan ini sering ditemani mie, tahu, sayuran, dan sambal yang membuat rasanya semakin nikmat. Sebagai comfort food sejuta umat, bakso cocok disantap kapan saja, terutama saat cuaca dingin.",
        imageRes = R.drawable.foto1
    ),
    WellnessTask(
        day = 2,
        title = "STEAK",
        description = "Steak adalah potongan daging sapi yang dimasak dengan teknik panggang atau pan-seared hingga menghasilkan aroma dan tekstur yang khas. Dengan tingkat kematangan yang bisa disesuaikan, steak memberikan pengalaman rasa yang premium. Disajikan bersama saus dan sayuran, steak menjadi hidangan pilihan bagi pecinta daging.",
        imageRes = R.drawable.foto2
    ),
    WellnessTask(
        day = 3,
        title = "RISOL",
        description = "Risol adalah camilan gurih berisi ragout ayam atau sayuran, dibalut kulit tipis lalu digoreng hingga renyah. Rasa creamy dari isian berpadu dengan kerenyahan kulit membuat risol menjadi favorit di berbagai acara. Cocok dinikmati sebagai teman teh atau camilan di waktu santai.",
        imageRes = R.drawable.foto3
    ),
    WellnessTask(
        day = 4,
        title = "KIMBAB",
        description = "Kimbab adalah makanan khas Korea berupa nasi yang digulung dengan rumput laut berisi sayuran, telur, atau daging. Rasanya segar dan ringan dengan tekstur yang bervariasi dalam satu gigitan. Sebagai makanan praktis, kimbab sering dibawa untuk piknik atau bekal harian.",
        imageRes = R.drawable.foto4
    ),
    WellnessTask(
        day = 5,
        title = "NASI GORENG",
        description = "Nasi goreng adalah olahan nasi yang ditumis bersama bumbu dan kecap sehingga menghasilkan rasa gurih dan aroma khas. Makanan ini sangat fleksibel karena dapat ditambah telur, ayam, atau bakso sesuai selera. Sebagai comfort food Indonesia, nasi goreng selalu menjadi pilihan cepat dan lezat kapan saja.",
        imageRes = R.drawable.foto5
    ),
    WellnessTask(
        day = 6,
        title = "TAKOYAKI",
        description = "Takoyaki adalah jajanan Jepang berbentuk bola berisi potongan gurita, dimasak di cetakan khusus hingga renyah di luar dan lembut di dalam. Disajikan dengan saus khas dan taburan bonito flakes, takoyaki terkenal karena teksturnya yang unik dan rasa gurihnya yang menggugah selera.",
        imageRes = R.drawable.foto6
    ),
    WellnessTask(
        day = 7,
        title = "SUSHI",
        description = "Sushi adalah makanan Jepang berbahan dasar nasi yang dibumbui cuka dan dipadukan dengan ikan, telur, atau sayuran. Rasanya ringan dengan perpaduan segar dari bahan-bahannya. Sushi dikenal sebagai hidangan yang menonjolkan kesegaran dan keaslian rasa.",
        imageRes = R.drawable.foto7
    ),
    WellnessTask(
        day = 8,
        title = "AYAM PENYET",
        description = "Ayam penyet adalah ayam goreng yang dipenyet bersama sambal pedas sehingga menghasilkan cita rasa kuat dan menggugah selera. Tekstur ayamnya yang renyah berpadu dengan sambal yang khas membuat hidangan ini menjadi favorit pecinta makanan pedas di Indonesia.",
        imageRes = R.drawable.foto8
    ),
    WellnessTask(
        day = 9,
        title = "SOTO BETAWI",
        description = "Soto Betawi adalah soto khas Jakarta dengan kuah santan atau susu yang gurih dan kaya rempah. Daging sapi yang lembut membuat rasanya semakin mantap. Kuahnya yang creamy menjadi ciri khas yang membedakannya dari soto lainnya.",
        imageRes = R.drawable.foto9
    ),
    WellnessTask(
        day = 10,
        title = "IGA BAKAR",
        description = "Iga bakar adalah hidangan iga sapi yang dibumbui dan dibakar hingga menghasilkan lapisan karamelisasi yang kaya rasa. Tekstur daging yang empuk dan bumbunya yang meresap menjadikan hidangan ini sangat memuaskan, terutama saat disajikan dengan sambal dan nasi hangat.",
        imageRes = R.drawable.foto10
    ),
    WellnessTask(
        day = 11,
        title = "MANGO STICKY RICE",
        description = "Mango sticky rice adalah dessert Thailand yang menggabungkan ketan manis dan mangga segar. Perpaduan rasa manis dan segar menciptakan cita rasa tropis yang menenangkan. Hidangan ini populer sebagai makanan penutup yang sederhana namun memanjakan lidah.",
        imageRes = R.drawable.foto11
    ),
    WellnessTask(
        day = 12,
        title = "GULAI AYAM",
        description = "Gulai ayam adalah masakan ayam berkuah santan dengan bumbu rempah yang kaya. Rasanya gurih dan hangat dengan aroma khas Nusantara. Kuahnya yang kental dan bumbunya yang meresap membuat gulai menjadi hidangan yang sangat memuaskan.",
        imageRes = R.drawable.foto12
    ),
    WellnessTask(
        day = 13,
        title = "BURGER",
        description = "Burger adalah roti lapis berisi daging sapi, keju, sayuran, dan saus yang menghadirkan kombinasi rasa gurih dan juicy. Makanan ini praktis dan penuh cita rasa. Sebagai makanan cepat saji yang populer, burger memiliki banyak variasi sesuai selera.",
        imageRes = R.drawable.foto13
    ),
    WellnessTask(
        day = 14,
        title = "AYAM CRISPY",
        description = "Ayam crispy adalah ayam goreng berlapis tepung renyah yang gurih dan menggugah selera. Teksturnya yang crunchy menjadi daya tarik utama. Hidangan ini sering disajikan dengan saus pedas atau manis untuk menambah kelezatan.",
        imageRes = R.drawable.foto14
    ),
    WellnessTask(
        day = 15,
        title = "WAFFLE",
        description = "Waffle adalah pastry dengan tekstur renyah di luar dan lembut di dalam. Biasanya disajikan dengan madu, es krim, atau buah sebagai topping. Sebagai dessert atau sarapan, waffle selalu menjadi pilihan favorit.",
        imageRes = R.drawable.foto15
    ),
    WellnessTask(
        day = 16,
        title = "DIMSUM",
        description = "Dimsum adalah hidangan kecil khas Tiongkok seperti siomay, hakau, hingga dumpling, yang dikukus atau digoreng. Rasanya lembut dan gurih. Dimsum sering disajikan bersama saus chili oil dan teh hangat.",
        imageRes = R.drawable.foto16
    ),
    WellnessTask(
        day = 17,
        title = "DORAYAKI",
        description = "Dorayaki adalah kue Jepang berbentuk bulat berisi pasta kacang merah yang manis. Teksturnya lembut seperti pancake dan menjadi camilan populer karena rasanya yang sederhana namun memuaskan.",
        imageRes = R.drawable.foto17
    ),
    WellnessTask(
        day = 18,
        title = "PEMPEK",
        description = "Pempek adalah makanan khas Palembang yang terbuat dari ikan dan sagu, disajikan dengan kuah cuko yang asam pedas. Teksturnya kenyal dengan rasa yang khas, dan memiliki banyak variasi seperti kapal selam, lenjer, dan adaan.",
        imageRes = R.drawable.foto18
    ),
    WellnessTask(
        day = 19,
        title = "PASTEL",
        description = "Pastel adalah pastry goreng berisi bihun, telur, ayam, dan sayuran. Rasanya gurih dengan kulit yang renyah. Sebagai camilan tradisional, pastel menjadi favorit di berbagai acara.",
        imageRes = R.drawable.foto19
    ),
    WellnessTask(
        day = 20,
        title = "CHICKEN KATSU CURRY RICE",
        description = "Chicken katsu curry rice adalah hidangan Jepang berupa ayam goreng tepung renyah yang disajikan dengan kuah kari. Kombinasi rasa katsu yang crispy dengan kari yang hangat sangat menggugah selera. Hidangan ini populer karena porsinya yang mengenyangkan dan kaya rasa.",
        imageRes = R.drawable.foto20
    ),
    WellnessTask(
        day = 21,
        title = "TOPPOKI",
        description = "Toppoki adalah kue beras khas Korea yang disajikan dengan saus gochujang pedas manis. Teksturnya kenyal dan kaya rasa. Street food populer ini sangat cocok dijadikan camilan hangat.",
        imageRes = R.drawable.foto21
    ),
    WellnessTask(
        day = 22,
        title = "MARTABAK MANIS",
        description = "Martabak manis adalah dessert khas Indonesia dengan tekstur lembut dan topping seperti coklat, kacang, atau keju. Rasanya manis dan memanjakan lidah. Versi tebal dan tipisnya menambah variasi yang digemari.",
        imageRes = R.drawable.foto22
    ),
    WellnessTask(
        day = 23,
        title = "MOCHI STRAWBERRY",
        description = "Mochi strawberry adalah kue Jepang berbentuk bulat dengan kulit lembut dan isi stroberi segar serta krim. Perpaduan manis dan segarnya membuat mochi terasa unik. Teksturnya yang kenyal menjadi daya tarik utama.",
        imageRes = R.drawable.foto23
    ),
    WellnessTask(
        day = 24,
        title = "COOKIES",
        description = "Cookies adalah kue kecil renyah dengan banyak varian seperti coklat chip, kacang, atau vanilla. Aromanya yang harum sangat menggoda. Cocok dijadikan camilan kapan saja, terutama ditemani minuman hangat.",
        imageRes = R.drawable.foto24
    ),
    WellnessTask(
        day = 25,
        title = "DONAT",
        description = "Donat adalah kue goreng berbentuk cincin yang lembut di dalam dan sedikit renyah di luar. Toppingnya bervariasi mulai dari gula halus hingga coklat. Sebagai camilan klasik, donat selalu digemari berbagai kalangan.",
        imageRes = R.drawable.foto25
    ),
    WellnessTask(
        day = 26,
        title = "PISANG AROMA",
        description = "Pisang aroma adalah camilan pisang yang dibungkus kulit lumpia dan digoreng hingga renyah. Rasanya manis dan harum. Camilan sederhana ini selalu berhasil memanjakan lidah.",
        imageRes = R.drawable.foto26
    ),
    WellnessTask(
        day = 27,
        title = "TELUR GULUNG",
        description = "Telur gulung adalah jajanan sederhana berbahan telur yang digulung menggunakan tusuk. Teksturnya lembut dan gurih. Sebagai jajanan nostalgia, telur gulung selalu jadi favorit anak sekolah.",
        imageRes = R.drawable.foto27
    ),
    WellnessTask(
        day = 28,
        title = "CIRENG",
        description = "Cireng adalah makanan khas Sunda yang terbuat dari adonan tepung tapioka lalu digoreng hingga renyah di luar dan kenyal di dalam. Biasanya disajikan dengan sambal rujak pedas manis. Sederhana namun sangat nagih.",
        imageRes = R.drawable.foto28
    ),
    WellnessTask(
        day = 29,
        title = "LUPIS",
        description = "Lupis adalah kue tradisional dari ketan yang disajikan dengan parutan kelapa dan gula merah cair. Rasanya manis dengan tekstur lembut. Kue ini sering dinikmati sebagai jajanan sore yang menenangkan.",
        imageRes = R.drawable.foto29
    ),
    WellnessTask(
        day = 30,
        title = "ROTI MARYAM",
        description = "Roti Maryam adalah roti pipih khas Timur Tengah dengan tekstur lembut dan sedikit chewy. Biasanya disajikan dengan kari atau topping manis. Roti ini cocok untuk sarapan maupun camilan sederhana.",
        imageRes = R.drawable.foto30
    )
)



// --------------------------------------------------------------
// ITEM CARD + ANIMASI HOVER-LIKE
// --------------------------------------------------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WellnessItem(task: WellnessTask) {
    var expanded by remember { mutableStateOf(false) }
    var isPressed by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 1.03f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)
    )

    val elevation by animateDpAsState(
        targetValue = if (isPressed) 10.dp else 2.dp
    )

    Card(
        modifier = Modifier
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
            .animateContentSize(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = elevation)
    ) {

        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = "Day ${task.day}",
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
fun WellnessList() {
    LazyColumn {
        items(wellnessTasks) { task ->
            WellnessItem(task)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WellnessPreview() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.padding(16.dp)) {

                Text(
                    text = "30 Days Of Wellness",
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.height(16.dp))

                WellnessList()
            }
        }
    }
}


// --------------------------------------------------------------
// MAIN ACTIVITY
// --------------------------------------------------------------
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Column(modifier = Modifier.padding(16.dp)) {

                        Text(
                            text = "30 Days Of Wellness",
                            style = MaterialTheme.typography.headlineSmall
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        WellnessList()
                    }
                }
            }
        }
    }
}