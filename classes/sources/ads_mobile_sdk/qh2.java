package ads_mobile_sdk;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.activity.ComponentActivity;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qh2 extends defpackage.j04 {
    public final /* synthetic */ uh2 a;
    public final /* synthetic */ ck1 b;

    public qh2(uh2 uh2Var, ck1 ck1Var) {
        this.a = uh2Var;
        this.b = ck1Var;
    }

    @Override // defpackage.j04
    public final void a(ComponentActivity componentActivity, LinearLayout linearLayout) {
        componentActivity.getClass();
        linearLayout.getClass();
        FrameLayout frameLayout = new FrameLayout(componentActivity);
        frameLayout.setTag("layout");
        frameLayout.setBackgroundColor(-1);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        String str = this.a.l;
        layoutParams.gravity = vz0.a(str, "TOP") ? 49 : vz0.a(str, "BOTTOM") ? 81 : 17;
        int i = this.a.o;
        if (i > 0) {
            layoutParams.width = (int) TypedValue.applyDimension(1, i, componentActivity.getResources().getDisplayMetrics());
        }
        View view = this.b.n;
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        frameLayout.addView(view, layoutParams);
        linearLayout.setBackgroundColor(-1);
        linearLayout.addView(frameLayout);
    }

    @Override // defpackage.vp3
    public final void onDestroy() {
        this.b.destroy();
    }
}
