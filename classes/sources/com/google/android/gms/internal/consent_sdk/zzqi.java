package com.google.android.gms.internal.consent_sdk;

import defpackage.en3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzqi implements zzro {
    public static final zzqi a = new zzqi();

    private zzqi() {
    }

    public static zzqi c() {
        return a;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzro
    public final zzrn a(Class cls) {
        if (!zzqm.class.isAssignableFrom(cls)) {
            kn.a("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (zzrn) zzqm.m(cls.asSubclass(zzqm.class)).i(3, null, null);
        } catch (Exception e) {
            en3.a("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzro
    public final boolean b(Class cls) {
        return zzqm.class.isAssignableFrom(cls);
    }
}
