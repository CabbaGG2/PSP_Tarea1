//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        RetornarInformacionDatos();
    }
    public static void RetornarInformacionDatos () {
        Runtime maquina = Runtime.getRuntime();


        long memoriaTotalMib = maquina.totalMemory() / 1024;

        long memoriaLibreMib = maquina.freeMemory() / 1024;

        long memoriaUtilizadaMib = memoriaTotalMib - memoriaLibreMib;

        int numeroProcesadoresDisp = maquina.availableProcessors();

        String versionJava = System.getProperty("java.version","version de java:");
        String os = System.getProperty("os.name","systema operativo");


        System.out.println("Memoria total: " + memoriaTotalMib + " Memoria libre: " + memoriaLibreMib + " Memoria utilizada: " + memoriaUtilizadaMib);
        System.out.println("Numero de procesadores disponibles para la JVM: " + numeroProcesadoresDisp);
        System.out.println("version de Java: " + versionJava + " Sistema operativo: " + os);


    }


}



