package org.example;

public class Apdex {
    //Rafael Romanini de Oliveira
    //RM: 554637

    public float calcularApdex(float satisfatorio, float toleravel, float amostras){
        return (satisfatorio + (toleravel)/2)/amostras;
    }
}