/*Crie um array de String com nomes de alunos. Peça ao usuário  um nome para buscar. Percorra o array com for e use break para parar assim que encontrar o  nome, informando em qual posição (índice) ele está. Se não encontrar, informe que o nome não  existe no array. 
*/
public class ArraydeObjeto {

    public static void main(String[] args) {
        String[] nomes = {"Alice", "Bruno", "Carla", "Daniel", "Eduardo"};
        String nomeParaBuscar = "Carla"; // Nome a ser buscado
        boolean encontrado = false;

        for (int i = 0; i < nomes.length; i++) {
            if (nomes[i].equalsIgnoreCase(nomeParaBuscar)) {
                System.out.println("Nome encontrado na posição: " + i);
                encontrado = true;
                break; // Sai do loop assim que encontrar o nome
            }
        }

        if (!encontrado) {
            System.out.println("Nome não encontrado no array.");
        }
    }
}
