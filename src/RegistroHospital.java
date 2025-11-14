import java.util.Scanner;

public class RegistroHospital {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int pisos=3;
        int habitaciones = 6;
        int[][] matriz = new int[pisos][habitaciones];
        System.out.println("0->DISPONIBLE"
        +"\n1->OCUPADA");

        System.out.println("=== INGRESO DE INFORMACIÓN DE CAMAS ===");
        for(int i=0;i<pisos;i++){
        for(int j=0;j<habitaciones;j++){
            System.out.println("Piso ["+(i+1)+"], habitacion: ["+(j+1)+"]");
            matriz[i][j] = sc.nextInt();
             if(matriz[i][j]<0 || matriz[i][j]>1){
             System.out.println("Tiene que ser un dato de 0 o 1");
       }
        }

       }
      

        System.out.println("=== MAPA DE CAMAS ===");

        System.out.println("piso 1:"+matriz[0][0]+matriz[0][1]+matriz[0][2]+matriz[0][3]+matriz[0][4]+matriz[0][5]
        +"\npiso 2:"+matriz[1][0]+matriz[1][1]+matriz[1][2]+matriz[1][3]+matriz[1][4]+matriz[1][5]
        +"\npiso 3:"+matriz[2][0]+matriz[2][1]+matriz[2][2]+matriz[2][3]+matriz[2][4]+matriz[2][5]);


        //calcular
         System.out.println("=== Calculos ===");
        int suma1=0;
        int suma0=0;
        int piso1=0;
        int piso2=0;
        int piso3=0;
       for(int i=0;i<pisos;i++){
        for(int j=0;j<habitaciones;j++){
            if(matriz[i][j]==0){
                suma0+=1;
            }else if(matriz[i][j]==1){
                suma1+=1;
            }
            if(i==0){
                if(matriz[i][j]==0){
                    piso1+=1;
                }
            }
            if(i==1){
                if(matriz[i][j]==0){
                    piso2+=1;
                }
            }
            if(i==2){
                if(matriz[i][j]==0){
                    piso3+=1;
                }
            }
       }
       }

//mostrar piso con mayor disponibilidad
    String pisoMayor="";
        if(piso1>piso2 && piso1>piso3){
        pisoMayor="piso 1";

       }
       if(piso2>piso1 && piso2>piso3){
        pisoMayor="piso 2";
       }
       if(piso3>piso1 && piso3>piso2){
        pisoMayor="piso 3";

       }
       System.out.println("El piso con mayor disponibilidad es el "+pisoMayor);
//mostrar total       
        System.out.println("El total de camas disponibles en el hospital es de: "+suma0);
        System.out.println("El total de camas ocupadas en el hospital es de:"+suma1);

       

        System.out.println("=== BÚSQUEDA DE CAMA ===");
        String estado="";
        System.out.println("Ingresar piso: (1-3)");
        int pisobuscar=sc.nextInt();
        System.out.println("Ingresar habitacion(1-6)");
        int habitacionbuscar=sc.nextInt();
        if(matriz[pisobuscar-1][habitacionbuscar-1]==0){
            estado="disponible";
        }
        if(matriz[pisobuscar-1][habitacionbuscar-1]==1){
            estado="ocupado";
        }

        System.out.println("Su habitacion esta en estado:"+matriz[pisobuscar-1][habitacionbuscar-1]+" osea: "+estado);

        System.out.println("=== ACTUALIZAR CAMA ==");
        System.out.println("Ingresar piso: (1-3)");
            int pisoact=sc.nextInt();
            System.out.println("Ingresar habitacion(1-6)");
            int habitacionact=sc.nextInt();
            System.out.println("Actualice su disponibilidad(0-1):");
            matriz[pisoact-1][habitacionact-1]=sc.nextInt();
        
        System.out.println("piso 1:"+matriz[0][0]+matriz[0][1]+matriz[0][2]+matriz[0][3]+matriz[0][4]+matriz[0][5]
        +"\npiso 2:"+matriz[1][0]+matriz[1][1]+matriz[1][2]+matriz[1][3]+matriz[1][4]+matriz[1][5]
        +"\npiso 3:"+matriz[2][0]+matriz[2][1]+matriz[2][2]+matriz[2][3]+matriz[2][4]+matriz[2][5]);


         


    }

}
