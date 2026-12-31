package org.babyfish.jimmer.spring.validation;

import jakarta.validation.Configuration;
import jakarta.validation.Path;
import jakarta.validation.TraversableResolver;
import org.babyfish.jimmer.DraftObjects;
import org.babyfish.jimmer.spring.java.validation.ValidatedImmutable;
import org.babyfish.jimmer.spring.java.validation.ValidatedImmutableDraft;
import org.babyfish.jimmer.spring.java.validation.ValidatedImmutableProps;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

public class JimmerValidationTest {

    @Test
    public void testJakartaValidation() {
        Configuration<?> configuration = Mockito.mock(Configuration.class);
        TraversableResolver delegate = Mockito.mock(TraversableResolver.class);
        Path.Node property = Mockito.mock(Path.Node.class);
        Mockito.when(configuration.getDefaultTraversableResolver()).thenReturn(delegate);
        Mockito.when(property.getName()).thenReturn("name");

        JimmerJakartaTraversableResolver jimmerResolver = new JimmerJakartaTraversableResolver();
        Assertions.assertFalse(jimmerResolver.isReachable(unloadedImmutable(), property, null, null, null));
        Assertions.assertTrue(jimmerResolver.isReachable(loadedImmutable(), property, null, null, null));

        JimmerValidationBeanPostProcessor.initialize(configuration);

        ArgumentCaptor<TraversableResolver> captor =
                ArgumentCaptor.forClass(TraversableResolver.class);
        Mockito.verify(configuration).traversableResolver(captor.capture());
        TraversableResolver resolver = captor.getValue();

        Assertions.assertFalse(resolver.isReachable(unloadedImmutable(), property, null, null, null));
        Mockito.verifyNoInteractions(delegate);

        Mockito.when(delegate.isReachable(Mockito.any(), Mockito.eq(property), Mockito.isNull(), Mockito.isNull(), Mockito.isNull()))
                .thenReturn(true);
        Mockito.when(delegate.isCascadable(Mockito.any(), Mockito.eq(property), Mockito.isNull(), Mockito.isNull(), Mockito.isNull()))
                .thenReturn(true);
        ValidatedImmutable immutable = loadedImmutable();
        Assertions.assertTrue(resolver.isReachable(immutable, property, null, null, null));
        Assertions.assertTrue(resolver.isCascadable(immutable, property, null, null, null));
    }

    private static ValidatedImmutable loadedImmutable() {
        return ValidatedImmutableDraft.$.produce(draft -> draft.setName("Jimmer"));
    }

    private static ValidatedImmutable unloadedImmutable() {
        return ValidatedImmutableDraft.$.produce(draft -> {
            draft.setName("Jimmer");
            DraftObjects.unload(draft, ValidatedImmutableProps.NAME);
        });
    }
}
