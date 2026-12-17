package dev.java10x.cadastroninjja.Missoes;

import com.fasterxml.jackson.annotation.JsonIgnore;
import dev.java10x.cadastroninjja.Ninja.Controller.Services.NinjaModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "tb_Missoes")
public class MissoesModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private   long id;
    private String Rank;
    private String NomeMissão;
    //Uma missao pode ter varios ninjas
    @OneToMany(mappedBy = "missoesModel")
    private List<NinjaModel>ninja;

}
