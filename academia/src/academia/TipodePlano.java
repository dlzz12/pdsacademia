package academia;

public enum TipodePlano {
	Básico(80.0), intermediário(120.0), Premium(180.0);
	
	private Double Valor;

	private TipodePlano(Double Valor) {
		this.Valor = Valor;
	}

	public Double getValor() {
		return Valor;
	}	
}
