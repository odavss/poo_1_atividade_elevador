Elevador.java
public class Elevador {
    private int andarAtual;
    private int totalAndares;
    private boolean portaAberta;

    public Elevador(int totalAndares) {
        this.totalAndares = totalAndares;
        this.andarAtual = 0; // Térreo
        this.portaAberta = true; // Começa com a porta aberta
    }

    public void subir() {
        if (portaAberta) {
            System.out.println("Erro: Não é possível subir com a porta aberta.");
            return;
        }
        if (andarAtual < totalAndares) {
            andarAtual++;
            System.out.println("Subindo... Andar atual: " + andarAtual);
        } else {
            System.out.println("Erro: Já está no último andar.");
        }
    }

    public void descer() {
        if (portaAberta) {
            System.out.println("Erro: Não é possível descer com a porta aberta.");
            return;
        }
        if (andarAtual > 0) {
            andarAtual--;
            System.out.println("Descendo... Andar atual: " + andarAtual);
        } else {
            System.out.println("Erro: Já está no térreo.");
        }
    }

    public void abrirPorta() {
        if (!portaAberta) {
            portaAberta = true;
            System.out.println("Porta aberta.");
        } else {
            System.out.println("A porta já está aberta.");
        }
    }

    public void fecharPorta() {
        if (portaAberta) {
            portaAberta = false;
            System.out.println("Porta fechada.");
        } else {
            System.out.println("A porta já está fechada.");
        }
    }

    public boolean isPortaAberta() {
        return portaAberta;
    }

    public int getAndarAtual() {
        return andarAtual;
    }

    public String getStatusPorta() {
        return portaAberta ? "Aberta" : "Fechada";
    }

    public void mostrarStatus() {
        System.out.println("\n--- Status do Elevador ---");
        System.out.println("Andar Atual: " + andarAtual);
        System.out.println("Porta: " + getStatusPorta());
        System.out.println("------------------------");
    }
}