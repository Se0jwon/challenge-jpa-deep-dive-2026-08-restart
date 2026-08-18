package co.dingcodingco.challenge;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class QuerydslGenerationTest {
    @Test
    void generatesQTypeForJpaEntity() {
        QTodo todo = QTodo.todo;

        assertThat(todo.title.getMetadata().getName()).isEqualTo("title");
    }
}
