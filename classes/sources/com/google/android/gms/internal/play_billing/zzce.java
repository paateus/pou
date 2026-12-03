package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzce extends zzbv {
    public zzce() {
        super(4);
    }

    public final zzce b(Object obj) {
        obj.getClass();
        int length = this.a.length;
        int iA = zzbw.a(length, this.b + 1);
        if (iA > length || this.c) {
            this.a = Arrays.copyOf(this.a, iA);
            this.c = false;
        }
        Object[] objArr = this.a;
        int i = this.b;
        this.b = i + 1;
        objArr[i] = obj;
        return this;
    }

    public final zzcf c() {
        int i = this.b;
        if (i == 0) {
            return zzcp.i;
        }
        Object[] objArr = this.a;
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new zzcr(obj);
        }
        zzcf zzcfVarS = zzcf.s(i, objArr);
        this.b = zzcfVarS.size();
        this.c = true;
        return zzcfVarS;
    }
}
