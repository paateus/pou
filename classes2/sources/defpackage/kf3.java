package defpackage;

import android.view.View;
import java.util.Iterator;

/* loaded from: /content/classes2.dex */
public class kf3 extends vj3 {
    public static kf3 d = new kf3();

    public static kf3 k() {
        return d;
    }

    @Override // defpackage.vj3
    public void f(boolean z) {
        Iterator it = zh3.e().c().iterator();
        while (it.hasNext()) {
            ((yc3) it.next()).p().k(z);
        }
    }

    @Override // defpackage.vj3
    public boolean h() {
        Iterator it = zh3.e().a().iterator();
        while (it.hasNext()) {
            View viewH = ((yc3) it.next()).h();
            if (viewH != null && viewH.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
