package com.fyber.inneractive.sdk.player.ui;

import android.view.ViewGroup;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.util.i1;
import com.fyber.inneractive.sdk.util.o1;
import com.google.android.gms.ads.AdSize;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h implements a {
    @Override // com.fyber.inneractive.sdk.player.ui.a
    public final i1 a(UnitDisplayType unitDisplayType, int i, int i2, boolean z, i1 i1Var, int i3, int i4, int i5, int i6) {
        if (i1Var == null) {
            return null;
        }
        if (unitDisplayType == UnitDisplayType.SQUARE) {
            int iMin = Math.min(i3, i5) - com.fyber.inneractive.sdk.util.o.b(i6 * 2);
            i1Var.a = iMin;
            i1Var.b = iMin;
            return i1Var;
        }
        if (unitDisplayType == UnitDisplayType.LANDSCAPE) {
            int iMin2 = Math.min(i3, i5) - com.fyber.inneractive.sdk.util.o.b(i6 * 2);
            i1Var.a = iMin2;
            i1Var.b = (iMin2 * 9) / 16;
            return i1Var;
        }
        if (unitDisplayType == UnitDisplayType.MRECT) {
            i1Var.a = com.fyber.inneractive.sdk.util.o.b(AdSize.MEDIUM_RECTANGLE_WIDTH);
            i1Var.b = com.fyber.inneractive.sdk.util.o.b(AdSize.MEDIUM_RECTANGLE_HEIGHT);
            return i1Var;
        }
        if (unitDisplayType == UnitDisplayType.DEFAULT && z) {
            o1.a(unitDisplayType, i1Var, i, i2, i3, i4);
            return i1Var;
        }
        i1Var.a = 0;
        i1Var.b = 0;
        return i1Var;
    }

    @Override // com.fyber.inneractive.sdk.player.ui.a
    public final i1 a(UnitDisplayType unitDisplayType, int i, int i2, i1 i1Var, int i3, ViewGroup viewGroup) {
        i1 i1Var2 = new i1(0, 0);
        if (unitDisplayType == UnitDisplayType.SQUARE) {
            int i4 = i1Var.a;
            o1.a(unitDisplayType, i1Var2, i, i2, i4, i4);
            return i1Var2;
        }
        o1.a(unitDisplayType, i1Var2, i, i2, i1Var.a, i1Var.b);
        return i1Var2;
    }
}
