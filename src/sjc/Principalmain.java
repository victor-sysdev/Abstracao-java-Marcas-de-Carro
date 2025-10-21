package sjc;
import sjc.CarrosMarcas;
import sjc.ford;
import sjc.chevrole;
import sjc.citroen;
import sjc.fiat;
import sjc.volkswagen;


public class Principalmain {
	
	
	public static void main(String[] args) {
		
		 ford carroFord = new ford("anda suavemente", "corre rápido", "freia com segurança", "usa gasolina", "transporta 5 pessoas");
	     chevrole carroChevrole = new chevrole("anda bem", "corre moderadamente", "freia firme", "usa etanol", "transporta 5 pessoas");
	     citroen carroCitroen = new citroen("anda confortável", "corre de forma estável", "freia suave", "usa diesel", "transporta 5 pessoas");
	     fiat carroFiat = new fiat("anda econômico", "corre leve", "freia rápido", "usa flex", "transporta 4 pessoas");
	     volkswagen carroVolkswagen = new volkswagen("anda firme", "corre muito rápido", "freia com precisão", "usa gasolina premium", "transporta 5 pessoas");
	       
	     	carroFord.exibir();
	        System.out.println();
	        carroChevrole.exibir();
	        System.out.println();
	        carroCitroen.exibir();
	        System.out.println();
	        carroFiat.exibir();
	        System.out.println();
	        carroVolkswagen.exibir();

		
	}

}
