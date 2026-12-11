package nl.ramsolutions.sw.magik.jaranalyzer;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.file.Path;
import java.util.EnumSet;
import org.junit.jupiter.api.Test;

/** Tests for {@link MethodDefinition}. */
class MethodDefinitionTest {

  @Test
  void testGetFlagsDoesNotExposeFlags() {
    final MethodDefinition methodDefinition =
        new MethodDefinition(
            Path.of("source.magik"),
            "java_type",
            "java_method",
            "exemplar",
            "method()",
            EnumSet.noneOf(MethodDefinition.Flag.class));

    methodDefinition.getFlags().add(MethodDefinition.Flag.ABSTRACT);

    assertThat(methodDefinition.isFlagSet(MethodDefinition.Flag.ABSTRACT)).isFalse();
  }
}
