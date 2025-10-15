public class App {
    public static void main(String[] args){try{
        System.out.print("Por favor, introduzca la altura (en metros) desde la que cae el objeto: ");
        
        double h = Double.parseDouble(System.console().readLine());
        double G = 9.81;

        if (h < 0){
            System.out.println("No tiene solución.");
        }else{
            System.out.printf("El objeto tarda %.2f segundos en caer", Math.sqrt(2 * h / G));
        }
    }catch (NullPointerException e) {
            System.out.println("Introduce un valor");
        } catch (NumberFormatException e) {
            System.out.println("Introduce un número válido");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado");
    }
}
}