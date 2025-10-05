//
//fun main() {
//    greetPlayer()
        //    greetPlayer()
        //}
//
//
//fun greetPlayer() {
//    println("Добро пожаловать в игру!")
        //}
//
//fun main() {
//    showChatMessage(text = "Привет, рыцарь!")
        //    showChatMessage(text = "Враг приближается!")
        //
        //    showPlayerStats(name = "Aragon", health = 100)
        //    showPlayerStats(name = "Legolas", health = 85)
        //}
//
//fun showChatMessage(text: String) {
//    println(text)
        //}
//
//fun showPlayerStats(name: String, health: Int) {
//    println("Игрок: $name | Здоровье: $health HP")
        //}
//
//fun createCharacter(name: String, level: Int = 1, classType: String = "Новичок") {
//    println("Имя: $name | Уровень: $level | Класс: $classType")
        //}
//
//fun main() {
//    createCharacter(name = "Арагорн", level = 10, classType = "Рыцарь")
        //    createCharacter(name = "Легопас", level = 5)
        //    createCharacter(name = "Гэндальф")
        //}
//
//fun createCharacter(name: String, level: Int = 1, classType: String = "Новичок") {
//    println("Имя: $name | Уровень: $level | Класс: $classType")
        //}
//
//fun main() {
//    createCharacter(name = "Арагорн", level = 10, classType = "Рыцарь")
        //    createCharacter(name = "Легопас", level = 5)
        //    createCharacter(name = "Гэндальф")
        //}
//
//fun createItem(name: String, price: Int, isMagic: Boolean = false) {
//    println("Предмет: $name | Цена: $price${if (isMagic) " (магический)" else ""}")
        //}
//
//fun main() {
//    createItem(name = "Меч", price = 50)
        //    createItem(price = 200, name = "Зелье")
        //    createItem(name = "Посох", isMagic = true, price = 150)
        //}
//
//fun upgradeWeapon(weapon: MutableList<String>) {
//    weapon.add("Улучшение +1")
        //}
//
//fun main() {
//    val sword = mutableListOf("Меч")
        //    upgradeWeapon(weapon = sword)
        //    println(sword)
        //}
//
//fun calculateDamage(baseDamage: Int, multiplier: Double): Int {
//    return (baseDamage * multiplier).toInt()
        //}
//
//fun main() {
//    val damage = calculateDamage(baseDamage = 50, multiplier = 1.5)
        //    println("Нанесён урон: $damage HP")
        //}
//
//fun showWarning(message: String): Unit {
//    println("ВНИМАНИЕ: $message")
        //}
//
//fun main() {
//    showWarning("Низкий уровень здоровья!")
        //}
//
//fun isPlayerAlive(health: Int): Boolean = health > 0
    //
    //fun main() {
//    println(isPlayerAlive(health = 10)) // true
            //    println(isPlayerAlive(health = 0))  // false
            //}
    //
    //fun attack() {
//    println("Атака по воздуху!")
            //}
    //
    //fun attack(enemy: String) {
//    println("Атакован $enemy!")
            //}
    //
    //fun attack(enemy: String, damage: Int) {
//    println("Атакован $enemy с уроном $damage HP!")
            //}
    //
    //
    //fun attack(targetId: Int) {
//    println("Атакован враг с ID $targetId!")
            //}
    //
    //
    //fun usePotion(name: String, power: Int) {
//    println("Использовано $name (+$power HP)")
            //}
    //
    //fun usePotion(power: Int, name: String) {
//    println("Использовано $name (+$power MP)")
            //}
    //
    //fun main() {
//    attack()
            //    attack(enemy = "Гоблин")
            //    attack(enemy = "Дракон", damage = 50)
            //    attack(targetId = 1001)
            //    usePotion(name = "Лечебное", power = 50)
            //    usePotion(power = 30, name = "Магическое")
            //}
    //
    //fun main() {
//    val greet = fun(name: String) {
//        println("Привет, $name!")
                //    }
            //
            //    greet("Игрок")
            //
            //    val calculate = fun(a: Int, b: Int): Int {
//        return a + b
                    //    }
                //
                //    println("Сумма: ${calculate(5, 3)}")
                //}
    //
    //fun main() {
//    val hello = { println("Hello Kotlin") }
            //    hello()
            //    hello()
            //
            //    val attack = { enemy: String -> println("Атакован $enemy!") }
                //    attack("Гоблин")
                //
                //    val calculateDamage = { base: Int, multiplier: Double ->
//        (base * multiplier).toInt()
                    //    }
                    //
                    //    println("Урон: ${calculateDamage(10, 1.5)}")
                    //}
    //
    //fun applyEffect(effect: (Int) -> Int) {
