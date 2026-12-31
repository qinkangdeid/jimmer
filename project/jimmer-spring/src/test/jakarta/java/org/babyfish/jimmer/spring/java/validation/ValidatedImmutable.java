package org.babyfish.jimmer.spring.java.validation;

import jakarta.validation.constraints.NotBlank;
import org.babyfish.jimmer.Immutable;

@Immutable
public interface ValidatedImmutable {

    @NotBlank
    String getName();
}
