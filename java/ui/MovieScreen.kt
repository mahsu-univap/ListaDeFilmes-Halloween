package ui

import android.app.DatePickerDialog
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.projetopdmhalloween.R
import com.google.firebase.auth.FirebaseAuth
import data.Movie
import java.text.SimpleDateFormat
import java.util.*
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Icon
import androidx.compose.foundation.clickable

@Composable
fun MovieScreen(viewModel: MovieViewModel, navController: NavController) {
    //pega o usuario logado para usar no banco de dados e pegar a personalização de cada um
    val user = FirebaseAuth.getInstance().currentUser
    val usuarioId = user?.uid ?: "desconhecido"
    val context = LocalContext.current

    //variaveis mutaveis a partir do que o usuario digita
    var titulo by remember { mutableStateOf("") }
    var ano by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var data by remember { mutableStateOf("") }
    var search by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    //lista dos generos de filme de terror
    val generos = listOf(
        "Slasher",
        "Terror Psicológico",
        "Sobrenatural",
        "Gore/Splatter",
        "Found Footage (Filmagem Encontrada)",
        "Body Horror (Horror Corporal)",
        "Terrir (Comédia de Terror)",
        "Terror Gótico",
        "Zumbi/Apocalipse Zumbi",
        "Ficção Científica de Terror",
        "Giallo",
        "Criatura/Monstro",
        "Home Invasion (Invasão Domiciliar)"
    )

    //retorna uma data selecionada pelo calendario em "dd/MM/yyyy"
    val calendar = Calendar.getInstance()
    val datePicker = DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            calendar.set(year, month, dayOfMonth)
            data = sdf.format(calendar.time)
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    LaunchedEffect(Unit) { viewModel.loadMovies() }

    //organiza os elementos na tela
    Box(
        modifier = Modifier
            .fillMaxSize()// preenche a tela toda
            .background(Brush.verticalGradient(listOf(Color(0xFF4B0082), Color(0xFF000000))))//fundo gradient roxo e preto
            .padding(16.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().align(Alignment.TopCenter)) { //colunas abaixo organizadas no topo da tela, no caso titulo e botao logout

            // Logout + título
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = {
                        FirebaseAuth.getInstance().signOut()// faz o logout la no firebase
                        Toast.makeText(context, "Sessão encerrada", Toast.LENGTH_SHORT).show()
                        navController.navigate("login") { popUpTo("movie") { inclusive = true } }
                    }
                ) {
                    Icon(Icons.Default.Logout, contentDescription = "Logout", tint = Color(0xFFFFA500), modifier = Modifier.size(28.dp)) //icone do botao ja pronto
                    //nos assets da propria ide
                }
                Spacer(Modifier.width(8.dp))
                Text(
                    "Lista de Filmes",
                    color = Color(0xFFFFA500),
                    style = MaterialTheme.typography.headlineMedium,
                    fontFamily = FontFamily(Font(R.font.fonte_halloween))// fonte personalizada
                )
            }

            Spacer(Modifier.height(16.dp))

            // Cadastro de filmes
            Column(
                //aqui nessa coluna estarao todas as text box, abaixo temos a estilização
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF000000).copy(alpha = 0.85f), RoundedCornerShape(16.dp))
                    .padding(16.dp)
            ) {
                OutlinedTextField(
                    //aq é a criação de cada um, nesse é o título
                    value = titulo,
                    onValueChange = { titulo = it },
                    label = { Text("Título", color = Color.White) },
                    colors = halloweenTextFieldColors(),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(8.dp))

                OutlinedTextField(
                    //aq para o ano
                    value = ano,
                    onValueChange = { if (it.length <= 4) ano = it },
                    label = { Text("Ano", color = Color.White) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), //apenas numeros
                    colors = halloweenTextFieldColors(),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(8.dp))

                var expanded by remember { mutableStateOf(false) }

                Box(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        //box em readonly para o genero ser selecionado na combo box
                        value = genero,
                        onValueChange = { /* readOnly */ },
                        readOnly = true,
                        label = { Text("Gênero", color = Color.White) },
                        trailingIcon = {
                            Icon(// flecha de abrir e fechar as opções
                                imageVector = Icons.Default.ArrowDropDown,
                                contentDescription = "Abrir/fechar",
                                tint = Color.White,
                                modifier = Modifier.clickable { expanded = !expanded }// flecha clicavel
                            )
                        },
                        colors = halloweenTextFieldColors(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { expanded = true } // abre ao clicar no campo também
                    )

                    DropdownMenu(// menu com as infomações a serem selecionadas
                        expanded = expanded,
                        onDismissRequest = { expanded = false },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        generos.forEach { g ->
                            DropdownMenuItem(
                                text = { Text(g) },
                                onClick = {
                                    genero = g
                                    expanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))

                OutlinedTextField(
                    value = data,
                    onValueChange = {},
                    label = { Text("Data planejada", color = Color.White) },
                    readOnly = true,
                    colors = halloweenTextFieldColors(),
                    modifier = Modifier.fillMaxWidth()
                )// caixa que irá apenas mostrar a data selecionada

                Button(//botao para selecionar a data de exibição
                    onClick = { datePicker.show() },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8C0000)),
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Selecionar Data", color = Color.White) }

                Spacer(Modifier.height(8.dp))

                Button(
                    onClick = {// verifica se todos os campos estao preenchidos
                        if (titulo.isBlank() || ano.isBlank() || genero.isBlank() || data.isBlank()) {
                            Toast.makeText(context, "Preencha todos os campos obrigatórios!", Toast.LENGTH_SHORT).show()
                            return@Button
                        }

                        viewModel.addMovie(// funcao de cadastrar filme no banco de dados
                            usuario = usuarioId,
                            titulo = titulo,
                            ano = ano.toIntOrNull(),
                            tags = genero,
                            dataPlanejada = data
                        )

                        titulo = ""; ano = ""; genero = ""; data = ""
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFA500))
                ) { Text("Adicionar", color = Color.Black) }
            }

            Spacer(Modifier.height(16.dp))

            // Pesquisa
            OutlinedTextField(// barra de pesquisa
                value = search,
                onValueChange = {
                    search = it
                    viewModel.search(it)
                },
                label = { Text("Pesquisar título ou gênero", color = Color.White) },
                colors = halloweenTextFieldColors(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            LazyColumn {
                items(viewModel.movies) { movie ->
                    MovieItem(
                        movie = movie,
                        usuarioId = usuarioId,
                        onAssistidoChange = { checked -> viewModel.updateAssistido(movie, usuarioId, checked) },// checkbox de assistido
                        onNotaChange = { nota -> viewModel.updateNota(movie, usuarioId, nota) }// campo de colocar nota, ativo apenas se o assistido for selecionado
                    )
                }
            }
        }
    }
}

