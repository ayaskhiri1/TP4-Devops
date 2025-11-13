/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eniso.hello_world.enumeration;

/**
 * Enumération des opérations mathématiques supportées.
 *
 * @author Houssem
 */
public enum MathematicalOperations {
    /** Opération d'addition. */
    ADDITION("Addition"),
    /** Opération de soustraction. */
    SUBTRACTION("Subtraction"),
    /** Opération de multiplication. */
    MULTIPLICATION("Multiplication"),
    /** Opération de division. */
    DIVISION("Division");

    /** Libellé de l'opération mathématique. */
    private String label;

    /**
     * Constructeur de l'énumération.
     *
     * @param operationLabel le libellé de l'opération mathématique
     */
    MathematicalOperations(final String operationLabel) {
        this.label = operationLabel;
    }

    /**
     * Retourne le libellé de l'opération mathématique.
     *
     * @return le libellé de l'opération
     */
    public String getLabel() {
        return label;
    }
}
