package org.example.db.interpreter;

import org.example.db.QueryResultDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InterpreterPatternTest {

    private InsertQueryInterpreter interpreter;

    @BeforeEach
    void setUp() {
        interpreter = new InsertQueryInterpreter();
    }

    @Test
    void givenValidInsertQuery_whenInterpreted_thenContextPopulatesAndReturnsSuccessDto() {
        String query = "INSERT INTO users (name, age, status) VALUES ('John', 30, 'ACTIVE');";
        Context context = new Context(query);

        interpreter.interpret(context);
        QueryResultDTO result = context.execute();

        assertEquals("users", context.getTableName());
        assertEquals(3, context.getColumns().size());
        assertEquals("age", context.getColumns().get(1));
        assertEquals(3, context.getValues().size());
        assertEquals("John", context.getValues().get(0));

        assertTrue(result.isSuccess());
        assertEquals(1, result.getRowsAffected());
        assertEquals(1, result.getGeneratedIds().size());
    }

    @Test
    void givenMismatchColumnsAndValues_whenInterpreted_thenExecuteReturnsFailureDto() {
        String query = "INSERT INTO products (id, name) VALUES (101);";
        Context context = new Context(query);

        interpreter.interpret(context);
        QueryResultDTO result = context.execute();

        assertFalse(result.isSuccess());
        assertEquals(0, result.getRowsAffected());
    }
}