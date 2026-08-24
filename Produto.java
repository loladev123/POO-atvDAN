package ProjetoProduto;
public class Produto {
    
String nome;
String codigo;
Double preco;
Integer quantidadeEstoque;


public Produto(){
// Construtor padrão
}

public Produto(String nome, String codigo, Double preco, Integer quantidadeEstoque){
    this.nome = nome;
    this.codigo = codigo;
    this.preco = preco;
    this.quantidadeEstoque = quantidadeEstoque;
}
@Override
    public String toString(){
        return "Produto [nome=" + nome +
", codigo=" + codigo +", preo=R$" + preco +", quantidadeEstoque=" + quantidadeEstoque + "]";}}

