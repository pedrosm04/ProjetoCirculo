

package Principal;

import model.Circulo;
import javax.swing.JOptionPane;
public class Principal {

    public static void main(String[] args) {
        Circulo c1 = new Circulo();
        
        c1.setRaio(Double.parseDouble(JOptionPane.showInputDialog("Insira o valor do raio: ")));
        
        JOptionPane.showMessageDialog(null, "A area do circulo é: " + c1.getArea());
        
    }
}
