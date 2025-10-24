class GeometryCalculator {
    private var width:Int = 0
    private var height:Int = 0
    private var a: Int = 0
    private var b: Int = 0
    private var c: Int = 0
    private var radius: Int = 0

    fun initRectangle(width: Int, height: Int) {
        this.width = width
        this.height = height
    }

    fun initTriangle(a: Int, b:Int, c: Int) {
        this.a = a
        this.b = b
        this.c = c
    }

    fun initCircle(radius: Int) {
        this.radius = radius
    }

    fun rectangleInfo() {
        val perimeter = 2 * (width + height)
        val area = width * height
        println("Прямоугольник $width х $height: ")
        println("Периметр: $perimeter")
        println("Площадь: $area")
        if (perimeter == area) {
            println("Удивительно! Периметр равен площади!")
        }
        println()
    }
    fun triangleInfo() {
        val perimeter = a + b + c
        val s = listOf(a, b, c).sorted()
        println("Прямоугольник со сторонами: $a, $b, $c")
        if ((s[0] * s[0]) + (s[1] * s[1]) == (s[2] * s[2])) {
            println("Это прямоугольный треугольник!")
        } else {
            println("Это не прямоугольный треугольник")
        }
        println("Периметр: $perimeter")
        println()
    }
    fun circleInfo() {
        val length = 2 * 3.14 * radius
        val area = 3.14 * (radius * radius)
        println("Окружность с радиусом $radius: ")
        println("Длина окружности: $length")
        println("Площадь круга: $area")
        println()
    }
}