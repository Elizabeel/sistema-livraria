import java.util.Date;

public class Autor {
    private int id;
    private String nome;
    private Date dataNacimento;

    public Autor(int id, String nome, Date dataNascimento){
        this.id = id;
        this.nome = nome;
        this.dataNacimento = dataNascimento;
    }

    public int getId(){
        return id;
    }

    public String getNome(){
        return nome;
    }

    public Date getDataNacimento(){
        return dataNacimento;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDataNacimento(Date dataNacimento) {
        this.dataNacimento = dataNacimento;
    }

    @Override
    public String toString() {
        return "Autor{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", dataNascimento=" + dataNacimento +
                '}';
    }
}
