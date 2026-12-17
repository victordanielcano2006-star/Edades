
package Code_AUni;

public class AEdades {
 
    public double[] edades;

    
    public AEdades(double[] edades) {
        this.edades = edades;
    }

    
    public double promediar() {
        double asuma = 0;
        for (int i = 0; i < edades.length; i++) {
            asuma = asuma + edades[i];
        }
        return asuma / edades.length;
    }

    
    public double mayor() {
        double max = edades[0];
        for (int i = 1; i < edades.length; i++) {
            if (edades[i] > max) {
                max = edades[i];
            }
        }
        return max;
    }

   
    public double menor() {
        double min = edades[0];
        for (int i = 1; i < edades.length; i++) {
            if (edades[i] < min) {
                min = edades[i];
            }
        }
        return min;
    }

   
    public int contarMenores() {
        int cont = 0;
        for (int i = 0; i < edades.length; i++) {
            if (edades[i] < 18) {
                cont++;
            }
        }
        return cont;
    }

    
    public int contarMayores() {
        int cont = 0;
        for (int i = 0; i < edades.length; i++) {
            if (edades[i] >= 18) {
                cont++;
            }
        }
        return cont;
    }

    
    public String Invertido( double []edades) {
        String resultado="";
        for (int i = edades.length - 1; i >= 0; i--) {
            resultado += edades [i] + " ";
        }
        return resultado.trim();
    }

    
}
