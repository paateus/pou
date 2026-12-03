package defpackage;

import android.view.View;
import java.util.Iterator;

/* loaded from: /content/classes2.dex */
public class bf3 extends gk3 {
    public static bf3 d = new bf3();

    public static bf3 k() {
        return d;
    }

    @Override // defpackage.gk3
    public void f(boolean z) {
        Iterator it = ti3.e().c().iterator();
        while (it.hasNext()) {
            ((nc3) it.next()).n().n(z);
        }
    }

    @Override // defpackage.gk3
    public boolean h() {
        Iterator it = ti3.e().a().iterator();
        while (it.hasNext()) {
            View viewO = ((nc3) it.next()).o();
            if (viewO != null && viewO.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
