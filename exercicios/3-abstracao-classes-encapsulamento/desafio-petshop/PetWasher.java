public class PetWasher {

    private boolean clean;
    private int water;
    private int shampoo;
    private Pet pet;

    public PetWasher() {
        this.clean = true;
        this.water = 30;
        this.shampoo = 10;
    }

    public void takeAShower() {
        if(this.pet == null) {
            System.out.printf("Coloque o pet na máquina para iniciar o banho\n");
            return;
        }

        if(this.water < 0 || this.shampoo < 0) {
            System.out.printf("A máquina está sem recursos, abasteça e tente novamente\n");
            return;
        }

        this.water -= 10;
        this.shampoo -= 2;
        pet.setClean(true);
        System.out.printf("O pet %s foi limpo\n", pet.getName());
    }

    public void addWater() {
        if(water == 30) {
            System.out.printf("A capacidade máxima de água já foi atingida!\n");
            return;
        }

        water += 2;
    }

    public void addShampoo() {
        if(shampoo == 10) {
            System.out.printf("A capacidade máxima de shampoo já foi atingida!\n");
            return;
        }

        shampoo += 2;
    }

    public int getWater() {
        return water;
    }

    public int getShampoo() {
        return shampoo;
    }

    public boolean hasPet() {
        return pet != null;
    }

    public void setPet(Pet pet) {
        if(!this.clean) {
            System.out.printf("A máquina está suja. Faça a limpeza antes de usar\n");
            return;
        }

        if(hasPet()) {
            System.out.printf("O pet %s está na máquina para a limpeza\n", pet.getName());
            return;
        }

        this.pet = pet;
    }

    public void removePet() {
        this.clean = this.pet.isClean();
        System.out.printf("O pet %s está limpo", pet.getName());
        this.pet = null;
    }

    public void wash() {
        this.water -= 10;
        this.shampoo -= 2;
        this.clean = true;
        System.out.printf("A máquina foi limpa\n");
    }
}
