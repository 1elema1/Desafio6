/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package stringclases;


/**
 *
 * @author Fede
 */

import java.util.Scanner;


public class StringClases {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // 1. Mostrar cuántos caracteres tienen estas palabras
        System.out.println("=== EJERCICIO 1: LONGITUD DE PALABRAS ===");
        String[] palabras = {"Argentina", "Murciélago", "Van Gogh", "Abracadabra!!", "Hipopotomonstrosesquipedaliofobia"};
        for (String palabra : palabras) {
            System.out.println("'" + palabra + "' tiene " + palabra.length() + " caracteres");
        }
        
        // 2. De la palabra "Chocolate"
        System.out.println("\n=== EJERCICIO 2: CHOCOLATE ===");
        String chocolate = "Chocolate";
        System.out.println("Primera letra: " + chocolate.charAt(0));
        System.out.println("Tercera letra: " + chocolate.charAt(2));
        System.out.println("Última letra: " + chocolate.charAt(chocolate.length() - 1));
        
        // 3. Extraer "sol" de "Girasol"
        System.out.println("\n=== EJERCICIO 3: EXTRAER SOL ===");
        String girasol = "Girasol";
        String sol = girasol.substring(4); // desde posición 5 hasta el final
        System.out.println("De '" + girasol + "' extraemos: '" + sol + "'");
        
        // 4. Separar "Murcielago" en sílabas con substring()
        System.out.println("\n=== EJERCICIO 4: SÍLABAS DE MURCIÉLAGO ===");
        String murcielago = "Murcielago";
        String silaba1 = murcielago.substring(0, 3); // "Mur"
        String silaba2 = murcielago.substring(3, 6); // "cie"
        String silaba3 = murcielago.substring(6, 8); // "la"
        String silaba4 = murcielago.substring(8);    // "go"
        System.out.println("Sílabas: " + silaba1 + " - " + silaba2 + " - " + silaba3 + " - " + silaba4);
        
        // 5. Comparar dos Strings: "Hola" y new String("Hola")
        System.out.println("\n=== EJERCICIO 5: COMPARACIÓN DE STRINGS ===");
        String hola1 = "Hola";
        String hola2 = new String("Hola");
        System.out.println("hola1 == hola2: " + (hola1 == hola2)); // false - diferentes referencias
        System.out.println("hola1.equals(hola2): " + hola1.equals(hola2)); // true - mismo contenido
        
        // 6. Comparar "JAVA" y "java"
        System.out.println("\n=== EJERCICIO 6: COMPARACIÓN CON MAYÚSCULAS ===");
        String java1 = "JAVA";
        String java2 = "java";
        System.out.println("JAVA.equals(java): " + java1.equals(java2)); // false
        System.out.println("JAVA.equalsIgnoreCase(java): " + java1.equalsIgnoreCase(java2)); // true
        
        // 7. Pedir nombre y comparar con "Juan"
        System.out.println("\n=== EJERCICIO 7: COMPARACIÓN CON JUAN ===");
        System.out.print("Ingresa tu nombre: ");
        String nombre = scanner.nextLine();
        if (nombre.equals("Juan")) {
            System.out.println("Bienvenido Juan");
        } else {
            System.out.println("No eres Juan");
        }
        
        // 8. Recorrer "Elefante" letra por letra
        System.out.println("\n=== EJERCICIO 8: RECORRER ELEFANTE ===");
        String elefante = "Elefante";
        for (int i = 0; i < elefante.length(); i++) {
            System.out.println("Posición " + i + ": " + elefante.charAt(i));
        }
        
        // 9. Contar cuántas veces aparece la letra 'a' en "manzana"
        System.out.println("\n=== EJERCICIO 9: CONTAR 'A' EN MANZANA ===");
        String manzana = "manzana";
        int contadorA = 0;
        for (int i = 0; i < manzana.length(); i++) {
            if (manzana.charAt(i) == 'a') {
                contadorA++;
            }
        }
        System.out.println("La letra 'a' aparece " + contadorA + " veces en '" + manzana + "'");
        
        // 10. Recorrer "Programar" y mostrar solo letras en posiciones pares
        System.out.println("\n=== EJERCICIO 10: POSICIONES PARES EN PROGRAMAR ===");
        String programar = "Programar";
        System.out.print("Letras en posiciones pares: ");
        for (int i = 0; i < programar.length(); i += 2) {
            System.out.print(programar.charAt(i) + " ");
        }
        System.out.println();
        
