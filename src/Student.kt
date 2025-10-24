class Student {
    var name: String = ""
    var age: Int = 0

    init {
        println("Создан студент")
    }
    fun init(name: String, age: Int) {
        this.name = name
        this.age = age
    }

    fun introduce() {
        println("Меня зовут $name, мне $age лет")
    }
    fun haveBirthday() {
        age+=1
        println("$name празднует день рождения! Теперь возраст - $age лет")
    }
}