package  com.example.stockcontrol.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;
@Setter 
@Getter 
@Entity 
public class Printer {
    
    @Id 
    @GeneratedValue (strategy=GenerationType.IDENTITY)
    private  int id;
    private  String type;
    @OneToOne
    @JoinColumn (name="item_id")
    private  Item item;
    public Printer(){

    }
    public Printer(String type,Item item){
         this.type=type;
         this.item=item;
    }

}
