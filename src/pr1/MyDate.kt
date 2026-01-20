package pr1

class MyDate {
    var day: Int = 0
    var month:Int = 0
    var year: Int = 0

    constructor(day: Int, month: Int, year: Int) {
        this.year = year
        this.month = month
        this.day = day
    }

    override fun toString(): String {
        return "$day.$month.$year"
    }

}