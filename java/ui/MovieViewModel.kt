package ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import data.AppDatabase
import data.Movie
import kotlinx.coroutines.launch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

//conecta o visual com a database
class MovieViewModel(application: Application) : AndroidViewModel(application) {// pega o contexto do app para alteração na database
    private val dao = AppDatabase.getDatabase(application).movieDao()// pega as funcoes da classe dao (select update etc...)

    var movies by androidx.compose.runtime.mutableStateOf(listOf<Movie>())// variavel observavel para atualizar valores
        private set

    fun loadMovies() {// carrega todos os filmes cadastrados (readAll)
        viewModelScope.launch {
            movies = dao.getAllMovies()
        }
    }

    fun addMovie(// variavel, estilo JSON, adiciona um novo filme
        usuario: String,
        titulo: String,
        ano: Int?,
        tags: String?,
        dataPlanejada: String?
    ) {
        viewModelScope.launch {
            val novo = Movie(
                usuarioCriador = usuario,
                titulo = titulo,
                ano = ano,
                tags = tags,
                data = dataPlanejada
            )
            dao.insert(novo)// insere no banco
            loadMovies()// chama para atualizar a lista de filmes com as novas infos.
        }
    }

    fun updateAssistido(movie: Movie, usuarioId: String, assistido: Boolean) {// marca como assistido ou nao assistido, atualizando no banco por meio do DAO
        viewModelScope.launch {
            val novaLista = movie.assistidosPorUsuario.toMutableList()
            if (assistido && !novaLista.contains(usuarioId)) novaLista.add(usuarioId)
            else if (!assistido) novaLista.remove(usuarioId)

            dao.update(movie.copy(assistidosPorUsuario = novaLista))
            loadMovies()// chama para atualizar a lista de filmes com as novas infos.
        }
    }

    fun updateNota(movie: Movie, usuarioId: String, nota: Float) {// atualiza a nota deixada
        viewModelScope.launch {
            val novasNotas = movie.avaliacoesPorUsuario.toMutableMap()
            novasNotas[usuarioId] = nota

            dao.update(movie.copy(avaliacoesPorUsuario = novasNotas))
            loadMovies()// chama para atualizar a lista de filmes com as novas infos.
        }
    }

    fun search(query: String) {// barra de pesquisa, sempre vai atualizando e fazendo read a partir do query
        viewModelScope.launch {
            movies = if (query.isBlank()) dao.getAllMovies()
            else dao.searchMovies("%$query%") // adiciona % para LIKE no SQL
        }
    }
}