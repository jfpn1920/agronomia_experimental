import java.util.Scanner;
public class agronomia_experimental {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] experimentos = new String[10];
        String[] cultivos = new String[10];
        String[] variedades = new String[10];
        String[] tratamientos = new String[10];
        String[] tiposSuelo = new String[10];
        double[] areas = new double[10];
        int[] cantidadesPlantas = new int[10];
        int[] duraciones = new int[10];
        double[] rendimientos = new double[10];
        String[] estados = new String[10];
        int total = 0;
        int opcion;
        //----------------------------------------------//
        //--|menu_principal_de_agronomia_experimental|--//
        //----------------------------------------------//
        do {
            System.out.println("menu principal de agronomia experimental");
            System.out.println("1) Registrar experimento");
            System.out.println("2) Editar experimento");
            System.out.println("3) Listar experimentos");
            System.out.println("4) Buscar experimento");
            System.out.println("5) Eliminar experimento");
            System.out.println("6) Mostrar resultados");
            System.out.println("7) Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = entrada.nextInt();
            entrada.nextLine();
            switch (opcion) {
                //---------------------------//
                //--|registrar_experimento|--//
                //---------------------------//
                case 1:
                    if (total >= experimentos.length) {
                        System.out.println("No hay espacio para registrar mas experimentos.");
                        break;
                    }
                    int id = total + 1;
                    System.out.println("registro del experimento");
                    System.out.println("id del experimento a registrar: " + id);
                    System.out.print("nombre del experimento: ");
                    experimentos[total] = entrada.nextLine();
                    System.out.print("cultivo utilizado: ");
                    cultivos[total] = entrada.nextLine();
                    System.out.print("variedad: ");
                    variedades[total] = entrada.nextLine();
                    System.out.print("tratamiento aplicado: ");
                    tratamientos[total] = entrada.nextLine();
                    System.out.print("tipo de suelo: ");
                    tiposSuelo[total] = entrada.nextLine();
                    System.out.print("area experimental (hectareas): ");
                    areas[total] = entrada.nextDouble();
                    System.out.print("cantidad de plantas: ");
                    cantidadesPlantas[total] = entrada.nextInt();
                    System.out.print("duracion del experimento (dias): ");
                    duraciones[total] = entrada.nextInt();
                    System.out.print("rendimiento obtenido (toneladas/ha): ");
                    rendimientos[total] = entrada.nextDouble();
                    entrada.nextLine();
                    System.out.print("estado del experimento: ");
                    estados[total] = entrada.nextLine();
                    System.out.println("Experimento registrado correctamente.");
                    total++;
                    break;
                //------------------------//
                //--|editar_experimento|--//
                //------------------------//
                case 2:
                    if (total == 0) {
                        System.out.println("No existen experimentos registrados.");
                        break;
                    }
                    System.out.println("Datos de los experimentos");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Experimento: " + experimentos[i] + " | Cultivo: " + cultivos[i] + " | Variedad: " + variedades[i] + " | Tratamiento: " + tratamientos[i] + " | Suelo: " + tiposSuelo[i] + " | Area: " + areas[i] + " hectareas | Plantas: " + cantidadesPlantas[i] + " | Duracion: " + duraciones[i] + " dias | Rendimiento: " + rendimientos[i] + " toneladas/ha | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID del experimento: ");
                    int idBuscar = entrada.nextInt();
                    entrada.nextLine();
                    if (idBuscar >= 1 && idBuscar <= total) {
                        int posicion = idBuscar - 1;
                        System.out.println("Editar el dato del experimento");
                        System.out.print("Nuevo nombre del experimento: ");
                        experimentos[posicion] = entrada.nextLine();
                        System.out.print("Nuevo cultivo utilizado: ");
                        cultivos[posicion] = entrada.nextLine();
                        System.out.print("Nueva variedad: ");
                        variedades[posicion] = entrada.nextLine();
                        System.out.print("Nuevo tratamiento aplicado: ");
                        tratamientos[posicion] = entrada.nextLine();
                        System.out.print("Nuevo tipo de suelo: ");
                        tiposSuelo[posicion] = entrada.nextLine();
                        System.out.print("Nueva area experimental (hectareas): ");
                        areas[posicion] = entrada.nextDouble();
                        System.out.print("Nueva cantidad de plantas: ");
                        cantidadesPlantas[posicion] = entrada.nextInt();
                        System.out.print("Nueva duracion del experimento (dias): ");
                        duraciones[posicion] = entrada.nextInt();
                        System.out.print("Nuevo rendimiento obtenido (toneladas/ha): ");
                        rendimientos[posicion] = entrada.nextDouble();
                        entrada.nextLine();
                        System.out.print("Nuevo estado del experimento: ");
                        estados[posicion] = entrada.nextLine();
                        System.out.println("Experimento actualizado correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //-------------------------//
                //--|listar_experimentos|--//
                //-------------------------//
                case 3:
                    if (total == 0) {
                        System.out.println("No existen experimentos registrados.");
                    } else {
                        System.out.println("Lista de experimentos");
                        for (int i = 0; i < total; i++) {
                            System.out.println("ID: " + (i + 1) + " | Experimento: " + experimentos[i] + " | Cultivo: " + cultivos[i] + " | Variedad: " + variedades[i] + " | Tratamiento: " + tratamientos[i] + " | Suelo: " + tiposSuelo[i] + " | Area: " + areas[i] + " hectareas | Plantas: " + cantidadesPlantas[i] + " | Duracion: " + duraciones[i] + " dias | Rendimiento: " + rendimientos[i] + " toneladas/ha | Estado: " + estados[i]);
                        }
                    }
                    break;
                //------------------------//
                //--|buscar_experimento|--//
                //------------------------//
                case 4:
                    if (total == 0) {
                        System.out.println("No existen experimentos registrados.");
                        break;
                    }
                    System.out.println("busqueda de experimento");
                    System.out.print("ingresa la id para buscar experimento: ");
                    int idBusqueda = entrada.nextInt();
                    entrada.nextLine();
                    if (idBusqueda >= 1 && idBusqueda <= total) {
                        int posicion = idBusqueda - 1;
                        System.out.println("Datos del experimento encontrado:");
                        System.out.println("ID: " + idBusqueda + " | Experimento: " + experimentos[posicion] + " | Cultivo: " + cultivos[posicion] + " | Variedad: " + variedades[posicion] + " | Tratamiento: " + tratamientos[posicion] + " | Suelo: " + tiposSuelo[posicion] + " | Area: " + areas[posicion] + " hectareas | Plantas: " + cantidadesPlantas[posicion] + " | Duracion: " + duraciones[posicion] + " dias | Rendimiento: " + rendimientos[posicion] + " toneladas/ha | Estado: " + estados[posicion]);
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //--------------------------//
                //--|eliminar_experimento|--//
                //--------------------------//
                case 5:
                    if (total == 0) {
                        System.out.println("No existen experimentos registrados.");
                        break;
                    }
                    System.out.println("Datos de los experimentos");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Experimento: " + experimentos[i] + " | Cultivo: " + cultivos[i] + " | Variedad: " + variedades[i] + " | Tratamiento: " + tratamientos[i] + " | Suelo: " + tiposSuelo[i] + " | Area: " + areas[i] + " hectareas | Plantas: " + cantidadesPlantas[i] + " | Duracion: " + duraciones[i] + " dias | Rendimiento: " + rendimientos[i] + " toneladas/ha | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID del experimento a eliminar: ");
                    int idEliminar = entrada.nextInt();
                    entrada.nextLine();
                    if (idEliminar >= 1 && idEliminar <= total) {
                        int posicion = idEliminar - 1;
                        for (int i = posicion; i < total - 1; i++) {
                            experimentos[i] = experimentos[i + 1];
                            cultivos[i] = cultivos[i + 1];
                            variedades[i] = variedades[i + 1];
                            tratamientos[i] = tratamientos[i + 1];
                            tiposSuelo[i] = tiposSuelo[i + 1];
                            areas[i] = areas[i + 1];
                            cantidadesPlantas[i] = cantidadesPlantas[i + 1];
                            duraciones[i] = duraciones[i + 1];
                            rendimientos[i] = rendimientos[i + 1];
                            estados[i] = estados[i + 1];
                        }
                        total--;
                        System.out.println("Experimento eliminado correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //------------------------//
                //--|mostrar_resultados|--//
                //------------------------//
                case 6:
                    if (total == 0) {
                        System.out.println("No existen experimentos registrados.");
                        break;
                    }
                    int plantasTotales = 0;
                    double areaTotal = 0;
                    double rendimientoTotal = 0;
                    double mayorRendimiento = rendimientos[0];
                    double menorRendimiento = rendimientos[0];
                    int posicionMayor = 0;
                    int posicionMenor = 0;
                    int enPrueba = 0;
                    int finalizados = 0;
                    int otrosEstados = 0;
                    for (int i = 0; i < total; i++) {
                        plantasTotales += cantidadesPlantas[i];
                        areaTotal += areas[i];
                        rendimientoTotal += rendimientos[i];
                        if (rendimientos[i] > mayorRendimiento) {
                            mayorRendimiento = rendimientos[i];
                            posicionMayor = i;
                        }
                        if (rendimientos[i] < menorRendimiento) {
                            menorRendimiento = rendimientos[i];
                            posicionMenor = i;
                        }
                        if (estados[i].equalsIgnoreCase("En prueba")) {
                            enPrueba++;
                        } else if (estados[i].equalsIgnoreCase("Finalizado")) {
                            finalizados++;
                        } else {
                            otrosEstados++;
                        }
                    }
                    double promedioRendimiento = rendimientoTotal / total;
                    System.out.println("resumen de agronomia experimental");
                    System.out.println("Experimentos registrados: " + total);
                    System.out.println("Plantas utilizadas: " + plantasTotales);
                    System.out.println("Area experimental: " + areaTotal + " hectareas");
                    System.out.println("Promedio de rendimiento: " + promedioRendimiento + " toneladas/ha");
                    System.out.println("Mayor rendimiento: " + experimentos[posicionMayor] + " - " + mayorRendimiento + " toneladas/ha");
                    System.out.println("Menor rendimiento: " + experimentos[posicionMenor] + " - " + menorRendimiento + " toneladas/ha");
                    System.out.println("En prueba: " + enPrueba);
                    System.out.println("Finalizados: " + finalizados);
                    System.out.println("Otros estados: " + otrosEstados);
                    break;
                //------------------------------//
                //--|salir_del_menu_principal|--//
                //------------------------------//
                case 7:
                    System.out.println("Gracias por utilizar Agronomia Experimental.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 7);
        entrada.close();
    }
}