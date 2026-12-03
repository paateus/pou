package ads_mobile_sdk;

import ads_mobile_sdk.z40;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class z40 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ s93 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z40(s93 s93Var, r10 r10Var) {
        super(2, r10Var);
        this.b = s93Var;
    }

    public static final boolean a(s93 s93Var, View view, MotionEvent motionEvent) {
        s93Var.g.set(true);
        view.performClick();
        return false;
    }

    public final r10 create(Object obj, r10 r10Var) {
        z40 z40Var = new z40(this.b, r10Var);
        z40Var.a = obj;
        return z40Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        z40 z40Var = new z40(this.b, (r10) obj2);
        z40Var.a = (r31) obj;
        return z40Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        r31 r31Var = (r31) this.a;
        r31Var.b().u = this.b;
        final s93 s93Var = this.b;
        r31Var.setOnClickListener(new View.OnClickListener() { // from class: tf4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                z40.a(s93Var, view);
            }
        });
        final s93 s93Var2 = this.b;
        r31Var.setOnTouchListener(new View.OnTouchListener() { // from class: uf4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return z40.a(s93Var2, view, motionEvent);
            }
        });
        return j03.a;
    }

    public static final void a(s93 s93Var, View view) {
        s93Var.g.set(true);
    }
}
