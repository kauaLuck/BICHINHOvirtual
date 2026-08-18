
public class BichinhoVirtual {
    private String nome;
    private int fome;
    private int energia;
    private String humor;

    public BichinhoVirtual(String nome, int fome, int energia, String humor) {
        this.nome = nome;
        setFome(fome);       // Usando o setter para validar na criação
        setEnergia(energia); // Usando o setter para validar na criação
        this.humor = humor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getFome() {
        return fome;
    }

    public void setFome(int fome) {
        if (fome < 0 || fome > 100) {
            IO.println("Erro, tente de novo!");
        } else {
            this.fome = fome;
        }
    }


    public void exibirStatusFome() {
        if (fome >= 75) {
            IO.println("Saciado");
        } else if (fome >= 25) {
            IO.println("Leve fome");
        } else {
            IO.println("Com fome");
        }
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        if (energia < 0 || energia > 100) {
            IO.println("Erro, tente de novo!");
        } else {
            this.energia = energia;
        }
    }

   
    public void exibirStatusEnergia() {
        if (energia >= 90) {
            IO.println("Totalmente pilhado");
        } else if (energia >= 50) {
            IO.println("Média energia");
        } else {
            IO.println("Esgotado");
        }
    }

    public String getHumor() {
        int res = (fome + energia) / 2;

        if (res >= 70) {
            humor = "Feliz";
        } else if (res >= 40) {
            humor = "Tédio";
        } else {
            humor = "Triste";
        }
        return humor;
    }
}


