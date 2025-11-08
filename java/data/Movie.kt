package data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Movie(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val usuarioCriador: String, //permite usuarios diferentes terem seus perfis
    // com filmes assistidos avaliados individualmente
    val titulo: String,
    val ano: Int?,
    val tags: String?,
    val data: String?,
    //retorna os usuários que marcaram como assistido
    val assistidosPorUsuario: List<String> = emptyList(),
    //retorna notas por UID
    val avaliacoesPorUsuario: Map<String, Float> = emptyMap()
)

