package ads_mobile_sdk;

import android.webkit.WebView;
import defpackage.e64;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o implements e64 {
    public static final o f = new o(new sn());
    public final defpackage.kq3 a = new defpackage.kq3();
    public Date b;
    public boolean c;
    public final sn d;
    public boolean e;

    public o(sn snVar) {
        this.d = snVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.e64
    public final void a(boolean z) {
        if (!this.e && z) {
            this.a.getClass();
            Date date = new Date();
            Date date2 = this.b;
            if (date2 == null || date.after(date2)) {
                this.b = date;
                if (this.c) {
                    Iterator it = Collections.unmodifiableCollection(q9.c.b).iterator();
                    while (it.hasNext()) {
                        r9 r9Var = ((p9) it.next()).d;
                        Date date3 = this.b;
                        Date date4 = date3 != null ? (Date) date3.clone() : null;
                        r9Var.getClass();
                        if (date4 != null) {
                            JSONObject jSONObject = new JSONObject();
                            pe2.a(jSONObject, "timestamp", Long.valueOf(date4.getTime()));
                            qd2.a.a((WebView) r9Var.b.get(), "setLastActivity", jSONObject);
                        }
                    }
                }
            }
        }
        this.e = z;
    }
}
