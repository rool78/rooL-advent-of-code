package org.example.aoe2026

import kotlin.test.Test
import kotlin.test.assertEquals

class Solver02 {

    operator fun invoke(input: String): Int {
        val waypoint = "roygbv" //6 r-r
        var s = 0
        var currentPos = 'r'
        input.toCharArray().forEach { next ->
            if (currentPos == next) {
                s += 6
            } else {
                val currentIndex = waypoint.indexOf(currentPos)
                if (currentIndex < waypoint.indexOf(next)) {
                    s += waypoint.indexOf(next) - currentIndex
                } else {
                    s += "roygbvroygbv".indexOf(next, 5) - currentIndex
                }
            }
            currentPos = next
        }

        return s
    }


}

//roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv

class Solver012Test {

    private val solver = Solver02()

    @Test
    fun samples() {
        val input1 = "obbvb"
        val result = solver(input1)
        assertEquals(16, result)

        val input2 = "vbgyor"
        val result2 = solver(input2)
        assertEquals(30, result2)

        val input3 = "vvvvvv"
        val result3 = solver(input3)
        assertEquals(35, result3)
    }

    @Test
    fun solveInput() {
        val input1 = "gorbbogrvgvbgbroobvrrbrvgobboborobbgrbbgrooobovbbgobrbrobrrbrboooorvrrborogvgrbobbovgboogorbbobbvobvrbgvroogvrogbgrvggrbvrovrbgbovorbgovbvobvbrbgogrovbobobgobgovgvovvvgvvvrrrbbggbgvooovvbgroggoboobvvbgbboorobvbvobgbbbbvrbobgbvrrbbrrvvboobvrbgvbobovobgovvgbvgvovbggvvovrggbrrborggrbrrorvogbrobrggoorogvgbrvbobogggoborrggrgbvobbogobgvovbvvvobvorvgobrbogorovbgvvbbobbgrrogrogbrrggoorovbbboobvvoorvggbbogovbbovgbrovgobvgrrrovgogggbobbooovvbbbrgogobggoovgrbbvgvbogrggogbrvogvbgbbrvvvvbboorboorrbbgorbgorrorrvgoobbbvbooooggvborgbgggbgorogbvbgogvvbobvbbbbogogvvovgvrbggbggrovooooobvbbgboobobvbvgrogovbbvbvrbgovoorbogorbrobggrggooovbbbrogbvgoboorgvbrogoogrgrgoovorororbvorvvrggbbvbrgvboovovrborggrbvbbgboooogvbborrrbvvrvrrrogvborobvrboorrrgbogooogorbrbbgrvgvbbvrvbbgovggrogbvbbbgvgroogoovbbbvvoorvvorroobobvoogbrorrobovgobbgbovbroovvggvroggovbbbvvbbovogogbgoogrgbvbrrogvvororvrbgoovbrrgobvoobvgoogrvborbgbbgrorbgvoorgoboobgvvvvgvbbbovobroorvgbbbbovgbvbvgrgbvbovbrbgbbrvvrgrgooooorbbobgorvgoogvgrrovvrbobrbbvrgbrvrvrvgboobvrrbgbvggggoovbbbbrovvbgbroboboborggbrgbgobrogboorrrbbvgvboorr"
        val result = solver(input1)
        assertEquals(16, result)
    }
}

