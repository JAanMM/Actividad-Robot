class Robot {
    String nombre;
    Integer energia;
    Integer ataque;
    Integer reparaciones;

    Robot(String nombre, Integer energia, Integer ataque) {
        this.nombre = nombre;
        this.energia = energia;
        this.ataque = ataque;
        this.reparaciones = 2;
    }

    void atacar(Robot otro) {
        otro.energia = otro.energia - this.ataque;
        System.out.println(
            this.nombre + " atacó a " + otro.nombre +
            ", le hizo " + this.ataque + " de daño y lo dejó con " + otro.energia + " de energía");
    }

    void reparar() {
        if (this.reparaciones > 0) {
            this.energia = this.energia + 20;
            this.reparaciones = this.reparaciones - 1;
            System.out.println(
                this.nombre + " se reparó: +20 de energía. Ahora tiene " +
                this.energia + " (le quedan " + this.reparaciones + " reparaciones)");
       } else { 
            System.out.println(this.nombre + " ya no tiene reparaciones disponibles");
        }
    }

    void mostrarEstado() {
        System.out.println(
            this.nombre + " | Energía: " + this.energia +
            " | Ataque: " + this.ataque + " | Reparaciones: " + this.reparaciones);
    }

    boolean estaActivo() {
        return this.energia > 0;
    }
}
