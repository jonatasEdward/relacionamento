package com.jonatas.relacionamento.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "TB_PERFIL")
public class Perfil {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long  id;

    private String username;

    @OneToOne(cascade = CascadeType.ALL)
    private Usuario usuario;

    public Perfil() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
