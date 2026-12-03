package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzcc {
    public Object[] a = new Object[8];
    public int b = 0;
    public zzcb c;

    public final zzcc a(Object obj, Object obj2) {
        int i = this.b + 1;
        Object[] objArr = this.a;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            this.a = Arrays.copyOf(objArr, zzbw.a(length, i2));
        }
        zzbt.a(obj, obj2);
        Object[] objArr2 = this.a;
        int i3 = this.b;
        int i4 = i3 + i3;
        objArr2[i4] = obj;
        objArr2[i4 + 1] = obj2;
        this.b = i3 + 1;
        return this;
    }

    public final zzcd b() {
        zzcb zzcbVar = this.c;
        if (zzcbVar != null) {
            throw zzcbVar.a();
        }
        zzco zzcoVarH = zzco.h(this.b, this.a, this);
        zzcb zzcbVar2 = this.c;
        if (zzcbVar2 == null) {
            return zzcoVarH;
        }
        throw zzcbVar2.a();
    }
}
