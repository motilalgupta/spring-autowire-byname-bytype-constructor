package org.cfs;

public class PetrolEngine implements Engine{
    public PetrolEngine(){
        System.out.println("Petrol Engine Called");
    }
    @Override
    public int start() {
        return 1;
    }
}
