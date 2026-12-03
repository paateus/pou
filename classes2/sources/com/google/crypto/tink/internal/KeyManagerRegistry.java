package com.google.crypto.tink.internal;

import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class KeyManagerRegistry {
    public static final Logger c = Logger.getLogger(KeyManagerRegistry.class.getName());
    public static final KeyManagerRegistry d = new KeyManagerRegistry();
    public ConcurrentMap a = new ConcurrentHashMap();
    public ConcurrentMap b = new ConcurrentHashMap();

    public static KeyManagerRegistry d() {
        return d;
    }

    public KeyManager a(String str, Class cls) throws GeneralSecurityException {
        KeyManager keyManagerB = b(str);
        if (keyManagerB.a().equals(cls)) {
            return keyManagerB;
        }
        StringBuilder sb = new StringBuilder("Primitive type ");
        sb.append(cls.getName());
        sb.append(" not supported by key manager of type ");
        sb.append(keyManagerB.getClass());
        Class clsA = keyManagerB.a();
        sb.append(", which only supports: ");
        sb.append(clsA);
        throw new GeneralSecurityException(sb.toString());
    }

    public final synchronized KeyManager b(String str) {
        if (!this.a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str + ", see https://developers.google.com/tink/faq/registration_errors");
        }
        return (KeyManager) this.a.get(str);
    }

    public KeyManager c(String str) {
        return b(str);
    }

    public final synchronized void e(KeyManager keyManager, boolean z, boolean z2) {
        try {
            String strC = keyManager.c();
            if (z2 && this.b.containsKey(strC) && !((Boolean) this.b.get(strC)).booleanValue()) {
                throw new GeneralSecurityException("New keys are already disallowed for key type " + strC);
            }
            KeyManager keyManager2 = (KeyManager) this.a.get(strC);
            if (keyManager2 != null && !keyManager2.getClass().equals(keyManager.getClass())) {
                c.warning("Attempted overwrite of a registered key manager for key type " + strC);
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", strC, keyManager2.getClass().getName(), keyManager.getClass().getName()));
            }
            ConcurrentMap concurrentMap = this.a;
            if (z) {
                concurrentMap.put(strC, keyManager);
            } else {
                concurrentMap.putIfAbsent(strC, keyManager);
            }
            this.b.put(strC, Boolean.valueOf(z2));
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean f(String str) {
        return ((Boolean) this.b.get(str)).booleanValue();
    }

    public synchronized void g(KeyManager keyManager, boolean z) {
        h(keyManager, TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS, z);
    }

    public synchronized void h(KeyManager keyManager, TinkFipsUtil.AlgorithmFipsCompatibility algorithmFipsCompatibility, boolean z) {
        if (!algorithmFipsCompatibility.e()) {
            throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
        }
        e(keyManager, false, z);
    }
}
