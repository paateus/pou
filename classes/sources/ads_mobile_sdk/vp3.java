package ads_mobile_sdk;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.gson.JsonObject;
import defpackage.c34;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vp3 extends j12 {
    public final o20 g;
    public final o20 h;
    public final c34 i;
    public final v3 j;
    public final i2 k;
    public final k32 l;
    public boolean m;

    public vp3(o20 o20Var, o20 o20Var2, c34 c34Var, v3 v3Var, i2 i2Var, k32 k32Var) {
        o20Var.getClass();
        o20Var2.getClass();
        c34Var.getClass();
        v3Var.getClass();
        i2Var.getClass();
        k32Var.getClass();
        this.g = o20Var;
        this.h = o20Var2;
        this.i = c34Var;
        this.j = v3Var;
        this.k = i2Var;
        this.l = k32Var;
    }

    @Override // ads_mobile_sdk.j12
    public final void a(FrameLayout frameLayout, ImageView.ScaleType scaleType, Map map) {
        frameLayout.getClass();
        map.getClass();
        scaleType.getClass();
        if (this.m) {
            if (this.i.b() && this.k.q0 == h2.g) {
                zn.d(this.g, (a20) null, (s20) null, new rp3(this, null), 3, (Object) null);
            } else {
                this.i.recordImpression();
                zn.d(this.g, (a20) null, (s20) null, new sp3(this, null), 3, (Object) null);
            }
        }
    }

    @Override // ads_mobile_sdk.j12
    public final JsonObject b(FrameLayout frameLayout, ImageView.ScaleType scaleType, LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        scaleType.getClass();
        return new JsonObject();
    }

    @Override // ads_mobile_sdk.j12
    public final boolean d() {
        return true;
    }

    @Override // ads_mobile_sdk.j12
    public final int e() {
        return 0;
    }

    @Override // ads_mobile_sdk.j12
    public final boolean k() {
        return false;
    }

    @Override // ads_mobile_sdk.j12
    public final void b(FrameLayout frameLayout, ImageView.ScaleType scaleType, Map map) {
        frameLayout.getClass();
        map.getClass();
        scaleType.getClass();
    }

    @Override // ads_mobile_sdk.j12
    public final void c() {
    }

    @Override // ads_mobile_sdk.j12
    public final void a() {
        this.i.destroy();
    }

    @Override // ads_mobile_sdk.j12
    public final void a(String str) {
        str.getClass();
    }

    @Override // ads_mobile_sdk.j12
    public final void a(View view, FrameLayout frameLayout, LinkedHashMap linkedHashMap, ImageView.ScaleType scaleType) {
        view.getClass();
        linkedHashMap.getClass();
        scaleType.getClass();
        if (this.i.d()) {
            return;
        }
        this.i.a(view);
        zn.d(this.g, (a20) null, (s20) null, new qp3(this, null), 3, (Object) null);
    }

    @Override // ads_mobile_sdk.j12
    public final void a(View view, int i) {
    }

    @Override // ads_mobile_sdk.j12
    public final JsonObject a(FrameLayout frameLayout, ImageView.ScaleType scaleType, LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        scaleType.getClass();
        return new JsonObject();
    }

    @Override // ads_mobile_sdk.j12
    public final void a(FrameLayout frameLayout, MotionEvent motionEvent) {
        motionEvent.getClass();
    }

    @Override // ads_mobile_sdk.j12
    public final void a(WeakReference weakReference, FrameLayout frameLayout, LinkedHashMap linkedHashMap, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        weakReference.getClass();
        linkedHashMap.getClass();
        onTouchListener.getClass();
        onClickListener.getClass();
        zn.d(this.h, (a20) null, (s20) null, new tp3(this, linkedHashMap, frameLayout, null), 3, (Object) null);
    }

    @Override // ads_mobile_sdk.j12
    public final void a(FrameLayout frameLayout, LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        zn.d(this.h, (a20) null, (s20) null, new up3(frameLayout, this, null), 3, (Object) null);
    }
}
