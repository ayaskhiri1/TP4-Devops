/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eniso.hello_world.service;

import com.eniso.hello_world.enumeration.MathematicalOperations;

/**
 * Service class for performing basic mathematical operations.
 *
 * @author Houssem
 */
public final class CalculatorService {

    /**
     * Example field with proper access modifiers.
     */
    private int x;

    /**
     * Performs addition of two numbers.
     *
     * @param a the first operand
     * @param b the second operand
     * @return the result of addition as a string
     */
    public String addition(final float a, final float b) {
        return Float.toString(a + b);
    }

    /**
     * Performs subtraction of two numbers.
     *
     * @param a the first operand
     * @param b the second operand
     * @return the result of subtraction as a string
     */
    public String subtraction(final float a, final float b) {
        return Float.toString(a - b);
    }

    /**
     * Performs multiplication of two numbers.
     *
     * @param a the first operand
     * @param b the second operand
     * @return the result of multiplication as a string
     */
    public String multiplication(final float a, final float b) {
        return Float.toString(a * b);
    }

    /**
     * Performs division of two numbers.
     *
     * @param a the dividend
     * @param b the divisor
     * @return the result of division as a string
     * @throws ArithmeticException if division by zero is attempted
     */
    public String division(final float a, final float b) {
        if (b == 0) {
            throw new ArithmeticException("Division par zéro");
        }
        return Float.toString(a / b);
    }

    /**
     * Calculates the result based on the specified mathematical operation.
     *
     * @param a the first operand
     * @param b the second operand
     * @param operation the mathematical operation to perform
     * @return the result as a string or an error message
     */
    public String result(final float a, final float b,
                         final MathematicalOperations operation) {
        try {
            if (operation.equals(MathematicalOperations.ADDITION)) {
                return addition(a, b);
            } else if (operation.equals(
                    MathematicalOperations.SUBTRACTION)) {
                return subtraction(a, b);
            } else if (operation.equals(
                    MathematicalOperations.MULTIPLICATION)) {
                return multiplication(a, b);
            } else if (operation.equals(
                    MathematicalOperations.DIVISION)) {
                return division(a, b);
            }
        } catch (ArithmeticException e) {
            return "ERROR: Division par zéro";
        } catch (Exception e) {
            return "ERROR OPERATOR";
        }
        return "ERROR OPERATOR";
    }

    /**
     * Gets the value of x.
     *
     * @return the value of x
     */
    public int getX() {
        return x;
    }

    /**
     * Sets the value of x.
     *
     * @param newX the new value for x
     */
    public void setX(final int newX) {
        this.x = newX;
    }
}



