package com.google.android.gms.internal.consent_sdk;

import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzdu extends zzdv {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ zzdv e;

    public zzdu(zzdv zzdvVar, int i, int i2) {
        Objects.requireNonNull(zzdvVar);
        this.e = zzdvVar;
        this.c = i;
        this.d = i2;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzds
    public final int c() {
        return this.e.d() + this.c + this.d;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzds
    public final int d() {
        return this.e.d() + this.c;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzds
    public final Object[] f() {
        return this.e.f();
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdv
    /* renamed from: g */
    public final zzdv subList(int i, int i2) {
        zzdj.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzdj.a(i, this.d, "index");
        return this.e.get(i + this.c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdv, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
