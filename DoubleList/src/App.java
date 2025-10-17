public class App {
    public static void main(String[] args) throws Exception {
        DoubleLinkedList DoubleList= new DoubleLinkedList();
        DoubleList.add(1);
        DoubleList.add(2);
        DoubleList.add(3);
        DoubleList.add(5);

        System.out.println("-------Lista antes de eliminar---------");
        DoubleList.imprimir();
        System.out.println("-------Lista despues de eliminar-----------");
        DoubleList.remove(1);
        DoubleList.imprimir();
        DoubleList.imprimirB();
   
    }
}
