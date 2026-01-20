import pr1.MyDate
import pr1.PrivateCost

fun main() {
    var d:Int = 1
    var m:Int = 1
    var y:Int = 2000
    var sum: Double = 1234.0
    var category:String = "porridge"

    var myDate = MyDate(d, m, y)

    var privateCost = PrivateCost(sum, category, myDate)

    // privateCost.costInfo()
    var date2 = MyDate(2,2,2001)
    var date3 = MyDate(3,3,2002)
    var date4 = MyDate(4,4,2003)
    privateCost.addCost(date2, "eggs", 5678.0)
    privateCost.addCost(date3, "milk", 9123.0)
    println(privateCost.allCosts())
    println(privateCost.defineCost(5678.0))
    privateCost.addCost(date4, "milk", 1234.0)
    println(privateCost.sumCategory("milk"))
    println(privateCost.allCosts())

}