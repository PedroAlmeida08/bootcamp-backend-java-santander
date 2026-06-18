public class PetMachine {


    private static final int MAX_WATER = 30;
    private static final int MAX_SHAMPOO = 10;
    private static final int ADD_LITER = 2;

    private boolean clean;
    private int water;
    private int shampoo;
    private Pet pet;

    public PetMachine() {
        this.clean = true;
        this.water = MAX_WATER;
        this.shampoo = MAX_SHAMPOO;
    }

    public boolean isClean() {
        return clean;
    }

    public void setClean(boolean clean) {
        this.clean = clean;
    }

    public int getWater() {
        return water;
    }

    public void setWater(int water) {
        this.water = water;
    }

    public int getShampoo() {
        return shampoo;
    }

    public void setShampoo(int shampoo) {
        this.shampoo = shampoo;
    }

    public Pet getPet() {
        return pet;
    }

    public boolean hasPet() {
        return pet != null;
    }

    public boolean setPet(Pet pet) {
        // A máquina não pode aceitar um pet se estiver suja
        if (!this.clean) {
            System.out.println("Limpe a máquina antes de usá-la!");
            return false;
        }

        // A máquina deve permitir apenas um Pet por vez
        if (hasPet()) {
            System.out.println("O pet " + this.pet.getName() + " já está na máquina!");
            return false;
        }

        this.pet = pet;
        return true;
    }

    public void showerPet(){
        if(this.pet == null) {
            System.out.println("Coloque o pet na máquina para iniciar o banho!");
            return;
        }

        // A máquina deve ter pelo menos 10L de água e 2L de shampoo
        if (this.water >= 10 && this.shampoo >= 2) {
            this.water -= 10;
            this.shampoo -= 2;
            pet.setClean(true);
            System.out.println("Pet " + pet.getName() + " está limpo!");
        } else if (this.water < 10 && this.shampoo < 2) {
            System.out.println("Necessário abastecer a máquina com água e shampoo!");
        } else if (this.water < 10) {
            System.out.println("Necessário abastecer a máquina com água!");
        } else {
            System.out.println("Necessário abastecer a máquina com shampoo!");
        }

    }

    public void fillWater(){
        if((this.water + ADD_LITER) <= MAX_WATER){
            this.water += ADD_LITER;
            System.out.println("Água abastecida! Nível atual: " + this.water + "L");
        } else {
            System.out.println("A máquina já está cheia de água!");
        }
    }

    public void fillShampoo(){
        if((this.shampoo + ADD_LITER) <= MAX_SHAMPOO){
            this.shampoo += ADD_LITER;
            System.out.println("Shampoo abastecido! Nível atual: " + this.shampoo + "L");
        } else {
            System.out.println("A máquina já está cheia de shampoo!");
        }
    }

    public void removePet(){
        if (this.pet == null) {
            System.out.println("Não há pet na máquina!");
            return;
        }

        updateMachineCleanStateAfterUse();
        System.out.println("O pet " + this.pet.getName() + " saiu da máquina!");
        this.pet = null;
    }

    private void updateMachineCleanStateAfterUse() {
        this.clean = this.pet.isClean();
    }
}
