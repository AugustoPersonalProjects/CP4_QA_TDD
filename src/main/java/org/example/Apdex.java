package org.example;

// Nome: Augusto Lopes Lyra
// RM: 558209

public class Apdex {
    public double calcularApdex(double s, double to, double ta) {
        return (s + (to / 2)) / ta;
    }
}

