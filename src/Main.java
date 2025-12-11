public class Main {
    public static void main(String[] args) {

        // Crear objeto para guardar datos
        EvaluacionPostulante postulante = new EvaluacionPostulante();

        // Asignar valores
        postulante.nombre = "Nairobi";
        postulante.edad = 35;
        postulante.aniosExperiencia = 8;
        postulante.estaActivoEnProceso = true;

        int horasSemanales = 40;

        // Cálculos
        int horasMensuales = horasSemanales * 4;
        double salarioTotal = postulante.salarioBaseMensual + postulante.bonoMensual;

        boolean cumpleEdad = postulante.edad >= postulante.edadMinima;
        boolean cumpleExperiencia = postulante.aniosExperiencia >= postulante.experienciaMinima;
        boolean esApto = cumpleEdad && cumpleExperiencia && postulante.estaActivoEnProceso;

        // IMPRIMIR INFORME
        System.out.println("INFORME DEL POSTULANTE");
        System.out.println("Nombre: " + postulante.nombre);
        System.out.println("Edad: " + postulante.edad);
        System.out.println("Años de experiencia: " + postulante.aniosExperiencia);

        System.out.println("\nHoras");
        System.out.println("Horas semanales: " + horasSemanales);
        System.out.println("Horas mensuales (aprox): " + horasMensuales);

        System.out.println("\nInformación salarial");
        System.out.println("Salario base mensual: $" + postulante.salarioBaseMensual);
        System.out.println("Bono mensual: $" + postulante.bonoMensual);
        System.out.println("Salario total mensual estimado: $" + salarioTotal);

        System.out.println("\nEvaluación");
        System.out.println("Cumple edad mínima: " + cumpleEdad);
        System.out.println("Cumple experiencia mínima: " + cumpleExperiencia);
        System.out.println("¿Es apto para el trabajo?: " + esApto);
    }
}
