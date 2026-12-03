package com.google.android.gms.internal.consent_sdk;

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class zzpv extends zzpe {
    public static final Logger b = Logger.getLogger(zzpv.class.getName());
    public static final boolean c = zzsw.C();
    public Object a;

    public /* synthetic */ zzpv(zzpu zzpuVar) {
    }

    public static int b(zzrq zzrqVar) {
        int iP = zzrqVar.p();
        return d(iP) + iP;
    }

    public static int c(String str) {
        int length;
        try {
            length = zzsy.b(str);
        } catch (zzsx unused) {
            length = str.getBytes(zzqs.a).length;
        }
        return d(length) + length;
    }

    public static int d(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int e(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public abstract void A(int i, int i2);

    public abstract void B(int i);

    public abstract void C(int i, long j);

    public abstract void D(long j);

    @Override // com.google.android.gms.internal.consent_sdk.zzpe
    public abstract void a(byte[] bArr, int i, int i2);

    public final void f(String str, zzsx zzsxVar) throws zzps {
        b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzsxVar);
        byte[] bytes = str.getBytes(zzqs.a);
        try {
            int length = bytes.length;
            B(length);
            a(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new zzps(e);
        }
    }

    public abstract void h();

    public abstract void i(byte b2);

    public abstract void j(int i, boolean z);

    public abstract void k(byte[] bArr, int i, int i2);

    public abstract int l();

    public abstract void m(int i, zzpm zzpmVar);

    public abstract void n(zzpm zzpmVar);

    public abstract void o(int i, int i2);

    public abstract void p(int i);

    public abstract void q(int i, long j);

    public abstract void r(long j);

    public abstract void s(int i, int i2);

    public abstract void t(int i);

    public abstract void u(zzrq zzrqVar);

    public abstract void v(int i, zzrq zzrqVar);

    public abstract void w(int i, zzpm zzpmVar);

    public abstract void x(int i, String str);

    public abstract void y(String str);

    public abstract void z(int i, int i2);

    private zzpv() {
        throw null;
    }
}
