package defpackage;

import android.content.Context;
import defpackage.gk3;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONException;

/* loaded from: /content/classes2.dex */
public class pc3 implements gk3.a {
    public static pc3 f = new pc3(new gk3());
    public kn3 a = new kn3();
    public Date b;
    public boolean c;
    public gk3 d;
    public boolean e;

    public pc3(gk3 gk3Var) {
        this.d = gk3Var;
    }

    @Override // gk3.a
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
        Iterator it = ti3.e().a().iterator();
        while (it.hasNext()) {
            ((nc3) it.next()).n().l(c());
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

    public static pc3 a() {
        return f;
    }
}
