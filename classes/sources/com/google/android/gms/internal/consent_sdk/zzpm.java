package com.google.android.gms.internal.consent_sdk;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class zzpm implements Iterable, Serializable {
    public static final zzpm b = new zzpk(zzqs.b);
    public int a = 0;

    static {
        int i = zzpc.a;
    }

    public static int o(int i, int i2, int i3) {
        if (((i3 - 47) | 47) >= 0) {
            return 47;
        }
        throw new IndexOutOfBoundsException("End index: 47 >= " + i3);
    }

    public abstract byte d(int i);

    public abstract byte e(int i);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzpm)) {
            return false;
        }
        zzpm zzpmVar = (zzpm) obj;
        int iF = f();
        if (iF != zzpmVar.f()) {
            return false;
        }
        if (iF == 0) {
            return true;
        }
        int i = this.a;
        int i2 = zzpmVar.a;
        if (i == 0 || i2 == 0 || i == i2) {
            return k(zzpmVar);
        }
        return false;
    }

    public abstract int f();

    public abstract int g(int i, int i2, int i3);

    public abstract zzpm h(int i, int i2);

    public final int hashCode() {
        int iG = this.a;
        if (iG == 0) {
            int iF = f();
            iG = g(iF, 0, iF);
            if (iG == 0) {
                iG = 1;
            }
            this.a = iG;
        }
        return iG;
    }

    public abstract void i(zzpe zzpeVar);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzpf(this);
    }

    public abstract boolean k(zzpm zzpmVar);

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(f()), f() <= 50 ? zzsk.a(this) : zzsk.a(h(0, 47)).concat("..."));
    }
}
