package com.google.android.gms.internal.consent_sdk;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzrx {
    public static final zzrx c = new zzrx();
    public final ConcurrentMap b = new ConcurrentHashMap();
    public final zzsb a = new zzrh();

    private zzrx() {
    }

    public static zzrx a() {
        return c;
    }

    public final zzsa b(Class cls) {
        Charset charset = zzqs.a;
        if (cls == null) {
            vo.a("messageType");
            return null;
        }
        ConcurrentMap concurrentMap = this.b;
        zzsa zzsaVar = (zzsa) concurrentMap.get(cls);
        if (zzsaVar != null) {
            return zzsaVar;
        }
        zzsa zzsaVarA = this.a.a(cls);
        zzsa zzsaVar2 = (zzsa) concurrentMap.putIfAbsent(cls, zzsaVarA);
        return zzsaVar2 != null ? zzsaVar2 : zzsaVarA;
    }
}
