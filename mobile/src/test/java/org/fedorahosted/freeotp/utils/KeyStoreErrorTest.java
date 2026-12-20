package org.fedorahosted.freeotp.utils;

import org.junit.Test;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class KeyStoreErrorTest {
    @Test
    public void keyStoreExceptionRequiresLockScreen() {
        assertTrue(KeyStoreError.isLockScreenRequired(new KeyStoreException("keystore")));
    }

    @Test
    public void keyStoreExceptionSubclassRequiresLockScreen() {
        assertTrue(KeyStoreError.isLockScreenRequired(new KeyStoreException("keystore") {
        }));
    }

    @Test
    public void otherGeneralSecurityExceptionUsesGenericError() {
        assertFalse(KeyStoreError.isLockScreenRequired(new GeneralSecurityException("other")));
    }

    @Test
    public void ioExceptionUsesGenericError() {
        assertFalse(KeyStoreError.isLockScreenRequired(new IOException("io")));
    }
}
