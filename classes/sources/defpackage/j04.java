package defpackage;

import android.widget.LinearLayout;
import androidx.activity.ComponentActivity;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class j04 implements vp3 {
    @Override // defpackage.vp3
    public final void a(ComponentActivity componentActivity) {
        componentActivity.getClass();
        LinearLayout linearLayout = new LinearLayout(componentActivity);
        componentActivity.setContentView(linearLayout);
        a(componentActivity, linearLayout);
    }

    public abstract void a(ComponentActivity componentActivity, LinearLayout linearLayout);
}
