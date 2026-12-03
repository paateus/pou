package com.google.android.gms.internal.consent_sdk;

import defpackage.pg3;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzsq {
    public static final zzsq f = new zzsq(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d;
    public boolean e;

    public zzsq(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.a = 0;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static zzsq c() {
        return f;
    }

    public static zzsq e(zzsq zzsqVar, zzsq zzsqVar2) {
        int i = zzsqVar.a;
        int i2 = zzsqVar2.a;
        int[] iArrCopyOf = Arrays.copyOf(zzsqVar.b, 0);
        System.arraycopy(zzsqVar2.b, 0, iArrCopyOf, 0, 0);
        Object[] objArrCopyOf = Arrays.copyOf(zzsqVar.c, 0);
        System.arraycopy(zzsqVar2.c, 0, objArrCopyOf, 0, 0);
        return new zzsq(0, iArrCopyOf, objArrCopyOf, true);
    }

    public final int a() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        this.d = 0;
        return 0;
    }

    public final int b() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        this.d = 0;
        return 0;
    }

    public final zzsq d(zzsq zzsqVar) {
        if (zzsqVar.equals(f)) {
            return this;
        }
        if (!this.e) {
            pg3.a();
            return null;
        }
        int[] iArr = this.b;
        int length = iArr.length;
        System.arraycopy(zzsqVar.b, 0, iArr, 0, 0);
        System.arraycopy(zzsqVar.c, 0, this.c, 0, 0);
        this.a = 0;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzsq)) {
            return false;
        }
        return true;
    }

    public final void f() {
        if (this.e) {
            this.e = false;
        }
    }

    public final int hashCode() {
        return 506991;
    }

    private zzsq() {
        this(0, new int[8], new Object[8], true);
    }

    public final void h(zztb zztbVar) {
    }

    public final void g(StringBuilder sb, int i) {
    }
}
