import org.example.TodoList;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
public class TodoListTest {

    @Test
    void addAndList() {
        TodoList t = new TodoList();
        t.add(" task1 ");
        assertEquals(1, t.size());
        assertEquals("task1", t.getAll().getFirst());
    }

    @Test
    void remove() {
        TodoList t = new TodoList();
        t.add("a");
        t.add("b");
        assertTrue(t.remove(0));
        assertEquals(1, t.size());
        assertFalse(t.remove(10));
    }

    @Test
    void addEmptyIgnored() {
        TodoList t = new TodoList();
        t.add(" ");
        assertEquals(0, t.size());
    }

    @Test
    void clearEmptyList() {
        TodoList t = new TodoList();
        assertFalse(t.clear());
    }

    @Test
    void doneNonexistentTask() {
        TodoList t = new TodoList();
        t.add("test task");
        assertFalse(t.done(1));
    }

    @Test
    void searchNonexistentWord() {
        TodoList t = new TodoList();
        t.add("do something");
        t.add("to sleep");

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));
            t.search("xyz");
        } finally {
            System.setOut(originalOut);
        }

        assertEquals("No matches found" + System.lineSeparator(), output.toString());
    }

}
