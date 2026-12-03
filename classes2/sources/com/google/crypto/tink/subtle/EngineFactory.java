package com.google.crypto.tink.subtle;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.subtle.EngineWrapper;
import defpackage.bv3;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class EngineFactory<T_WRAPPER extends EngineWrapper<JcePrimitiveT>, JcePrimitiveT> {
    public static final EngineFactory b = new EngineFactory(new EngineWrapper.TCipher());
    public static final EngineFactory c = new EngineFactory(new EngineWrapper.TMac());
    public static final EngineFactory d = new EngineFactory(new EngineWrapper.TSignature());
    public static final EngineFactory e = new EngineFactory(new EngineWrapper.TMessageDigest());
    public static final EngineFactory f = new EngineFactory(new EngineWrapper.TKeyAgreement());
    public static final EngineFactory g = new EngineFactory(new EngineWrapper.TKeyPairGenerator());
    public static final EngineFactory h = new EngineFactory(new EngineWrapper.TKeyFactory());
    public final Policy a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class AndroidPolicy<JcePrimitiveT> implements Policy<JcePrimitiveT> {
        public final EngineWrapper a;

        public AndroidPolicy(EngineWrapper engineWrapper) {
            this.a = engineWrapper;
        }

        @Override // com.google.crypto.tink.subtle.EngineFactory.Policy
        public Object a(String str) {
            Iterator it = EngineFactory.b("GmsCore_OpenSSL", "AndroidOpenSSL").iterator();
            Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.a.a(str, (Provider) it.next());
                } catch (Exception e) {
                    if (exc == null) {
                        exc = e;
                    }
                }
            }
            return this.a.a(str, null);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class DefaultPolicy<JcePrimitiveT> implements Policy<JcePrimitiveT> {
        public final EngineWrapper a;

        public DefaultPolicy(EngineWrapper engineWrapper) {
            this.a = engineWrapper;
        }

        @Override // com.google.crypto.tink.subtle.EngineFactory.Policy
        public Object a(String str) {
            return this.a.a(str, null);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class FipsPolicy<JcePrimitiveT> implements Policy<JcePrimitiveT> {
        public final EngineWrapper a;

        public FipsPolicy(EngineWrapper engineWrapper) {
            this.a = engineWrapper;
        }

        @Override // com.google.crypto.tink.subtle.EngineFactory.Policy
        public Object a(String str) throws GeneralSecurityException {
            Iterator it = EngineFactory.b("GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt").iterator();
            Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.a.a(str, (Provider) it.next());
                } catch (Exception e) {
                    if (exc == null) {
                        exc = e;
                    }
                }
            }
            bv3.a("No good Provider found.", exc);
            return null;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface Policy<JcePrimitiveT> {
        Object a(String str);
    }

    public EngineFactory(EngineWrapper engineWrapper) {
        if (TinkFipsUtil.c()) {
            this.a = new FipsPolicy(engineWrapper);
        } else if (SubtleUtil.c()) {
            this.a = new AndroidPolicy(engineWrapper);
        } else {
            this.a = new DefaultPolicy(engineWrapper);
        }
    }

    public static List b(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Provider provider = Security.getProvider(str);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        return arrayList;
    }

    public Object a(String str) {
        return this.a.a(str);
    }
}
