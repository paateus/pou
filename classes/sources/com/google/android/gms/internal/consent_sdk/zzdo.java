package com.google.android.gms.internal.consent_sdk;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzdo {
    public final zzdk a;

    public zzdo(zzdk zzdkVar) {
        zzdh zzdhVar = zzdg.b;
        this.a = zzdkVar;
    }

    public static zzdo a(char c) {
        return new zzdo(new zzdk(new zzde(',')));
    }

    public static /* bridge */ /* synthetic */ Iterator c(zzdo zzdoVar, CharSequence charSequence) {
        return new zzdl(zzdoVar, charSequence, zzdoVar.a.a);
    }

    public final Iterable b(CharSequence charSequence) {
        return new zzdm(this, charSequence);
    }
}
