package Pr625;

public class Calculadora {
    /** First number used for operations. */
    private double primerNumero;
    /** Second number used for operations. */
    private double segundoNumero;

    public Calculadora(double primerNumero, double segundoNumero) {
        this.primerNumero = primerNumero;
        this.segundoNumero = segundoNumero;
    }

    /**
     * Sets the first number.
     *
     * @param primerNumero the value to assign as the first number
     */

    // primer numero
    public void setPrimerNumero(double primerNumero) {
        this.primerNumero = primerNumero;
    }

    /**
     * Returns the first number.
     *
     * @return the current value of the first number
     */
    public double getPrimerNumero() {
        return primerNumero;
    }

    /**
     * Sets the second number.
     *
     * @param segundoNumero the value to assign as the second number
     */
    // segundo numero
    public void setSegundoNumero(double segundoNumero) {
        this.segundoNumero = segundoNumero;
    }

    /**
     * Returns the second number.
     *
     * @return the current value of the second number
     */
    public double getSegundoNumero() {
        return segundoNumero;
    }

    /**
     * Calculates and returns the result of adding the two numbers.
     *
     * @return the result of the addition
     */
    // suma
    public double getResultadoSuma() {
        double resultado = primerNumero + segundoNumero;
        return resultado;
    }

    /**
     * Calculates and returns the result of subtracting
     * the second number from the first number.
     *
     * @return the result of the subtraction
     */
    // resta
    public double getResultadoResta() {
        double resultado = primerNumero - segundoNumero;
        return resultado;
    }

    /**
     * Calculates and returns the result of multiplying
     * the two stored numbers.
     *
     * @return the result of the multiplication
     */
    // multiplicacion
    public double getMultiplicacionResult() {
        double resultado = primerNumero * segundoNumero;
        return resultado;
    }

    /**
     * Calculates and returns the result of dividing the first number
     * by the second number.
     * <p>
     * If the second number is zero, the method returns 0 to avoid
     * a division-by-zero error.
     * </p>
     *
     * @return the result of the division, or 0 if dividing by zero
     */
    // division
    public double getDivisionResult() {
        double resultado;
        if (segundoNumero == 0) {
            return resultado = 0; // Avoid division by zero
        } else {
            resultado = primerNumero / segundoNumero;
            return resultado;
        }

    }
}