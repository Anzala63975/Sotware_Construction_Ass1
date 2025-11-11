package FIG2;

public class Transport {
	private Engine engine;
	private Driver driver;
	Transport(EngineType engineType,Driver driver){
		this.engine=createEngine(engineType);	
		this.driver=driver;
	}
	public Engine getEngine() {
		return engine;
	}

	public Driver getDriver() {
		return driver;
	}
	
	public void deliver(String Destination,String Cargo) {
		driver.navigate(Destination);
		engine.move();
		System.out.println("\nDelievering"+" "+Cargo +" "+"to"+" "+Destination);
	}
	
	private Engine createEngine(EngineType eT) {
		if(eT == EngineType.Electrical)
			return new ElectricEngine();
		else if(eT == EngineType.Combustions)
			return new CombustionEngine();
		else
			return null;
	}

}
