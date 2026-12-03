package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class MutableKeyDerivationRegistry {
    public static final MutableKeyDerivationRegistry b = new MutableKeyDerivationRegistry();
    public final Map a = new HashMap();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface InsecureKeyCreator<ParametersT extends Parameters> {
        Key a(Parameters parameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess);
    }

    public static MutableKeyDerivationRegistry d() {
        return b;
    }

    public synchronized void a(InsecureKeyCreator insecureKeyCreator, Class cls) {
        try {
            InsecureKeyCreator insecureKeyCreator2 = (InsecureKeyCreator) this.a.get(cls);
            if (insecureKeyCreator2 != null && !insecureKeyCreator2.equals(insecureKeyCreator)) {
                throw new GeneralSecurityException("Different key creator for parameters class already inserted");
            }
            this.a.put(cls, insecureKeyCreator);
        } catch (Throwable th) {
            throw th;
        }
    }

    public Key b(Parameters parameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) {
        return c(parameters, inputStream, num, secretKeyAccess);
    }

    public final synchronized Key c(Parameters parameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) {
        InsecureKeyCreator insecureKeyCreator;
        insecureKeyCreator = (InsecureKeyCreator) this.a.get(parameters.getClass());
        if (insecureKeyCreator == null) {
            throw new GeneralSecurityException("Cannot use key derivation to derive key for parameters " + parameters + ": no key creator for this class was registered.");
        }
        return insecureKeyCreator.a(parameters, inputStream, num, secretKeyAccess);
    }
}
