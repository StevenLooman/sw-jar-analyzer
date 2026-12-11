package nl.ramsolutions.sw.magik.jaranalyzer;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.file.Path;
import org.junit.jupiter.api.Test;

/** Tests for {@link ProcDefinition}. */
class ProcDefinitionTest {

  @Test
  void testNullProcNameIsAnonymous() {
    final ProcDefinition procDefinition =
        new ProcDefinition(Path.of("source.magik"), "java_type", "java_method", null);

    assertThat(procDefinition.getProcName()).isEqualTo("__anonymous_proc__");
  }
}
