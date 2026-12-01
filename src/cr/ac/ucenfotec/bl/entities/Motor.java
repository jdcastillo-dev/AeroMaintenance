package cr.ac.ucenfotec.bl.entities;

public class Motor {

        // Atributos
        private String numeroSerie;
        private String fabricante;
        private String modelo;
        private double horasVuelo;
        private String estado;

        // Metodos
        // Constructor
        public Motor(String numeroSerie, String fabricante,
                     String modelo, double horasVuelo) {

            if (numeroSerie == null || numeroSerie.isBlank()) {
                throw new IllegalArgumentException(
                        "El número de serie no puede estar vacío.");
            }

            if (fabricante == null || fabricante.isBlank()) {
                throw new IllegalArgumentException(
                        "El fabricante no puede estar vacío.");
            }

            if (modelo == null || modelo.isBlank()) {
                throw new IllegalArgumentException(
                        "El modelo no puede estar vacío.");
            }

            this.numeroSerie = numeroSerie;
            this.fabricante = fabricante;
            this.modelo = modelo;
            setHorasVuelo(horasVuelo);
            this.estado = "Operativo";
        }

        // Getters
        public String getNumeroSerie() {
            return numeroSerie;
        }

        public String getFabricante() {
            return fabricante;
        }

        public String getModelo() {
            return modelo;
        }

        public double getHorasVuelo() {
            return horasVuelo;
        }

        public String getEstado() {
            return estado;
        }

        // Setters
        public void setHorasVuelo(double horasVuelo) {

            if (!Double.isFinite(horasVuelo) || horasVuelo < 0) {
                throw new IllegalArgumentException(
                        "Las horas de vuelo deben ser finitas y no negativas.");
            }

            this.horasVuelo = horasVuelo;
        }

    public void setEstado(String estado) {

        if (estado == null || estado.isBlank()) {
            throw new IllegalArgumentException(
                    "El estado del motor no puede estar vacío.");
        }

        if (!estado.equalsIgnoreCase("Operativo") &&
                !estado.equalsIgnoreCase("En mantenimiento") &&
                !estado.equalsIgnoreCase("Fuera de servicio")) {

            throw new IllegalArgumentException(
                    "El estado del motor no es válido.");
        }

        this.estado = estado;
    }

        // toString
        @Override
        public String toString() {
            return "Numero de serie: " + numeroSerie +
                    "\nFabricante: " + fabricante +
                    "\nModelo: " + modelo +
                    "\nHoras de vuelo: " + horasVuelo +
                    "\nEstado: " + estado;
        }
    }