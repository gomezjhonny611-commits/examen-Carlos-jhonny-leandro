public class Main {
    public static void main(String[] args) {

        GestorReservas gestor = new GestorReservas(4);

        
        SalaTradicional s1 = new SalaTradicional("T01", "Avatar", 12000, 160);
        SalaTradicional s2 = new SalaTradicional("T02", "Batman", 10000, 140);

    
        Sala3D d1 = new Sala3D("D01", "Spiderman 3D", 15000, 3000);
        Sala3D d2 = new Sala3D("D02", "Mario Bros 3D", 13000, 2500);

        gestor.agregarReserva(s1);
        gestor.agregarReserva(s2);
        gestor.agregarReserva(d1);
        gestor.agregarReserva(d2);

        double total = 0;

       for (Reserva r : gestor.getReservas()) {
    if (r != null) {
        System.out.println(r.obtenerDetalles());

        if (r instanceof Sala3D) {
            Sala3D aux = (Sala3D) r;
            total += aux.getCostoBase() + aux.getValorLentes();
        } else {
            total += r.getCostoBase();
        }
    }
}

            }
        }

        System.out.println("Costo total: " + total);



