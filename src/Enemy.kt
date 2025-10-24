class Enemy {
    var name: String = "Враг"
    var hp: Int = 50
    var element: String = "Земля"

    fun takeDamage(amount: Int) {
        println("Герою $name нанесен урон: $amount")
        hp-=amount
        if (hp <=0) {
            hp = 0
        }
        println("Здоровья осталось: $hp")
    }
}