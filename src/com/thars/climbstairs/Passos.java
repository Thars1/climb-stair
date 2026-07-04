package com.thars.climbstairs;

public class Passos {
    //Constructo da classe passos
    public Passos(int n){

        System.out.println("A possibilidade de passos em que pode subir a escada usando 1 ou 2 degraus é "+possibilidadePassos(n));

    }
    public int possibilidadePassos(int n){
            if (n<2 || n==2){
                return n;
            }
            return possibilidadePassos(n-1)+possibilidadePassos(n-2);
    }
}
