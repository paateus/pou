package com.iab.omid.library.vungle.internal;

import android.content.Context;
import com.iab.omid.library.vungle.internal.d;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class a implements d.a {
    private static a f = new a(new d());
    public com.iab.omid.library.vungle.utils.f a = new com.iab.omid.library.vungle.utils.f();
    private Date b;
    private boolean c;
    private d d;
    private boolean e;

    private a(d dVar) {
        this.d = dVar;
    }

    private void c() throws JSONException {
        if (!this.c || this.b == null) {
            return;
        }
        Iterator<com.iab.omid.library.vungle.adsession.a> it = c.c().a().iterator();
        while (it.hasNext()) {
            it.next().d().a(b());
        }
    }

    public void a(Context context) {
        if (this.c) {
            return;
        }
        this.d.a(context);
        this.d.a(this);
        this.d.f();
        this.e = this.d.c();
        this.c = true;
    }

    public Date b() {
        Date date = this.b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() throws JSONException {
        Date dateA = this.a.a();
        Date date = this.b;
        if (date == null || dateA.after(date)) {
            this.b = dateA;
            c();
        }
    }

    public static a a() {
        return f;
    }

    @Override // com.iab.omid.library.vungle.internal.d.a
    public void a(boolean z) throws JSONException {
        if (!this.e && z) {
            d();
        }
        this.e = z;
    }
}
