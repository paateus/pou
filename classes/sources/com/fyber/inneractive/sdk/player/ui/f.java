package com.fyber.inneractive.sdk.player.ui;

import android.view.ViewGroup;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.util.i1;
import com.fyber.inneractive.sdk.util.o1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f implements a {
    @Override // com.fyber.inneractive.sdk.player.ui.a
    public final i1 a(UnitDisplayType unitDisplayType, int i, int i2, i1 i1Var, int i3, ViewGroup viewGroup) {
        i1 i1Var2 = new i1(0, 0);
        if (unitDisplayType != UnitDisplayType.SQUARE) {
            o1.a(unitDisplayType, i1Var2, i, i2, i1Var.a, i1Var.b);
            return i1Var2;
        }
        int iMin = Math.min(i1Var.a, i3);
        if (viewGroup != null) {
            viewGroup.getLayoutParams().width = iMin;
            viewGroup.getLayoutParams().height = iMin;
        }
        o1.a(unitDisplayType, i1Var2, i, i2, iMin, iMin);
        return i1Var2;
    }

    @Override // com.fyber.inneractive.sdk.player.ui.a
    public final i1 a(UnitDisplayType unitDisplayType, int i, int i2, boolean z, i1 i1Var, int i3, int i4, int i5, int i6) {
        i1 i1Var2;
        if (unitDisplayType == UnitDisplayType.DEFAULT && z) {
            i1Var2 = i1Var;
            o1.a(unitDisplayType, i1Var2, i, i2, i3, i4);
        } else {
            i1Var2 = i1Var;
        }
        i1Var2.a = 0;
        i1Var2.b = 0;
        return i1Var2;
    }
}
