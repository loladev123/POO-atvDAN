public class Aluno {

String nome;
String curso;
String matricula;
double[] MediaFinal = new double[4];

public Aluno() {
}

public Aluno(String nome, String curso, String matricula, double[] MediaFinal) {
    this.nome = nome;
    this.curso = curso;
    this.matricula = matricula;
    this.MediaFinal = MediaFinal;
}

@Override 
public String toString(){
    return "Aluno [nome=" + nome + ", curso=" + curso + ", matricula=" + matricula + ", MediaFinal=" + MediaFinal[0] + "]";
}
}

