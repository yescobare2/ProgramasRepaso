package repaso.progra;
import java.util.Scanner;
public class Main {

	    static Scanner sc = new Scanner(System.in);

	    public static void main(String[] args) {

	        int opcion;

	        do{

	            // ===== MENÚ =====
	            System.out.println("\n------ MENU DE EJERCICIOS ------");
	            System.out.println("1. Suma divisibles entre 4");
	            System.out.println("2. Factorial");
	            System.out.println("3. Contar positivos, negativos y ceros");
	            System.out.println("4. Promedio de pares");
	            System.out.println("5. Suma de digitos");
	            System.out.println("6. Multiplo de 7 o 11");
	            System.out.println("7. Divisible entre 3 pero no entre 2");
	            System.out.println("8. Momento del dia");
	            System.out.println("9. Numero romano");
	            System.out.println("10. Calculadora");
	            System.out.println("11. Mayor, menor y diferencia");
	            System.out.println("12. Tabla de division");
	            System.out.println("13. Cantidad de digitos pares");
	            System.out.println("14. Numero triangular");
	            System.out.println("15. Promedio de negativos");
	            System.out.println("16. Multiplos de 6");
	            System.out.println("17. Potencia de 2");
	            System.out.println("18. Numero invertido");
	            System.out.println("19. Suma de 1 a n par o impar");
	            System.out.println("20. Celsius a Fahrenheit");
	            System.out.println("0. Salir");

	            System.out.print("Seleccione una opcion: ");
	            opcion = sc.nextInt();

	            switch(opcion){

	                case 1: sumaDivisible4(); break;
	                case 2: factorial(); break;
	                case 3: contarNumeros(); break;
	                case 4: promedioPares(); break;
	                case 5: sumaDigitos(); break;
	                case 6: multiplo7o11(); break;
	                case 7: divisible3No2(); break;
	                case 8: momentoDia(); break;
	                case 9: numeroRomano(); break;
	                case 10: calculadora(); break;
	                case 11: mayorMenor(); break;
	                case 12: tablaDivision(); break;
	                case 13: digitosPares(); break;
	                case 14: numeroTriangular(); break;
	                case 15: promedioNegativos(); break;
	                case 16: multiplos6(); break;
	                case 17: potencia2(); break;
	                case 18: numeroInvertido(); break;
	                case 19: sumaParImpar(); break;
	                case 20: celsiusFahrenheit(); break;

	                case 0:
	                    System.out.println("Programa finalizado");
	                break;

	                default:
	                    System.out.println("Opcion incorrecta");

	            }

	        }while(opcion != 0);

	    }

	    // ===== 1 =====
	    public static void sumaDivisible4(){
	        System.out.print("Ingrese n: ");
	        int n = sc.nextInt();
	        int suma = 0;

	        for(int i=1;i<=n;i++){
	            if(i%4==0){
	                suma += i;
	            }
	        }

	        System.out.println("Suma: "+suma);
	    }

	    // ===== 2 =====
	    public static void factorial(){
	        System.out.print("Ingrese n: ");
	        int n = sc.nextInt();
	        int factorial=1;

	        for(int i=1;i<=n;i++){
	            factorial*=i;
	        }

	        System.out.println("Factorial: "+factorial);
	    }

	    // ===== 3 =====
	    public static void contarNumeros(){

	        System.out.print("Cantidad de numeros: ");
	        int n=sc.nextInt();

	        int pos=0,neg=0,cer=0;

	        for(int i=1;i<=n;i++){

	            int num=sc.nextInt();

	            if(num>0)
	                pos++;
	            else if(num<0)
	                neg++;
	            else
	                cer++;
	        }

	        System.out.println("Positivos: "+pos);
	        System.out.println("Negativos: "+neg);
	        System.out.println("Ceros: "+cer);
	    }

	    // ===== 4 =====
	    public static void promedioPares(){

	        System.out.print("Ingrese n: ");
	        int n=sc.nextInt();

	        int suma=0;
	        int cont=0;

	        for(int i=1;i<=n;i++){

	            if(i%2==0){
	                suma+=i;
	                cont++;
	            }

	        }

	        if(cont>0)
	            System.out.println("Promedio: "+(suma/cont));
	    }

	    // ===== 5 =====
	    public static void sumaDigitos(){
	    	
         System.out.println("Ingrese un numero");
	        int n=sc.nextInt();
	        
	        int suma=0;

	        while(n>0){

	            suma+=n%10;
	            n/=10;

	        }

	        System.out.println("Suma digitos: "+suma);
	    }

	    // ===== 6 =====
	    public static void multiplo7o11(){
	    	
        System.out.println("Ingrese un numero");
	        int n=sc.nextInt();

	        if(n%7==0 || n%11==0)
	            System.out.println("Es multiplo");
	        else
	            System.out.println("No es multiplo");
	    }

	    // ===== 7 =====
	    public static void divisible3No2(){
        System.out.println("Ingrese un numero");
	        int n=sc.nextInt();

	        for(int i=1;i<=n;i++){

	            if(i%3==0 && i%2!=0)
	          
	                System.out.println(i);

	        }
	    }

	    // ===== 8 =====
	    public static void momentoDia(){
	    	 System.out.println("Ingrese la hora solo como numero (0-23)");
	        int hora=sc.nextInt();

	        if(hora<12)
	            System.out.println("Mañana");
	        else if(hora<18)
	            System.out.println("Tarde");
	        else
	            System.out.println("Noche");
	    }

