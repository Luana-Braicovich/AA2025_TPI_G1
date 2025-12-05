import java.util.Scanner;
import java.util.HashMap;
public class ProblemaMoneda {

    //Variables de la clase 
    int[] totalMonedas= new int[]{10,2,1};
    int cambioMaximo=30;
    HashMap<Integer,int[]> mapeo= new HashMap<>();


    //Principal, el publico
    public int[] devolverCambio(int cambio, int opcion){
        /*Al entrar en este MÓDULO lo primero que hay que hacer es chequear que el total de cambio posible supere o iguale el cambio a dar*/   
        int[] aDevolver = new int[]{0,0,0}; 
        boolean sePudo=true;
        if( this.cambioMaximo == cambio) {
            //Devolvemos todo 
            aDevolver = this.totalMonedas.clone();
            //vaciar monedas y actualizar valor cambio
            restarTotalMonedas(this.totalMonedas); 
        }else{
            if (this.cambioMaximo > cambio) {
                // Algoritmo y cálculos
                if(opcion==0){
                    aDevolver = calculoMenorCantidad(cambio); //Si no se utiliza el recursivo
                }else{
                    recursivo(cambio,aDevolver); //Si es recursivo
                }
                sePudo=!(aDevolver[0]==0&&aDevolver[1]==0&&aDevolver[2]==0); 
            }else {
                sePudo=false;
            }
        }

        if(sePudo){
            this.cambioMaximo -= cambio;
            System.out.println("Se necesitan: " +aDevolver[0]+" monedas de uno, "+aDevolver[1]+" monedas de cinco y "+aDevolver[2]+" monedas de 10");
        }else{
            System.out.println("No se puede dar cambio");
        }
        return aDevolver;
    } 

    //Privado, el que hace los cálculos 
    private int[] calculoMenorCantidad(int cambio){
        int[] retorno;
        retorno=mapeo.get(cambio); //Metodo que devuelve un arreglo con la combinación mas óptima de monedas para obtener el cambio
        boolean verificaciones;
        if(retorno!=null){
            verificaciones=verificarSiSirve(retorno); //Verifica si hay la cantidad de monedas necesarias para el arreglo de la última combinación más óptima sigue estando disponible
            if(!verificaciones){
                retorno=calcular(cambio);
            }else{
                System.out.println("Estaba en el mapeo");
                restarTotalMonedas(retorno); 
                
            }
        }else{
            retorno = calcular(cambio);
        }
        return retorno;
    }

    private int[] calcular(int c){
        int cambio=c;
        int[] retorno= new int[]{0,0,0};
        if(cambio>0){
            while(cambio>=10 && this.totalMonedas[2]>0){
                retorno[2]+=1;
                cambio-=10;
                this.totalMonedas[2]-=1;
            }
            while(cambio>=5 && this.totalMonedas[1]>0){
                retorno[1]+=1;
                cambio-=5;
                this.totalMonedas[1]-=1;
            }
             while(cambio>=1 && this.totalMonedas[0]>0){
                retorno[0]+=1;
                cambio-=1;
                this.totalMonedas[0]-=1;
            }
        }
        if(cambio>0){
            //vaciar arreglo, y devolver las monedas ya que no 
            //las vas a entregar pues no es posible formar el
            //cambio con las monedas actuales 
            this.sumarTotalMonedas(retorno);
            retorno[0]=0;
            retorno[1]=0;
            retorno[2]=0;
        }else{
            //reemplazar busca la entrada con id cambio y 
            //le cambia el dato por el arreglo que conseguimos
            
            reemplazarEnElMapeo(c,retorno);
        }
        return retorno;
    }

    private void restarTotalMonedas(int[] entregadas){
        int longitud = this.totalMonedas.length;
        for(int i=0; i<longitud; i++){
		    this.totalMonedas[i] = this.totalMonedas[i] - entregadas[i];
	    }
    }

