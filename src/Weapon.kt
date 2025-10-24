class Weapon {
    var name: String = "Оружие"
    var damage: Int = 10
    var durability: Int = 100
    var type: String = "Обычное"

    fun showInfo() {
        println("Название: $name, урон: $damage, прочность: $durability, тип: $type")
    }
    fun use() {
        if (durability <=0) {
            println("Оружие сломано!")
            return
        } else {
            durability-=10
            println("Прочность оружия уменьшена, значение прочности: $durability")
        }
    }
    fun upgrade(bonus: Int) {
        damage+=10
        println("Значение урона после увеличения: $damage")
    }
}