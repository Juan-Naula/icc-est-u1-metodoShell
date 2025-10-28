public class App {
    public static void main(String[] args) throws Exception {
        int[] numeros={5, 0, 8, 4, 9, 6, 7, 2, 3};

        SortShell metodoShell = new SortShell();
        View view = new View();

        System.out.println("Original");
        view.printArray(numeros);
        System.out.println("Ordenado");
        metodoShell.sort(numeros, false);
        view.printArray(numeros);
    }
}
