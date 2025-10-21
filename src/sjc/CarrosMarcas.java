package sjc;

public abstract class  CarrosMarcas {
	
	protected String andar;
	protected String correr;
	protected String parar;
	protected String abasterce;
	protected String transporta;
	
	public CarrosMarcas(String andar,String correr,String parar,String abasterce,String transporta) {
		
		this.andar = andar;
		this.correr = correr;
		this.parar = parar;
		this.abasterce = abasterce;
		this.transporta = transporta;
		
		

	}
	
	
	public abstract String TipodeCarro();
	
	
	public String name() {
		
		return TipodeCarro();
		
	}
	
	public String getAndar(){
		
		return andar;
		
	}
	
	public String getCorer(){
		
		return correr;
		
	}
	public String getParar(){
	
	return parar;
	
}
	
	public String getAbasterce() {
		
		return abasterce;
		
	}
	
	public String getTransporta() {
		
		return transporta;
		
	}
	
	public void exibir() {
		
		System.out.println("Tipo de carro" + name());
		System.out.println("O carro ele: " + andar);
		System.out.println("O carro ele: " + correr);
		System.out.println("O carro ele: " + parar);
		System.out.println("O carro ele: " + abasterce);
		System.out.println("O carro ele: " + transporta);
		
		
	}

	
}
