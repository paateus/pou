package defpackage;

import android.content.Context;
import defpackage.vj3;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONException;

/* loaded from: /content/classes2.dex */
public class ad3 implements vj3.a {
    public static ad3 f = new ad3(new vj3());
    public pn3 a = new pn3();
    public Date b;
    public boolean c;
    public vj3 d;
    public boolean e;

    public ad3(vj3 vj3Var) {
        this.d = vj3Var;
    }

    @Override // vj3.a
    public void a(boolean z) throws JSONException {
        if (!this.e && z) {
            e();
        }
        this.e = z;
    }

    public void b(Context context) {
        if (this.c) {
            return;
        }
        this.d.a(context);
        this.d.b(this);
        this.d.i();
        this.e = this.d.g();
        this.c = true;
    }

    public Date c() {
        Date date = this.b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public final void d() throws JSONException {
        if (!this.c || this.b == null) {
            return;
        }
        Iterator it = zh3.e().a().iterator();
        while (it.hasNext()) {
            ((yc3) it.next()).p().i(c());
        }
    }

    public void e() throws JSONException {
        Date dateA = this.a.a();
        Date date = this.b;
        if (date == null || dateA.after(date)) {
            this.b = dateA;
            d();
        }
    }

    public static ad3 a() {
        return f;
    }
}
