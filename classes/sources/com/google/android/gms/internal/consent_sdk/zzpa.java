package com.google.android.gms.internal.consent_sdk;

import com.google.android.gms.internal.consent_sdk.zzoz;
import com.google.android.gms.internal.consent_sdk.zzpa;
import defpackage.se3;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Logger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class zzpa<MessageType extends zzpa<MessageType, BuilderType>, BuilderType extends zzoz<MessageType, BuilderType>> implements zzrq {
    protected int zza = 0;

    public final void b(OutputStream outputStream) {
        int iP = p();
        Logger logger = zzpv.b;
        if (iP > 4096) {
            iP = 4096;
        }
        zzpt zzptVar = new zzpt(outputStream, iP);
        a(zzptVar);
        zzptVar.h();
    }

    public int d(zzsa zzsaVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrq
    public final zzpm o() {
        try {
            int iP = p();
            zzpm zzpmVar = zzpm.b;
            byte[] bArr = new byte[iP];
            Logger logger = zzpv.b;
            zzpr zzprVar = new zzpr(bArr, 0, iP);
            a(zzprVar);
            if (zzprVar.l() == 0) {
                return new zzpk(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            se3.a("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen).", e);
            return null;
        }
    }
}
