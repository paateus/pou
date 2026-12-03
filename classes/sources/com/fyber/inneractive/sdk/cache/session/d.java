package com.fyber.inneractive.sdk.cache.session;

import com.fyber.inneractive.sdk.util.o;
import java.io.UnsupportedEncodingException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d implements Runnable {
    public final /* synthetic */ com.fyber.inneractive.sdk.cache.session.enums.a a;
    public final /* synthetic */ com.fyber.inneractive.sdk.cache.session.enums.c b;
    public final /* synthetic */ e c;

    public d(e eVar, com.fyber.inneractive.sdk.cache.session.enums.a aVar, com.fyber.inneractive.sdk.cache.session.enums.c cVar) {
        this.c = eVar;
        this.a = aVar;
        this.b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.c.c) {
            try {
                com.fyber.inneractive.sdk.cache.session.enums.a aVar = this.a;
                com.fyber.inneractive.sdk.cache.session.enums.a aVar2 = com.fyber.inneractive.sdk.cache.session.enums.a.NEW_SESSION;
                e eVar = this.c;
                if (aVar != aVar2) {
                    g gVar = (g) eVar.a.a.get(this.b);
                    if (gVar != null) {
                        int i = f.a[aVar.ordinal()];
                        if (i == 1) {
                            gVar.b++;
                        } else if (i == 2) {
                            gVar.c++;
                        } else if (i == 3) {
                            gVar.a++;
                        }
                    }
                } else {
                    eVar.a = new i();
                }
                try {
                    o.a(o.a, e.a(this.c).toString().getBytes("UTF-8"));
                } catch (UnsupportedEncodingException unused) {
                }
                this.c.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