//    val health = 100
            //    println("Новое здоровье: ${effect(health)}")
            //}
    //
    //fun onEvent(eventType: String, action: (String) -> Unit) {
//    println("Событие: $eventType")
            //    action(eventType)
            //}
    //
    //fun main() {
//    applyEffect { it + 20 }
            //    applyEffect { it - 50 }
            //
            //    onEvent(eventType = "Дождь") {
//        println("Игрок получает эффект 'Мокрый'")
                //    }
            //}
    //
    //fun createCounter(): () -> Int {
//    var count = 0
            //    return { ++count }
                //}
    //
    //fun main() {
//    val kills = createCounter()
            //    println(kills()) // 1
            //    println(kills()) // 2
            //    println(kills()) // 3
            //}
    //
    //import kotlin.random.Random
//
//
//fun printBoard(board: Array<Array<Char>>) {
//    println("  0 1 2")
        //    for (i in board.indices) {
//        print("$i ")
                //        println(board[i].joinToString(" | ") { if (it == ' ') "_" else it.toString() })
                //    }
        //    println()
        //}
    //
    //
    //fun checkWin(board: Array<Array<Char>>, player: Char): Boolean {
//
//    for (i in 0..2) {
//
//        if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
//            return true
                    //        }
                //
                //        if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
//            return true
                        //        }
                //    }
            //
            //    if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
//        return true
                    //    }
            //    if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
//        return true
                    //    }
            //
            //    return false
                //}
    //
    //fun getComputerMove(board: Array<Array<Char>>): Pair<Int, Int> {
//    val emptyCells = mutableListOf<Pair<Int, Int>>()
            //    for (i in 0..2) {
//        for (j in 0..2) {
//            if (board[i][j] == ' ') {
//                emptyCells.add(Pair(i, j))
                            //            }
                        //        }
                    //    }
            //
            //    return emptyCells[Random.nextInt(emptyCells.size)]
                //}
    //
    //fun main() {
//    val board = Array(3) { Array(3) { ' ' } }
            //    var currentPlayer = 'X'
                //    var moves = 0
                    //    println("Крестики-нолики: Ты (X) против Компьютера (O)")
                    //    printBoard(board)
                    //    while (true) {
//        if (currentPlayer == 'X') {
//            // Ход игрока
//            println("Твой ход! Введите строку и столбец (0, 1 или 2):")
                                //            val row = readln().toInt()
                                    //            val col = readln().toInt()
                                        //
                                        //            if (row !in 0..2 || col !in 0..2) {
//                println("Неверные координаты. Повторите попытку.")
                                                //                continue
                                                //            }
                                        //            if (board[row][col] != ' ') {
//                println("Ячейка уже занята. Попробуй снова.")
                                                //                continue
                                                //            }
                                        //            board[row][col] = currentPlayer
                                        //        } else {
//            println("Ход компьютера:")
                                //            val (row, col) = getComputerMove(board)
                                    //            println("Компьютер выбрал: $row $col")
                                    //            board[row][col] = currentPlayer
                                    //        }
                            //
                            //        moves++
                            //        printBoard(board)
                            //
                            //        if (checkWin(board, currentPlayer)) {
//            println(if (currentPlayer == 'X') "Ты победил!" else "Компьютер победил!")
                                    //            break
                                    //        } else if (moves == 9) {
//            println("Ничья!")
                                    //            break
                                    //        }
                                //
                                //        currentPlayer = if (currentPlayer == 'X') 'O' else 'X'
                                //    }
                    //
                    //    println("Игра окончена.")
                    //}
    //
    //
    //fun getGameChoice(optionsParam: Array<String>): String {
//    return optionsParam[Random.nextInt(optionsParam.size)]
            //}
    //
    //fun getUserChoice(optionsParam: Array<String>): String {
//    var isValidChoice = false
            //    var userChoice = ""
                //
                //    while (!isValidChoice) {
//        print("Пожалуйста введите одно из следующих значений: ")
                        //        for (item in optionsParam) print(" $item")
                            //        println()
                            //        val userInput = readln()
                                //
                                //        if (userInput != null && userInput in optionsParam) {
//            isValidChoice = true
                                        //            userChoice = userInput
                                        //        }
                                //        if (!isValidChoice) println("Неверный ввод.")
                                    //    }
                //    return userChoice
                    //}
    //
    //fun printResult(userChoice: String, gameChoice: String) {
//    val result: String
//    if (userChoice == gameChoice) {
//        result = "Ничья!"
                //    } else if ((userChoice == "Камень" && gameChoice == "Ножницы") ||
