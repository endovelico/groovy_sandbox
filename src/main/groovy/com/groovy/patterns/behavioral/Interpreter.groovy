package com.groovy.patterns.behavioral

interface Expression {
    int interpret()
}

class NumberExpression implements Expression {

    private final int value

    NumberExpression(int value) {
        this.value = value
    }

    @Override
    int interpret() {
        value
    }
}

class AddExpression implements Expression {

    private final Expression left
    private final Expression right

    AddExpression(Expression left, Expression right) {
        this.left = left
        this.right = right
    }

    @Override
    int interpret() {
        left.interpret() + right.interpret()
    }
}

class SubtractExpression implements Expression {

    private final Expression left
    private final Expression right

    SubtractExpression(Expression left, Expression right) {
        this.left = left
        this.right = right
    }

    @Override
    int interpret() {
        left.interpret() - right.interpret()
    }
}

// Usage
Expression expression =
        new AddExpression(
                new NumberExpression(10),
                new SubtractExpression(
                        new NumberExpression(8),
                        new NumberExpression(3)
                )
        )

println expression.interpret()
