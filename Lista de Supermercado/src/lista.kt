fun main() {

    val mercadorias = mutableListOf<String>()
    val preco = mutableListOf<Double>()

    do{
        println("Lista de supermercado - Menu")
        println("1-Adicionar Mercadoria")
        println("2-Remover Mercadoria")
        println("3-Alterar Preço")
        println("4-Lista")
        println("5-Sair")
        println("Digite a opção desejada:")
        val opcao : Int = readln().toInt()

        if (opcao == 1){
            println("Digite o nome da mercadoria: ")
            mercadorias.add(readln())

            println("Digite o preço: ")
            preco.add(readln().toDouble())

        }
        else if (opcao == 2){
            println("Digite o nome da mercadoria que deseja remover: ")
            val remover = readln()

            for (i in mercadorias.size - 1 downTo 0){

                if (mercadorias[i] == remover){
                    mercadorias.removeAt(i)
                    preco.removeAt(i)
                    println("Mercadoria removida da lista!")
                }

            }

        }
        else if (opcao == 3){

            println("Digite o nome da mercadoria que deseja alterar o preço: ")
            val alterar = readln()

            for (i in 0 until mercadorias.size){
                if (mercadorias[i] == alterar) {
                    println("mercadoria: ${mercadorias[i]} preco: ${preco[i]}")
                    println("Para qual preço deseja alterar? ")
                    preco[i] = readln().toDouble()

                    println("Preço alterado!")
                }
            }

        }
        else if (opcao == 4){

            for (i in 0 until mercadorias.size){

                println("mercadoria: ${mercadorias[i]} preço: ${preco[i]}")

            }

            println()
        }

    } while(opcao != 5)
}