//        (userChoice == "Бумага" && gameChoice == "Камень") ||
//        (userChoice == "Ножницы" && gameChoice == "Бумага")) {
//        result = "Вы победили!"
                //    } else {
//        result = "Вы проиграли!"
                //    }
            //    println("Ваш выбор $userChoice. Я выбираю $gameChoice. $result")
            //}
    //
    //fun main() {
//    val options = arrayOf("Камень", "Бумага", "Ножницы")
            //    val gameChoice = getGameChoice(optionsParam = options)
                //    val userChoice = getUserChoice(optionsParam = options)
                    //    printResult(userChoice, gameChoice)
                    //}
    ////задание
    //
    //fun showGameLogo() {
//    println("=== EPIC QUEST ===")
            //}
    //
    //fun main() {
//    showGameLogo()
            //    showGameLogo()
            //}
    //
    //fun showEnemy(name: String, level: Int) {
//    println("Враг: $name (Уровень: $level)")
            //}
    //
    //fun main() {
//    showEnemy(name = "Гоблин", level = 5)
            //    showEnemy(name = "Дракон", level = 20)
            //}
    //
    //fun spawnEnemy(name: String, health: Int = 100, isBoss: Boolean = false) {
//    println("Враг: $name (Здоровье: $health HP${if (isBoss) " | БОСС!" else ""})")
            //}
    //
    //fun main() {
//    spawnEnemy(name = "Орк")
            //    spawnEnemy(name = "Король Тьмы", isBoss = true)
            //}
    //
    //fun spawnEnemy(name: String, health: Int = 100, isBoss: Boolean = false) {
//    println("Враг: $name (Здоровье: $health HP${if (isBoss) " | БОСС!" else ""})")
            //}
    //
    //fun main() {
//    spawnEnemy(name = "Элитный воин", health = 300)
            //    spawnEnemy(name = "Король Тьмы", health = 500, isBoss = true)
            //}
    //
    //fun createQuest(title: String, reward: Int = 50, isMain: Boolean = false) {
//    println("Квест: $title (Награда: $reward золота${if (isMain) " | ОСНОВНОЙ" else ""})")
            //}
    //
    //fun main() {
//    createQuest(title = "Найти кота")
            //    createQuest(title = "Спасти принцессу", reward = 100, isMain = true)
            //}
    //
    //fun calculateXP(level: Int): Int {
//    return level * 1000
            //}
    //
    //fun main() {
//    val xpForLevel5 = calculateXP(5)
            //    println("Для достижения 5 уровня нужно: $xpForLevel5 опыта")
            //}
    //
    //fun checkInventory(item: String): Boolean {
//    val inventory = listOf("Меч", "Щит", "Золото", "Ключ")
            //    return item in inventory
                //}
    //
    //fun main() {
//    println("Меч в инвентаре: ${checkInventory("Меч")}")
            //    println("Зелье в инвентаре: ${checkInventory("Зелье")}")
            //}
    //
    //fun castSpell() {
//    println("Каст случайного заклинания!")
            //}
    //
    //fun castSpell(spell: String) {
//    println("Каст заклинания $spell!")
            //}
    //
    //fun castSpell(spell: String, power: Int) {
//    println("Каст $spell с силой $power!")
            //}
    //
    //fun main() {
//    castSpell()
            //    castSpell("Огненный шар")
            //    castSpell("Ледяная стрела", 50)
            //}
    //
    //fun createWeapon(name: String): String {
//    return "Оружие: $name"
            //}
    //
    //fun createWeapon(name: String, damage: Int): String {
//    return "Оружие: $name (Урон: $damage)"
            //}
    //
    //fun createWeapon(damage: Int, isMagic: Boolean): String {
//    return "${if (isMagic) "Магическое" else "Обычное"} оружие (Урон: $damage)"
            //}
    //
    //fun main() {
//    println(createWeapon("Меч"))
            //    println(createWeapon("Лук", 25))
            //    println(createWeapon(30, true))
            //}
    //
    //fun heal() {
//    println("Лечение: +10 HP")
            //}
    //
    //fun heal(amount: Int) {
//    println("Лечение: +$amount HP")
            //}
    //
    //fun heal(amount: Int, isPotion: Boolean) {
//    if (isPotion) {
//        println("Выпито зелье (+$amount HP)")
                //    } else {
//        println("Заклинание лечения (+$amount HP)")
                //    }
            //}
    //
    //fun main() {
//    heal()
            //    heal(25)
            //    heal(50, true)
            //    heal(30, false)
            //}