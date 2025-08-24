package org.example;

// Nome: Augusto Lopes Lyra
// RM: 558209

public class Apdex {
    public double calcularApdex(double rs, double rto, double toa) {
        return (rs + (rto / 2)) / toa;
    }
}

