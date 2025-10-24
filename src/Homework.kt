fun main() {

//    Задание 1
//    val crossbow = Weapon()
//    crossbow.name = "Арбалет"
//    crossbow.damage = 30
//    crossbow.durability = 150
//    crossbow.type = "Охотничье"
//
//    crossbow.showInfo()
//    crossbow.use()
//    crossbow.upgrade(13)

    //Задание 2
//    val student = Student()
//    student.init("Natasha", 18)
//    student.introduce()
//    student.haveBirthday()

//    Задание 3
//    val stud1 = Student()
//    stud1.init("Антон", 19)
//    val stud2 = Student()
//    stud2.init("Юлия", 20)
//    val group = Group()
//    group.init("ИСП-231")
//    group.addStudent(stud1)
//    group.addStudent(stud2)
//    group.listStudents()
//    group.celebrateBirthdays()
//    group.listStudents()

    val calculate = GeometryCalculator()

    println("=== ПРЯМОУГОЛЬНИКИ ===")
    calculate.initRectangle(7, 5)
    calculate.rectangleInfo()
    calculate.initRectangle(3, 6)
    calculate.rectangleInfo()

    println("===ТРЕУГОЛЬНИКИ ===")
    calculate.initTriangle(3, 4, 5)
    calculate.triangleInfo()
    calculate.initTriangle(5, 7, 3)
    calculate.triangleInfo()

    println("===ОКРУЖНОСТИ ===")
    calculate.initCircle(5)
    calculate.circleInfo()
    calculate.initCircle(7)
    calculate.circleInfo()
}