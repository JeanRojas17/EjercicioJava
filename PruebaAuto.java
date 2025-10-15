public class PruebaAuto {
    
    public static void main(String[] args) {
        Automovil autoMazda = new Automovil("Mazda", 2026, 240, Automovil.tipoCom.GASOLINA, Automovil.tipoAuto.CIUDAD);
        autoMazda.mostrar();
        autoMazda.setVelocidadActual(100);
        System.out.println("Velocidad actual es: " +autoMazda.velocidadActual+ " km/h");
        autoMazda.acelerar(20);
        System.out.println("Velocidad actual es: " +autoMazda.velocidadActual+ " km/h");
        autoMazda.desacelerar(50);
        System.out.println("Velocidad actual es: " +autoMazda.velocidadActual+ " km/h");
        autoMazda.frenar();
        System.out.println("Velocidad actual es: " +autoMazda.velocidadActual+ " km/h");
        autoMazda.desacelerar(50);
        System.out.println("Velocidad actual es: " +autoMazda.velocidadActual+ " km/h");
        autoMazda.acelerar(250);
        System.out.println("Velocidad actual es: " +autoMazda.velocidadActual+ " km/h");


        autoMazda.calcularTiempoLlegada(120);
        System.out.println("Tiempo de llegada es: " +autoMazda.calcularTiempoLlegada(120));
    }
}