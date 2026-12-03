package com.google.android.gms.internal.base;

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zaj extends Drawable.ConstantState {
    public int a;
    public int b;

    public zaj(zaj zajVar) {
        if (zajVar != null) {
            this.a = zajVar.a;
            this.b = zajVar.b;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new zak(this);
    }
}
