package fi.oamk.todo2.model

import com.google.gson.annotations.SerializedName

data class Todo(
    // The JSON returns "userId", "id", "title", and "completed"
    var userId: Int,
    var id: Int,
    var title: String,
    var completed: Boolean

    /* Example of renaming a field if needed:
    @SerializedName("userId")
    var uId: Int
    */
)