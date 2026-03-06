public class Main {

    public static void main(String[] args) {

        PedirDatos pd = new PedirDatos();

        System.out.println("1 Crear Mago");
        System.out.println("2 Crear Guerrero");
        System.out.println("3 Mostrar total de personajes");
        System.out.println("4. Salir");

        int opcion = pd.pedirInt("Elige una opcion");

        if (opcion == 1) {

            String nombre = pd.pedirString("Nombre");
            int edad = pd.pedirInt("Edad");
            String raza = pd.pedirString("Raza");
            int nivel = pd.pedirInt("Nivel");
            String tipoMagia = pd.pedirString("Tipo de magia");
            int mana = pd.pedirInt("Mana");

            Mago mago = new Mago(nombre, edad, raza, nivel, tipoMagia, mana);

            mago.mostrarInfo();
            mago.saludar();
            mago.lanzarHechizo();
            mago.mostrarMana();

        } else if (opcion == 2) {

            String nombre = pd.pedirString("Nombre");

            int edad = pd.pedirInt("Edad");

            String raza = pd.pedirString("Raza");

            int nivel = pd.pedirInt("Nivel");

            String arma = pd.pedirString("Arma");
            
            int fuerza = pd.pedirInt("Fuerza");

            Guerrero guerrero = new Guerrero(nombre, edad, raza, nivel, arma, fuerza);

            guerrero.mostrarInfo();
            guerrero.saludar();
            guerrero.atacar();
            guerrero.entrenarFuerza();
            guerrero.mostrarFuerza();

        } else if (opcion == 3) {

            System.out.println("Total de personajes creados: " + Personaje.totalPersonajes);
        } 
        
        else {
             
        }
        
    }
}

//tqm jeri :3