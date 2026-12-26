package Beginner

fun Collections() {
    val readOnlyShapes = listOf("triangle", "square", "circle")
    println(readOnlyShapes)

    val shapes: MutableList<String> = mutableListOf("triangle", "square", "circle")
    println(shapes)

    // 수정 x
    val shapesLocked: List<String> = shapes


    println("도형 : ${readOnlyShapes[0]}")
    println("첫번째 :  ${readOnlyShapes.first()}")
    println("갯수 : ${readOnlyShapes.count()}")
    println("circle" in readOnlyShapes)
    shapes.add("triangle")
    shapes.remove("triangle")

    // 딕셔너리
    val readOnlyJuiceMenu = mapOf("apple" to 100, "kivi" to 190, "orange" to 100)
    println(readOnlyJuiceMenu)

    val juiceMenu: MutableMap<String, Int> = mutableMapOf("apple" to 100, "kivi" to 190, "orange" to 100)
    println(juiceMenu)

    //변경x
    val juiceMenuLocked: Map<String, Int> = juiceMenu

    println("과일 : ${readOnlyJuiceMenu["apple"]}")
    println("과일 : ${readOnlyJuiceMenu["pineapple"]}") // null
    juiceMenu["cocount"] = 150 // 추가
    juiceMenu.remove("orange") // 삭제
    juiceMenu.count() // 개수

    juiceMenu.containsKey("kiwi") //포함되어 있는 t/f

    println(juiceMenu.keys)
    println(juiceMenu.values)

    println("orange" in juiceMenu.keys)
    println("orange" in juiceMenu)
    println(200 in juiceMenu.values)

    // 연습
    val greenNumbers = listOf(1, 4, 23)
    val redNumbers = listOf(17, 2)
    val totalCount = greenNumbers.count() + redNumbers.count()
    println(totalCount)



    val SUPPORTED = setOf("HTTP", "HTTPS", "FTP")
    val requested = "smtp"
    val isSupported = requested.uppercase() in SUPPORTED // Replace the TODO() function
    println("Support for $requested: $isSupported")

    val number2word: Map<Int, String> = mapOf(1 to "one", 2 to "two", 3 to "three")
    val n = 2
    println("$n is spelled as '${number2word[n]}'")

















}