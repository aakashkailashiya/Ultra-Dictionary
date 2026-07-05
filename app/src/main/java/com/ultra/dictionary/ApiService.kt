package com.ultra.dictionary

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface DictionaryApi {
    @GET("api/v2/entries/en/{word}")
    suspend fun getWordEntries(@Path("word") word: String): List<WordEntry>
}

// DuckDuckGo Instant Answer API
data class RelatedTopic(
    val Result: String? = null,  // e.g., "Apple - A fruit or company?"
    val FirstURL: String? = null,  // Link to expand
    val Icon: IconData? = null     // Optional thumbnail
)
data class IconData(val URL: String? = null)

data class DdgResponse(
    val Definition: String? = null,
    val DefinitionURL: String? = null,
    val DefinitionSource: String? = null,
    val AbstractText: String? = null,
    val AbstractURL: String? = null,
    val AbstractSource: String? = null,
    val RelatedTopics: List<RelatedTopic> = emptyList(),  // New field
    val Infobox: String? = null,  // For future use, see #2
    val Type: String? = null      // e.g., "D" for disambiguation
)

interface DdgApi {
    @GET(".")
    suspend fun getInstantAnswer(
        @Query("q") q: String,
        @Query("format") format: String = "json",
        @Query("no_html") no_html: Int = 1,
        @Query("skip_disambig") skip_disambig: Int = 1
    ): DdgResponse
}

object ApiClient {
    private const val BASE_URL = "https://api.dictionaryapi.dev/"
    val api: DictionaryApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(DictionaryApi::class.java)
    }
}

object DdgClient {
    private const val BASE_URL = "https://api.duckduckgo.com/"
    val api: DdgApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(DdgApi::class.java)
    }
}

// YouTube Data API
interface YoutubeApi {
    @GET("youtube/v3/search")
    suspend fun searchVideos(
        @Query("q") query: String,
        @Query("key") apiKey: String,
        @Query("part") part: String = "snippet",
        @Query("type") type: String = "video",
        @Query("maxResults") maxResults: Int = 5
    ): YoutubeSearchResponse
}

data class YoutubeSearchResponse(
    val items: List<YoutubeVideoItem>
)

data class YoutubeVideoItem(
    val id: YoutubeVideoId,
    val snippet: YoutubeVideoSnippet
)

data class YoutubeVideoId(
    val videoId: String
)

data class YoutubeVideoSnippet(
    val title: String,
    val channelTitle: String,
    val thumbnails: YoutubeThumbnails
)

data class YoutubeThumbnails(
    val default: YoutubeThumbnail,
    val medium: YoutubeThumbnail,
    val high: YoutubeThumbnail
)

data class YoutubeThumbnail(
    val url: String
)

object YoutubeApiClient {
    private const val BASE_URL = "https://www.googleapis.com/"
    val api: YoutubeApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(YoutubeApi::class.java)
    }
}
