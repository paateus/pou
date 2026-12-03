package com.google.android.gms.internal.play_billing;

import defpackage.jl3;
import defpackage.kl3;
import defpackage.ll3;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class zzfp implements Iterable, Serializable {
    public static final zzfp b = new zzfn(zzgv.a);
    public int a = 0;

    static {
        int i = zzfc.a;
    }

    public static int o(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            kl3.a("Beginning index: ", i, " < 0");
            return 0;
        }
        if (i2 < i) {
            jl3.a("Beginning index larger than ending index: ", i, ", ", i2);
            return 0;
        }
        jl3.a("End index: ", i2, " >= ", i3);
        return 0;
    }

    public static zzfp q(byte[] bArr, int i, int i2) {
        try {
            o(i, i + i2, bArr.length);
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            return new zzfn(bArr2);
        } catch (zzhb e) {
            ll3.a("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ boolean r(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        int i4 = i + i3;
        o(i, i4, bArr.length);
        o(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public abstract byte d(int i);

    public abstract int e(int i, int i2, int i3);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfp)) {
            return false;
        }
        zzfp zzfpVar = (zzfp) obj;
        int iF = f();
        if (iF != zzfpVar.f()) {
            return false;
        }
        if (iF == 0) {
            return true;
        }
        int i = this.a;
        int i2 = zzfpVar.a;
        if (i == 0 || i2 == 0 || i == i2) {
            return k(zzfpVar);
        }
        return false;
    }

    public abstract int f();

    public abstract zzfp g(int i, int i2);

    public abstract void h(byte[] bArr, int i, int i2, int i3);

    public final int hashCode() {
        int iE = this.a;
        if (iE == 0) {
            int iF = f();
            iE = e(iF, 0, iF);
            if (iE == 0) {
                iE = 1;
            }
            this.a = iE;
        }
        return iE;
    }

    public abstract void i(zzfg zzfgVar);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzfh(this);
    }

    public abstract boolean k(zzfp zzfpVar);

    public final byte[] s() {
        int iF = f();
        if (iF == 0) {
            return zzgv.a;
        }
        byte[] bArr = new byte[iF];
        h(bArr, 0, 0, iF);
        return bArr;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(f()), f() <= 50 ? zzio.a(s()) : zzio.a(g(0, 47).s()).concat("..."));
    }
}