        // 11. Usar while para encontrar la primera vocal en "xylophon"
        System.out.println("\n=== EJERCICIO 11: PRIMERA VOCAL EN XYLOPHON ===");
        String xylophon = "xylophon";
        int indice = 0;
        boolean encontrada = false;
        while (indice < xylophon.length() && !encontrada) {
            char letra = xylophon.charAt(indice);
            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
                System.out.println("Primera vocal encontrada: '" + letra + "' en posición " + indice);
                encontrada = true;
            }
            indice++;
        }
        if (!encontrada) {
            System.out.println("No se encontraron vocales");
        }
        
        // 12. Recorrer "banana" y duplicar todas las letras
        System.out.println("\n=== EJERCICIO 12: DUPLICAR LETRAS DE BANANA ===");
        String banana = "banana";
        StringBuilder bananaDuplicada = new StringBuilder();
        for (int i = 0; i < banana.length(); i++) {
            char letra = banana.charAt(i);
            bananaDuplicada.append(letra).append(letra); // duplicar cada letra
        }
        System.out.println("'" + banana + "' duplicado: '" + bananaDuplicada.toString() + "'");
        
        // 13. Encontrar índice donde empieza "Java" en la frase
        System.out.println("\n=== EJERCICIO 13: ÍNDICE DE JAVA ===");
        String frase = "La programación en Java";
        int indiceJava = frase.indexOf("Java");
        System.out.println("'Java' empieza en el índice: " + indiceJava);
        
        // 14. Verificar si "Contraseña123" contiene "123"
        System.out.println("\n=== EJERCICIO 14: CONTIENE 123 ===");
        String contrasena = "Contraseña123";
        boolean contiene123 = contrasena.contains("123");
        System.out.println("'" + contrasena + "' contiene '123': " + contiene123);
        
        // 15. Verificar si "www.google.com" empieza con "https"
        System.out.println("\n=== EJERCICIO 15: EMPIEZA CON HTTPS ===");
        String url = "www.google.com";
        boolean empiezaHttps = url.startsWith("https");
        System.out.println("'" + url + "' empieza con 'https': " + empiezaHttps);
        
        // 16. Verificar si "documento.pdf" termina en ".pdf"
        System.out.println("\n=== EJERCICIO 16: TERMINA EN PDF ===");
        String archivo = "documento.pdf";
        boolean terminaPdf = archivo.endsWith(".pdf");
        System.out.println("'" + archivo + "' termina en '.pdf': " + terminaPdf);
        
        // 17. Validador básico de email
        System.out.println("\n=== EJERCICIO 17: VALIDADOR DE EMAIL ===");
        String email = "usuario@dominio.com";
        boolean tieneArroba = email.contains("@");
        boolean tienePunto = email.contains(".");
        boolean noEmpiezaConArroba = !email.startsWith("@");
        boolean noTerminaConArroba = !email.endsWith("@");
        boolean noEmpiezaConPunto = !email.startsWith(".");
        boolean noTerminaConPunto = !email.endsWith(".");
        boolean puntoDepuesArroba = email.indexOf("@") < email.lastIndexOf(".");
        
        boolean emailValido = tieneArroba && tienePunto && noEmpiezaConArroba && 
                             noTerminaConArroba && noEmpiezaConPunto && noTerminaConPunto && puntoDepuesArroba;
        
        System.out.println("Email '" + email + "' es válido: " + emailValido);
        
        // 18. Convertir "hola mundo" a mayúsculas
        System.out.println("\n=== EJERCICIO 18: MAYÚSCULAS ===");
        String holaMundo = "hola mundo";
        System.out.println("'" + holaMundo + "' en mayúsculas: '" + holaMundo.toUpperCase() + "'");
        
        // 19. Quitar espacios con trim()
        System.out.println("\n=== EJERCICIO 19: TRIM ===");
        String conEspacios1 = " Java ";
        String conEspacios2 = " Hola Mundo  ";
        System.out.println("'" + conEspacios1 + "' con trim: '" + conEspacios1.trim() + "'");
        System.out.println("'" + conEspacios2 + "' con trim: '" + conEspacios2.trim() + "'");
        
        // 20. Reemplazar "perro" por "gato"
        System.out.println("\n=== EJERCICIO 20: REEMPLAZAR PERRO ===");
        String frasePerro = "Mi perro juega";
        String fraseGato = frasePerro.replace("perro", "gato");
        System.out.println("Original: '" + frasePerro + "'");
        System.out.println("Reemplazado: '" + fraseGato + "'");
        
        // 21. Transformar "cAmArA" a minúsculas
        System.out.println("\n=== EJERCICIO 21: MINÚSCULAS ===");
        String camara = "cAmArA";
        System.out.println("'" + camara + "' en minúsculas: '" + camara.toLowerCase() + "'");
        
        // 22. Reemplazar "copas" en trabalenguas
        System.out.println("\n=== EJERCICIO 22: TRABALENGUAS ===");
        String trabalenguas = "Compre pocas copas, pocas copas compré y como compre pocas copas, pocas copas pague";
        String trabalenguasNuevo = trabalenguas.replace("copas", "tazas");
        System.out.println("Original: " + trabalenguas);
        System.out.println("Modificado: " + trabalenguasNuevo);
        
        // 23. Dividir "rojo,verde,azul" y mostrar cada color
        System.out.println("\n=== EJERCICIO 23: DIVIDIR COLORES ===");
        String colores = "rojo,verde,azul";
        String[] arrayColores = colores.split(",");
        for (int i = 0; i < arrayColores.length; i++) {
            System.out.println("Color " + (i + 1) + ": " + arrayColores[i]);
        }
        
        // 24. Separar días y mostrar el segundo
        System.out.println("\n=== EJERCICIO 24: SEGUNDO DÍA ===");
        String dias = "lunes-martes-miercoles";
        String[] arrayDias = dias.split("-");
        System.out.println("El segundo día es: " + arrayDias[1]);
        
        // 25. Contar palabras en "Java es muy divertido"
        System.out.println("\n=== EJERCICIO 25: CONTAR PALABRAS ===");
        String fraseJava = "Java es muy divertido";
        String[] palabrasArray = fraseJava.split(" ");
        System.out.println("La frase '" + fraseJava + "' tiene " + palabrasArray.length + " palabras");
        
        // 26. Dividir "123.456.789" por punto (escapado)
        System.out.println("\n=== EJERCICIO 26: DIVIDIR POR PUNTO ===");
        String numeros = "123.456.789";
        String[] partesNumero = numeros.split("\\.");
        for (int i = 0; i < partesNumero.length; i++) {
            System.out.println("Parte " + (i + 1) + ": " + partesNumero[i]);
        }
        
        // 27. Separar usuario y dominio de email
        System.out.println("\n=== EJERCICIO 27: SEPARAR EMAIL ===");
        String emailCompleto = "correo@gmail.com";
        String[] partesEmail = emailCompleto.split("@");
        System.out.println("Usuario: " + partesEmail[0]);
        System.out.println("Dominio: " + partesEmail[1]);
        
        // 28. Separar "bananaterracotapie" manualmente
        System.out.println("\n=== EJERCICIO 28: SEPARAR PALABRAS MANUALMENTE ===");
        String palabraLarga = "bananaterracotapie";
        String palabra1 = palabraLarga.substring(0, 6);    // "banana"
        String palabra2 = palabraLarga.substring(6, 15);   // "terracota"
        String palabra3 = palabraLarga.substring(15);      // "pie"
        System.out.println("Palabra 1: " + palabra1);
        System.out.println("Palabra 2: " + palabra2);
        System.out.println("Palabra 3: " + palabra3);
        
        // Mostrar "banana" con cada letra en línea diferente
        System.out.println("\nPalabra 'banana' letra por letra:");
        for (int i = 0; i < palabra1.length(); i++) {
            System.out.println(palabra1.charAt(i));
        }
        
        // 29. Contar todas las letras diferentes en "Programacion"
        System.out.println("\n=== EJERCICIO 29: CONTADOR DE LETRAS EN PROGRAMACION ===");
        contarLetras("Programacion");
        
        // 30. Validar contraseña
        System.out.println("\n=== EJERCICIO 30: VALIDAR CONTRASEÑA ===");
        String password = "MiClave123";
        boolean validarPassword = validarContrasena(password);
        System.out.println("La contraseña '" + password + "' es válida: " + validarPassword);
        
        // 31. Encriptador simple de vocales
        System.out.println("\n=== EJERCICIO 31: ENCRIPTADOR DE VOCALES ===");
        String textoParaEncriptar = "Hola Mundo";
        String textoEncriptado = encriptarVocales(textoParaEncriptar);
        System.out.println("Texto original: " + textoParaEncriptar);
        System.out.println("Texto encriptado: " + textoEncriptado);
        
        scanner.close();
    }
    
    // Método para contar letras en "Programacion"
    public static void contarLetras(String texto) {
        texto = texto.toLowerCase(); // convertir a minúsculas para contar sin distinción
        
        // Array para contar cada letra (a=0, b=1, ..., z=25)
        int[] contador = new int[26];
        
        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);
            if (letra >= 'a' && letra <= 'z') {
                contador[letra - 'a']++;
            }
        }
        
        // Mostrar solo las letras que aparecen
        for (int i = 0; i < 26; i++) {
            if (contador[i] > 0) {
                char letra = (char)('a' + i);
                System.out.println("Letra '" + letra + "': " + contador[i] + " veces");
            }
        }
    }
    
    // Método para validar contraseña
    public static boolean validarContrasena(String password) {
        if (password.length() < 8) {
            System.out.println("- Debe tener al menos 8 caracteres");
            return false;
        }
        
        boolean tieneMayuscula = false;
        boolean tieneNumero = false;
        
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                tieneMayuscula = true;
            }
            if (c >= '0' && c <= '9') {
                tieneNumero = true;
            }
        }
        
        if (!tieneMayuscula) {
            System.out.println("- Debe contener al menos una mayúscula");
        }
        if (!tieneNumero) {
            System.out.println("- Debe contener al menos un número");
        }
        
        return tieneMayuscula && tieneNumero;
    }
    
    // Método para encriptar vocales
    public static String encriptarVocales(String texto) {
        StringBuilder resultado = new StringBuilder();
        
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            switch (c) {
                case 'a':
                case 'A':
                    resultado.append('1');
                    break;
                case 'e':
                case 'E':
                    resultado.append('2');
                    break;
                case 'i':
                case 'I':
                    resultado.append('3');
                    break;
                case 'o':
                case 'O':
                    resultado.append('4');
                    break;
                case 'u':
                case 'U':
                    resultado.append('5');
                    break;
                default:
                    resultado.append(c);
                    break;
            }
        }
        
        return resultado.toString();
    }
    }
    

