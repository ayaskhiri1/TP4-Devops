/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eniso.hello_world.presentation;

import com.eniso.hello_world.enumeration.MathematicalOperations;
import com.eniso.hello_world.service.CalculatorService;
import javax.faces.bean.ManagedBean;

/**
 * Calculator Controller for handling calculator operations.
 *
 * @author Houssem
 */
@ManagedBean
public final class CalculatorCtrl {
    /**
     * Model instance for storing calculator data.
     */
    private final Model model = new Model();
    /**
     * Service instance for performing calculations.
     */
    private final CalculatorService service = new CalculatorService();
    /**
     * Gets the model.
     *
     * @return the model instance
     */
    public Model getModel() {
        return model;
    }
    /**
     * Calculates and sets the result based on the current model values.
     */
    public void calculateResult() {
        final int firstNumber = getModel().getA();
        final int secondNumber = getModel().getB();
        final MathematicalOperations operation = getModel().getOperator();
        final String calculationResult = service.result(
                firstNumber, secondNumber, operation);
        getModel().setResult(calculationResult);
    }
    /**
     * Gets all available mathematical operations.
     *
     * @return array of mathematical operations
     */
    public MathematicalOperations[] getOperations() {
        return MathematicalOperations.values();
    }
    /**
     * Model class for storing calculator data.
     */
    public static final class Model {
        /**
         * First number for calculation.
         */
        private int a;
        /**
         * Second number for calculation.
         */
        private int b;

        /**
         * Mathematical operation to perform.
         */
        private MathematicalOperations operator;
        /**
         * Result of the calculation.
         */
        private String result;
        /**
         * Gets the mathematical operator.
         *
         * @return the operator
         */
        public MathematicalOperations getOperator() {
            return operator;
        }
        /**
         * Sets the mathematical operator.
         *
         * @param newOperator the operator to set
         */
        public void setOperator(final MathematicalOperations newOperator) {
            this.operator = newOperator;
        }
        /**
         * Gets the first number.
         *
         * @return the first number
         */
        public int getA() {
            return a;
        }
        /**
         * Sets the first number.
         *
         * @param newA the first number to set
         */
        public void setA(final int newA) {
            this.a = newA;
        }
        /**
         * Gets the second number.
         *
         * @return the second number
         */
        public int getB() {
            return b;
        }
        /**
         * Sets the second number.
         *
         * @param newB the second number to set
         */
        public void setB(final int newB) {
            this.b = newB;
        }
        /**
         * Gets the calculation result.
         *
         * @return the result
         */
        public String getResult() {
            return result;
        }
        /**
         * Sets the calculation result.
         *
         * @param newResult the result to set
         */
        public void setResult(final String newResult) {
            this.result = newResult;
        }
    }
}
