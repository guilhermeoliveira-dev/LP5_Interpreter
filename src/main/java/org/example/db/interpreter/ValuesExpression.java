package org.example.db.interpreter;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class ValuesExpression implements Expression {

    @Override
    public void interpret(Context context) {
        Pattern pattern = Pattern.compile("(?i)VALUES\\s*\\((.*?)\\)\\s*;");
        Matcher matcher = pattern.matcher(context.getQuery());

        if (matcher.find()) {
            String valsString = matcher.group(1);
            List<String> vals = Arrays.stream(valsString.split(","))
                    .map(String::trim)
                    .map(v -> v.replaceAll("^'|'$", ""))
                    .collect(Collectors.toList());
            context.setValues(vals);
        }
    }
}