@Composable
fun MovieItem(
    movie: Movie,
    usuarioId: String,
    onAssistidoChange: (Boolean) -> Unit,
    onNotaChange: (Float) -> Unit
) {
    val assistido = movie.assistidosPorUsuario.contains(usuarioId)
    var nota by remember { mutableStateOf(movie.avaliacoesPorUsuario[usuarioId]?.toString() ?: "") }
    var notaTemp by remember { mutableStateOf(nota) }
    val context = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1B1B1B))
    ) {
        Column(Modifier.padding(12.dp)) {// coluna que mostra os filmes e suas infos.
            Text(movie.titulo, style = MaterialTheme.typography.titleMedium, color = Color(0xFFFFA500))
            Text("${movie.ano ?: "-"} • ${movie.tags ?: "Sem categoria"}", color = Color.White)
            Text("Data de exibição: ${movie.data ?: "-"}", color = Color.White)

            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = assistido,
                    onCheckedChange = {
                        onAssistidoChange(it)
                        if (!it) {
                            nota = ""
                            notaTemp = ""
                        }
                    },
                    colors = CheckboxDefaults.colors(
                        checkmarkColor = Color.Black,
                        checkedColor = Color(0xFFFFA500)
                    )
                )
                Text("Assistido", color = Color.White)
            }

            if (assistido) {// se assistido for selecionado, mostra a o campo de nota
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    OutlinedTextField(
                        value = notaTemp,
                        onValueChange = { notaTemp = it },
                        label = { Text("Nota (0 a 10)", color = Color.White) },
                        modifier = Modifier.weight(1f),
                        colors = halloweenTextFieldColors(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )

                    Spacer(Modifier.width(8.dp))

                    Button(
                        onClick = {// verifica se a nota é valida e cadastra ela no banco
                            val valor = notaTemp.toFloatOrNull()
                            if (valor != null && valor in 0f..10f) {
                                nota = notaTemp
                                onNotaChange(valor)
                                Toast.makeText(context, "Nota registrada: $valor", Toast.LENGTH_SHORT).show()
                            } else {
                                Toast.makeText(context, "Digite uma nota válida (0 a 10)", Toast.LENGTH_SHORT).show()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFA500)),
                        modifier = Modifier.height(56.dp)
                    ) {
                        Text("OK", color = Color.Black)
                    }
                }
            }
        }
    }
}

@Composable
//cores do text field
fun halloweenTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = Color.White,
    unfocusedTextColor = Color.White,
    focusedBorderColor = Color(0xFFFFA500),
    unfocusedBorderColor = Color(0xFF7A1FA2),
    focusedLabelColor = Color.White,
    cursorColor = Color(0xFFFFA500)
)
