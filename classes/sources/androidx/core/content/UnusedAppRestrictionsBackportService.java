package androidx.core.content;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.i13;
import defpackage.tx0;
import defpackage.ux0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class UnusedAppRestrictionsBackportService extends Service {
    public ux0.a a = new a();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends ux0.a {
        public a() {
        }

        @Override // defpackage.ux0
        public void K(tx0 tx0Var) {
            if (tx0Var == null) {
                return;
            }
            UnusedAppRestrictionsBackportService.this.a(new i13(tx0Var));
        }
    }

    public abstract void a(i13 i13Var);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.a;
    }
}
