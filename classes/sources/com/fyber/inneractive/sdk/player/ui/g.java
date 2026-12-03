package com.fyber.inneractive.sdk.player.ui;

import android.view.TextureView;
import android.view.View;
import com.fyber.inneractive.sdk.util.v;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g extends TextureView {
    public final WeakReference a;

    public g(s sVar) {
        super(sVar.getContext());
        this.a = new WeakReference(sVar);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        s sVar = (s) v.a(this.a);
        if (sVar instanceof i) {
            sVar = ((i) sVar).z;
        }
        if (sVar != null) {
            i = View.MeasureSpec.makeMeasureSpec(sVar.u.a, 1073741824);
            i2 = View.MeasureSpec.makeMeasureSpec(sVar.u.b, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
