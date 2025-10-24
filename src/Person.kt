fun main() {
    val naruto: Hero = Hero()
    naruto.name = "Наруто Узумаки"
//    naruto.gender = "Мужской"
    naruto.role = "Хокаге"
//    naruto.hp = 200
//    naruto.mp = 150
    naruto.element = "Ветер"
//    println("Имя: ${naruto.name} \nПол: ${naruto.gender} \nКласс: ${naruto.role} \nЗдоровье: ${naruto.hp} \nМана: ${naruto.mp}")

    val kakashi = Hero()
    kakashi.name = "Какаши"
    kakashi.role = "Шиноби"
    kakashi.element = "Молния"
    kakashi.mp = 100

    val orochimaru = Enemy()
    orochimaru.name = "Орочимару"
    orochimaru.element = "Ветер"

//    kakashi.castSpellOn(orochimaru, "Расенган", 30)
//    naruto.duel(kakashi)
    //naruto.showStates()
    //println("Наруто увидел врага ${orochimaru.name}! Его здоровье - ${orochimaru.hp}")
    //naruto.attack(orochimaru, 25)

    val sasuke: Hero = Hero()
    sasuke.name = "Наруто Узумаки"
    sasuke.gender = "Мужской"
    sasuke.role = "Хокаге"
    sasuke.hp = 200
    sasuke.mp = 150

    //println("Имя: ${sasuke.name} \nПол: ${sasuke.gender} \nКласс: ${sasuke.role} \nЗдоровье: ${sasuke.hp} \nМана: ${sasuke.mp}")

    val godgo: Hero = Hero()
    godgo.name = "Годжо Сатору"
    godgo.gender = "Мужской"
    godgo.role = "Шиноби-отступник"
    godgo.hp = 120
    godgo.mp = 180

    //println("Имя: ${godgo.name} \nПол: ${godgo.gender} \nКласс: ${godgo.role} \nЗдоровье: ${godgo.hp} \nМана: ${godgo.mp}")

    //val hero = Hero()
    //print("Введите имя героя: ")
    //hero.name = readln()
    //print("Введите пол героя: ")
    //hero.gender = readln()
    //print("Введите класс героя: ")
    //hero.role = readln()
    //print("Введите здоровье героя: ")
    //hero.hp = readln().toInt()
    //print("Введите ману героя: ")
    //hero.mp = readln().toInt()

    //println("Имя: ${hero.name} \nПол: ${hero.gender} \nКласс: ${hero.role} \nЗдоровье: ${hero.hp} \nМана: ${hero.mp}")

    val uter: Hero = Hero()
    uter.name = "Утер"
    uter.gender = "Мужской"
    uter.role = "Паладин"
    uter.hp = 450
    uter.mp = 600
    uter.level = 50
    uter.element = "воздух"
    //println("Имя: ${uter.name} \nПол: ${uter.gender} \nКласс: ${uter.role} \nЗдоровье: ${uter.hp} \nМана: ${uter.mp}")

//    uter.sayHello()
//    uter.showStates()
//    uter.meditate()
//    uter.takeDamage()

//    uter.greet(uter.name)
//    uter.greet("Наруто")
//    uter.takeDamage(30)
//    uter.takeDamage(20)

}
