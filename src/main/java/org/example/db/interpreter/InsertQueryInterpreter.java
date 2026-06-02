package org.example.db.interpreter;

import java.util.ArrayList;
import java.util.List;

public class InsertQueryInterpreter implements Expression {

    private final List<Expression> syntaxTree;

    public InsertQueryInterpreter() {
        syntaxTree = new ArrayList<>();
        syntaxTree.add(new TableNameExpression());
        syntaxTree.add(new ColumnsExpression());
        syntaxTree.add(new ValuesExpression());
    }

    @Override
    public void interpret(Context context) {
        for (Expression expression : syntaxTree) {
            expression.interpret(context);
        }
    }
}