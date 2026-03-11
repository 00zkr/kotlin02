fun main() {

    // first taks
    val day = "Friday"

    println("On $day, the opening hours are:")

    when (day) {
        "Monday" -> println("8 AM to 12 PM")
        "Tuesday", "Wednesday", "Thursday" -> println("8 AM to 6 PM")
        "Friday" -> println("8 AM to 9 PM")
        "Saturday" -> println("9 AM to 4 PM")
        "Sunday" -> println("8 AM to 4 PM")
        else -> println("Unknown day")
    }

    // second task
    val hour = 20

    val checkOpen = when (day) {
        "Monday" -> hour in 8..12
        "Tuesday", "Wednesday", "Thursday" -> hour in 8..18
        "Friday" -> hour in 8..21
        "Saturday" -> hour in 9..16
        "Sunday" -> hour in 8..16
        else -> false
    }

    if (checkOpen) {
        println("Little Lemon is open now")
    } else {
        println("Little Lemon is closed now")
    }
}