    private void sumarTotalMonedas(int[] entregadas){
        int longitud = this.totalMonedas.length;
        cambioMaximo+=entregadas[2]*10+entregadas[1]*5+entregadas[0];
        for(int i=0; i<longitud; i++){
		    this.totalMonedas[i] = this.totalMonedas[i] + entregadas[i];
	    }
    }

    

    private void recursivo(int cambio, int[] retorno){
        if(cambio>0){
            int[] retorno2=mapeo.get(cambio);
            boolean verificaciones=false;
            if(retorno2!=null){
                verificaciones=verificarSiSirve(retorno2);
                if(verificaciones){
                    //caso base, si el mapeo tiene la solucion
                    System.out.println("Estaba en el mapeo");
                    restarTotalMonedas(retorno2);
                    for (int i = 0; i < retorno.length; i++) {
                        retorno[i] += retorno2[i];
                    }                    
                }
            }
            if(!verificaciones){
                if(cambio>=10&&this.totalMonedas[2]>0){
                    retorno[2]+=1;
                    cambio-=10;
                    this.totalMonedas[2]-=1;
                    recursivo(cambio, retorno);
                }else{
                    if(cambio>=5&&this.totalMonedas[1]>0){
                        retorno[1]+=1;
                        cambio-=5;
                        this.totalMonedas[1]-=1;
                        recursivo(cambio, retorno);
                    }else{
                        if(cambio>=1&&this.totalMonedas[0]>0){
                            retorno[0]+=1;
                            cambio-=1;
                            this.totalMonedas[0]-=1;
                            recursivo(cambio, retorno);
                        }else{
                            //vaciar arreglo, y devolver las monedas ya que no 
                            //las vas a entregar pues no es posible formar el
                            //cambio con las monedas actuales 
                            this.sumarTotalMonedas(retorno);
                            retorno[0]=0;
                            retorno[1]=0;
                            retorno[2]=0;
                        }
                    }
                }
            }
        }
        int c=retorno[0] + retorno[1]*5 + retorno[2]*10;
        reemplazarEnElMapeo(c,retorno);
    }
    private boolean verificarSiSirve(int[] arreglo){
        return this.totalMonedas[2] >= arreglo[2] && this.totalMonedas[1] >=arreglo [1] && this.totalMonedas[0]>=arreglo[0];
    }

    private void reemplazarEnElMapeo(int c,int[] monedas){
        if(mapeo.containsKey(c)){
            mapeo.replace(c, monedas);
        }else{
            mapeo.put(c, monedas);
        }
    }

    

    public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            long ini=System.nanoTime();
            ProblemaMoneda obj = new ProblemaMoneda();  // crear instancia para llamar metodo no estatico
            
            System.out.print("mapeo:"+obj.mapeo);
                System.out.print(", maxCambio:"+obj.cambioMaximo);
                int[] arr= obj.totalMonedas;
                System.out.println(", monedas:"+"| 10: "+arr[2]+" | 5: "+arr[1]+" | 1: "+arr[0]+"|");
                System.out.println("------------------------------------");
            
            while(obj.cambioMaximo>0){
                System.out.println("ingresar cambio:"); 
                int n=sc.nextInt();
                System.out.println("ingresar modo (recursivo=1, iterativo=0):"); 
                int opcion=sc.nextInt();
                
                obj.devolverCambio(n,opcion);
                System.out.print("mapeo:"+obj.mapeo.toString());
                System.out.print(", maxCambio:"+obj.cambioMaximo);
                arr= obj.totalMonedas;
                System.out.println(", monedas:"+"| 10: "+arr[2]+" | 5: "+arr[1]+" | 1: "+arr[0]+"|");
                System.out.println((System.nanoTime()-ini)/ 1_000_000_000.0 + " segundos");
                System.out.println("------------------------------------");
            }
            System.out.println("Ya no hay mas monedas en la maquina");
            
        }

}