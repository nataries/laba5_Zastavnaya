class Hero {
    var name: String = "Неизвестный"
    var gender: String = "Не указан"
    var role: String = "Бродяга"
    var hp: Int = 100
    var mp: Int = 50
    var level: Int = 0
    var element: String = "Огонь"

    fun sayHello() {
        println("Я - $name, мой путь только начинается!")
    }
    fun showStates() {
        println("Имя: $name | Класс: $role | НР: $hp | МР: $mp | Уровень: $level | Стихия: $element")
    }
    fun meditate() {
        println("$name медитирует...")
        mp+=20
        println("Мана восстановлена! Текущая мана: $mp")
    }
    fun takeDamage(amount: Int) {
        println("$name получает $amount урона!")
        hp-=amount
        if (hp < 0) die()
        println("Осталось здоровья: $hp")
    }
    fun castSpell() {
        if (mp <=0) {
            println("Недостаточно маны для магии")
            return
        } else {
            println("Герой применяет магию...")
            mp-=10
            print("Осталось маны: $mp")
        }
    }
    fun heal() {
        if (mp <10) {
            println("Недостаточно маны! У вас только $mp")
            return
        } else {
            mp-=10
            hp+=10
            println("Лечусь! Состояние здоровья $hp, потрачено 10 маны ")
            println("Здоровье: $hp | Мана: $mp")
        }
    }
    fun greet(name: String) {
        println("Hello, $name")
    }
    fun die() {
        if (hp < 0) {
            println("Герой $ name умер!")
            return
        }
    }
    fun attack(enemy: Enemy, damage:Int) {
        println("$name атакует врага ${enemy.name}")
        enemy.takeDamage(damage)
    }
    fun castSpellOn(enemy: Enemy, spellName: String, damage: Int) {
        println("$name использует заклинание $spellName против ${enemy.name}")
        if (element == enemy.element) {
            println("Стихии совпадают, урон снижен")
            val reducedDamage = damage / 2
            enemy.takeDamage(reducedDamage)
        } else {
            enemy.takeDamage(damage)
        }
        mp-=10
        if (mp < 0) mp= 0
        println("Осталось маны: $mp")
    }
    fun showStatus() {
        println("Name: ${name}\nGender: ${gender}\nClass: ${role}\nЗдоровье: ${hp}\nМана: ${mp}\nElement: ${element}\nLevel: ${level}")
        println()
    }
    fun duel(opponent: Hero) {
        println("Дуэль между $name и ${opponent.name} начинается!")
        println("$name атакует первым!")
        opponent.takeDamage(15)

        println("${opponent.name} отвечает")
        this.takeDamage(15)
        println("Дуэль завершена")
        println("Состояние героев: ")
        this.showStatus()
        opponent.showStatus()
    }
}