package org.fedorahosted.freeotp.utils;

import java.security.KeyStoreException;

public final class KeyStoreError {
    private KeyStoreError() {
    }

    public static boolean isLockScreenRequired(Throwable throwable) {
        return throwable instanceof KeyStoreException;
    }
}
