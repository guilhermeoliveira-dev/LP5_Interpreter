package org.example.db.interpreter;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TableNameExpression implements Expression {

    @Override
    public void interpret(Context context) {
        Pattern pattern = Pattern.compile("(?i)INSERT\\s+INTO\\s+(\\w+)");
        Matcher matcher = pattern.matcher(context.getQuery());

        if (matcher.find()) {
            context.setTableName(matcher.group(1));
        }
    }
}