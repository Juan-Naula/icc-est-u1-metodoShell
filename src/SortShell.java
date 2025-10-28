public class SortShell {
    public SortShell(){
        System.out.println("Metodo Shell");
    }

    public void sort(int[] numeros, boolean ase){
        int n = numeros.length;
        int comp = 0;
        int cambios = 0;
        for(int gap = n/2; gap>=1; gap/=2){
            //Insersion
            for(int i = gap; i < n; i++){
                boolean camb = false;
                int temp = numeros[i];
                int j = i;
                comp++;
                while (j >= gap && numeros[j-gap] > temp) {
                    numeros[j] = numeros[j-gap];
                    j-=gap;
                    camb = true;
                    cambios++;
                }
                numeros[j] = temp;
                if (camb) {
                    comp++;
                }
            }
        }
        comp=comp+cambios;
        System.out.println("Comp= " + comp);
        System.out.println("Cambios= " + cambios);
    }


}
