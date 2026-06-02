package org.example.db.interpreter;

import org.example.db.QueryResultDTO;

import java.util.List;
import java.util.UUID;

public class Context {

    private final String query;
    private String tableName;
    private List<String> columns;
    private List<String> values;
    private final QueryResultDTO resultDTO;

    public Context(String query) {
        this.query = query;
        this.resultDTO = new QueryResultDTO();
    }

    public String getQuery() {
        return query;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public void setColumns(List<String> columns) {
        this.columns = columns;
    }

    public void setValues(List<String> values) {
        this.values = values;
    }

    public String getTableName() {
        return tableName;
    }

    public List<String> getColumns() {
        return columns;
    }

    public List<String> getValues() {
        return values;
    }

    public QueryResultDTO execute() {

        if (tableName != null && columns != null && values != null && columns.size() == values.size()) {
            resultDTO.setSuccess(true);
            resultDTO.setRowsAffected(1);
            resultDTO.setGeneratedIds(List.of(UUID.randomUUID().toString()));
        } else {
            resultDTO.setSuccess(false);
            resultDTO.setRowsAffected(0);
        }
        return resultDTO;
    }
}