package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import defpackage.lx0;
import defpackage.qx0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class PostMessageService extends Service {
    public qx0.a a = new a();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends qx0.a {
        public a() {
        }

        @Override // defpackage.qx0
        public void A1(lx0 lx0Var, Bundle bundle) {
            lx0Var.x1(bundle);
        }

        @Override // defpackage.qx0
        public void d1(lx0 lx0Var, String str, Bundle bundle) {
            lx0Var.s1(str, bundle);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.a;
    }
}
