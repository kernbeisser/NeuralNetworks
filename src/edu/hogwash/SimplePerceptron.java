package edu.hogwash;

public class SimplePerceptron {

    private double x[];
    private double w[];
    private double b;
    private double z;

    public SimplePerceptron(){
        this.x = new double[]{1.0, 0.0};
        this.w = new double[]{0.5, 0.5};
        this.b = 0.5;
        this.z = 0.0;
    }


    public double neuralWork(){
        calculateWightedSum();
        return activate();
    }

    private double activate(){
        return this.z > 1.0 ? 1.0 : 0.0;
    }

    private void calculateWightedSum(){

        for (int i = 0; i < x.length; i++) {
            this.z += x[i] * w[i];

            this.z += this.b;
        }
    }
}
