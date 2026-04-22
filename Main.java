
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Cliente c1 = new Cliente(1010, "Cristian Medrano", 1500, 0);
        Cliente c2 = new Cliente(2020, "Dariana Castillo", 2500, 0);
        Cliente[] clientes = { c1, c2 };
        for(int i = 0; i < clientes.length; i++){
            System.out.println("Cliente: "+(i+1)+"\n"+clientes[i]);
        }
        System.out.println("\n\n");
        Scanner sc = new Scanner(System.in);

        int selCliente;
        int opt = 0;
        while (opt != 4) {
            printMenu();
            opt = sc.nextInt();
            if (opt <= 3 && opt >= 1) {
                System.out.println("Ingrese el ID del cliente [1-2]:");
                selCliente = sc.nextInt();
                if (selCliente != 1 && selCliente != 2) {
                    System.out.println("No se ha encontrado el ID del cliente.\n Regresando al MENU anterior...");
                } else {
                    clientes[selCliente - 1] = acciones(opt, clientes[selCliente - 1]);
                }

            } else if (opt != 4) {
                System.out.println("Opcion no valida.");
            }

        }
        System.out.println("Saliendo...");
    }

    public static void printMenu() {
        System.out.println("--- TIENDA DE DEPORTES ---\n1.Comprar\n2.Abonar\n3.Consultar Datos\n4.Salir");
    }

    public static Cliente acciones(int opt, Cliente c) {
         Scanner sc = new Scanner(System.in);
        switch (opt) {
            case 1:// comprar
                   // factura
                int noPieza;
                String descProducto;
                float precioUnitario;
                int cantidad;
               
                System.out.println("Ingrese el numero de pieza:");
                noPieza = sc.nextInt();
                System.out.println("Ingrese la descripcion del producto:");
                descProducto = sc.next();
                System.out.println("Ingrese el precio unitario:");
                precioUnitario = sc.nextFloat();
                System.out.println("Ingrese la cantidad a comprar:");
                cantidad = sc.nextInt();
                Factura f = new Factura(descProducto, noPieza, precioUnitario, cantidad);
                if(precioUnitario <=0 || cantidad <= 0){
                    System.out.println("Cantidad Invalida.");
                    break;
                }
                if (f.calcularPrecioTotal() <= c.getLimiteCredito()) {
                    c.setSaldo(c.getSaldo() + f.calcularPrecioTotal());
                    c.setLimiteCredito(c.getLimiteCredito() - f.calcularPrecioTotal());
                    System.out.println("Haz comprado x"+cantidad+" "+descProducto+" por $"+f.calcularPrecioTotal()+"\n");
                    System.out.println("Tus datos se han actualizado:\n"+c);
                    System.out.println("Volviendo al MENU PRINCIPAL...\n\n\n");
                }else{
                    System.out.println("No tienes suficiente crédito para realizar esta compra.");
                    System.out.println("Volviendo al MENU PRINCIPAL...\n\n\n");
                }

                break;
            case 2:
                // abonar
             
                System.out.println("Ingrese el monto a abonar:");
                float monto = sc.nextFloat();
                float saldoDeuda = c.getSaldo();
                float extra = 0;
                System.out.println("Haz abonado $"+monto+" a tu cuenta.");
                c.setLimiteCredito(c.getLimiteCredito()+monto);
                if(monto>saldoDeuda){
                    extra = monto - saldoDeuda;
                System.out.println("Abonaste mas de lo que debias, se han agregado $"+extra+" al limite de credito.");
                }
                c.setSaldo(saldoDeuda-(monto-extra));
                System.out.println("Tus datos se han actualizado:\n"+c);
                System.out.println("Volviendo al MENU PRINCIPAL...\n\n\n");
                break;
            case 3:
                // consultar datos
                System.out.println("Tus datos son:\n"+c);
                break;
            default:
                break;
        }
        return c;
    }

}
