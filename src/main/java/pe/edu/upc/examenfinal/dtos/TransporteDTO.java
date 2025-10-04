package pe.edu.upc.examenfinal.dtos;

public class TransporteDTO {
    private String tipo;
    private String empresa;
    private Double precio;
    private Long paqueteTuristicoId;
    private Long reservaId;

    // Getters y Setters
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getEmpresa() { return empresa; }
    public void setEmpresa(String empresa) { this.empresa = empresa; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public Long getPaqueteTuristicoId() { return paqueteTuristicoId; }
    public void setPaqueteTuristicoId(Long paqueteTuristicoId) { this.paqueteTuristicoId = paqueteTuristicoId; }

    public Long getReservaId() { return reservaId; }
    public void setReservaId(Long reservaId) { this.reservaId = reservaId; }
}