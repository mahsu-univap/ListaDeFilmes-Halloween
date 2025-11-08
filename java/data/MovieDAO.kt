package data

import androidx.room.*

@Dao
interface MovieDao {
//aq sao feitas as querys para o banco de dados
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(movie: Movie)

    @Update
    suspend fun update(movie: Movie)

    @Delete
    suspend fun delete(movie: Movie)
//querys especificas para o app pegar infomações personalizadas ditadas pelo dev
    @Query("SELECT * FROM Movie ORDER BY titulo ASC")
    suspend fun getAllMovies(): List<Movie>

    @Query("SELECT * FROM Movie WHERE tags LIKE '%' || :genero || '%'")
    suspend fun getMoviesByGenero(genero: String): List<Movie>

    @Query("SELECT * FROM Movie WHERE titulo LIKE :query OR tags LIKE :query")
    suspend fun searchMovies(query: String): List<Movie>

}