	    // ===== 9 =====
	    public static void numeroRomano(){
	    	
	    	System.out.println("---Numeros Romanos---");
	    	System.out.println("Covertir el 1 a numero Romano");
	    	System.out.println("Covertir el 2 a numero Romano");
	    	System.out.println("Covertir el 3 a numero Romano");
	    	System.out.println("Covertir el 4 a numero Romano");
	    	System.out.println("Covertir el 5 a numero Romano");
	    	
	    	System.out.println("Ingrese su opcion");
	        int n=sc.nextInt();

	        switch(n){

	            case 1: System.out.println("I"); break;
	            case 2: System.out.println("II"); break;
	            case 3: System.out.println("III"); break;
	            case 4: System.out.println("IV"); break;
	            case 5: System.out.println("V"); break;
	            
	            default: System.out.println("Opcion invalida, ingrese un numero del 1 al 5");

	        }
	    }

	    // ===== 10 =====
	    public static void calculadora(){
	    	 System.out.println("Ingrese un numero");
	         int a=sc.nextInt();
	         
	    	 System.out.println("Ingrese otro numero");
	    	   int b=sc.nextInt();
	    	   
	    	 System.out.println("Elija la operacion");
	    	 System.out.println("1 = Suma");
	    	 System.out.println("2 = Resta");
	    	 System.out.println("3 = Multiplicacion");
	    	 
	        int op=sc.nextInt();
	       
	        switch(op){

	            case 1: System.out.println(a+b); break;
	            case 2: System.out.println(a-b); break;
	            case 3: System.out.println(a*b); break;

	        }
	    }

	    // ===== 11 =====
	    public static void mayorMenor(){
	    	System.out.println("Ingrese un numero");
	        int a=sc.nextInt();
	        
	    	System.out.println("Ingrese otro numero");
	    	 int b=sc.nextInt();
	        
	        int mayor=Math.max(a,b);
	        int menor=Math.min(a,b);

	        System.out.println("Mayor: "+mayor);
	        System.out.println("Menor: "+menor);
	        System.out.println("Diferencia: "+Math.abs(a-b));
	    }

	    // ===== 12 =====
	    public static void tablaDivision(){
	    	
	    	System.out.println("Ingrese un numero (sin decimales)");
	        int n=sc.nextInt();

	        for(int i=1;i<=10;i++){
	            System.out.println(n+" / "+i+" = "+(n/i));
	        }
	    }

	    // ===== 13 =====
	    public static void digitosPares(){
	    	
	    	System.out.println("Ingrese un numero");
	        int n=sc.nextInt();
	        int cont=0;

	        while(n>0){

	            int d=n%10;

	            if(d%2==0)
	                cont++;

	            n/=10;
	        }

	        System.out.println("Digitos pares: "+cont);
	    }

	    // ===== 14 =====
	    public static void numeroTriangular(){
	    	
	    	System.out.println("Ingrese un numero");
	        int n=sc.nextInt();
	        int suma=0;
	        int i=1;

	        while(suma<n){

	            suma+=i;
	            i++;

	        }

	        if(suma==n)
	            System.out.println("Es triangular");
	        else
	            System.out.println("No es triangular");
	    }

	    // ===== 15 =====
	    public static void promedioNegativos(){
	    	
	    	System.out.println("Ingrese un numero");
	        int n=sc.nextInt();
	        int suma=0;
	        int cont=0;

	        for(int i=1;i<=n;i++){

	            int num=sc.nextInt();

	            if(num<0){
	                suma+=num;
	                cont++;
	            }
	        }

	        if(cont>0)
	            System.out.println("Promedio: "+(suma/cont));
	        else
	            System.out.println("No hay negativos");
	    }

	    // ===== 16 =====
	    public static void multiplos6(){
	    	
	    	System.out.println("Ingrese un numero");
	        int n=sc.nextInt();

	        for(int i=1;i<=n;i++){
	            System.out.println(6*i);
	        }
	    }

	    // ===== 17 =====
	    public static void potencia2(){
	    	
	    	System.out.println("Ingrese un numero");
	        int n=sc.nextInt();

	        while(n%2==0){
	            n/=2;
	        }

	        if(n==1)
	            System.out.println("Es potencia de 2");
	        else
	            System.out.println("No es potencia de 2");
	    }

	    // ===== 18 =====
	    public static void numeroInvertido(){
	    	
	    	System.out.println("Ingrese un numero");
	        int n=sc.nextInt();
	        int inv=0;

	        while(n>0){

	            inv=inv*10+n%10;
	            n/=10;

	        }

	        System.out.println("Invertido: "+inv);
	    }

	    // ===== 19 =====
	    public static void sumaParImpar(){
	    	
	    	System.out.println("Ingrese un numero");
	        int n=sc.nextInt();

	        int suma=n*(n+1)/2;

	        if(suma%2==0)
	            System.out.println("Par");
	        else
	            System.out.println("Impar");
	    }

	    // ===== 20 =====
	    public static void celsiusFahrenheit(){
	    	
	    	System.out.println("Ingrese la temperatura en Celsius");

	        double c=sc.nextDouble();

	        double f=(c*9/5)+32;

	        System.out.println("Fahrenheit: "+f);
	    }

	}