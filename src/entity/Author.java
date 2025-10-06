package entity;

import java.util.Date;

public class Author {

    private Integer id;
    private String  nome;
    private Date    dateBirthday;

    public Author(Integer id, String nome, Date dateBirthday) {
        this.id = id;
        this.nome = nome;
        this.dateBirthday = dateBirthday;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Date getDateBirthday() {
        return dateBirthday;
    }

    public void setDateBirthday(Date dateBirthday) {
        this.dateBirthday = dateBirthday;
    }
}
