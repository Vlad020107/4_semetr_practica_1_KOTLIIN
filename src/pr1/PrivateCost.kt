package pr1

import java.util.Scanner

class PrivateCost {
    private var sum: Double = 0.0
    private var category: String = ""
    private var myDay:Int = 0
    private var myMonth:Int = 0
    private var myYear:Int = 0

    private var costs = mutableListOf<Triple<MyDate, String, Double>>()

    var myDate: MyDate = MyDate(myDay, myMonth, myYear)

    constructor(sum: Double, category: String, myDate: MyDate) {
        this.sum = sum
        this.category = category
        this.myDate = myDate
        this.addCost(myDate, category, sum)
    }


//    fun costInfo(){
//        println("Cost - $sum\nCategory - $category\nDate - ${myDate.toString()}")
//    }


    fun defineCost(cost: Double): String{
        for (i in 0..costs.size){
            if (cost == costs.elementAt(i).third){
                return "${costs.elementAt(i).first} | ${costs.elementAt(i).second}"
            }
        }
        return ""
    }

    fun allCosts(): String{
        var result: String = ""
        for (i in 0..costs.size - 1){
            result += ("| $i | ")
            result += costs.elementAt(i).first.toString()
            result += (" | ${costs.elementAt(i).second} | ${costs.elementAt(i).third} |\n")
        }
        return result
    }
    fun addCost(addDate: MyDate, addCategory:String, addCategoryCost:Double){
        var addingElement = Triple(addDate, addCategory, addCategoryCost)
        costs.add(addingElement)
    }
    fun sumCategory(cat:String): Double{
        var result: Double = 0.0

        for (i in 0..costs.size - 1){
            if (costs.elementAt(i).second == cat){
                result += costs.elementAt(i).third
            }
        }
        return result
    }

    override fun toString(): String {
        return "PrivateCost(sum=$sum, category='$category', myDay=$myDay, myMonth=$myMonth, myYear=$myYear, costs=$costs, myDate=$myDate)"
    }

}