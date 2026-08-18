public void main() {
    BichinhoVirtual bichinho = new BichinhoVirtual("kaua", 80, 95, "");

    IO.println("Nome: " + bichinho.getNome());

    IO.print("Fome: ");
    bichinho.exibirStatusFome();

    IO.print("Energia: ");
    bichinho.exibirStatusEnergia();

    IO.println("Humor: " + bichinho.getHumor());
}
