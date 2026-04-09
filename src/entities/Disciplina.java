package entities;

public class Disciplina {
    private int idDisciplina;
    private String nomedisciplina;
    private int cargahoraria;

    public Disciplina() {
    }

    public Disciplina(int idDisciplina, String nomedisciplina, int cargahoraria) {
        this.idDisciplina = idDisciplina;
        this.nomedisciplina = nomedisciplina;
        this.cargahoraria = cargahoraria;
    }

    public int getIdDisciplina() {
        return idDisciplina;
    }

    public void setIdDisciplina(int idDisciplina) {
        this.idDisciplina = idDisciplina;
    }

    public String getNomeDisciplina() {
        return nomedisciplina;
    }

    public void setNomeDisciplina(String nomedisciplina) {
        this.nomedisciplina = nomedisciplina;
    }

    public int getCargaHoraria() {
        return cargahoraria;
    }

    public void setCargaHoraria(int cargahoraria) {
        this.cargahoraria = cargahoraria;
    }
}