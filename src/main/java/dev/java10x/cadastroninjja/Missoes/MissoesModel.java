package dev.java10x.cadastroninjja.Missoes;

import dev.java10x.cadastroninjja.Ninja.Controller.Services.NinjaModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "tb_Missoes")
public class MissoesModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private   long id;
    private String Rank;
    private String NomeMissão;
    private NinjaModel ninjaModel;
    //Uma missao pode ter varios ninjas
    @OneToMany(mappedBy = "Missoes")
    private List<NinjaModel> ninja;

}
