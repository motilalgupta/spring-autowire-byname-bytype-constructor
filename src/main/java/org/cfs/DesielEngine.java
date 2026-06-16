package org.cfs;

public class DesielEngine implements Engine{
    public DesielEngine(){
        System.out.println("Desiel Engine Called");
    }
    @Override
    public int start() {
        return 1;
    }
}
