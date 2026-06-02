package org.example.db.interpreter;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class ColumnsExpression implements Expression {

    @Override
    public void interpret(Context context) {
        Pattern pattern = Pattern.compile("(?i)\\((.*?)\\)\\s*(?i)VALUES");
        Matcher matcher = pattern.matcher(context.getQuery());

        if (matcher.find()) {
            String colsString = matcher.group(1);
            List<String> cols = Arrays.stream(colsString.split(","))
                    .map(String::trim)
                    .collect(Collectors.toList());
            context.setColumns(cols);
        }
    }
}