package com.fyber.inneractive.sdk.network;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.fyber.inneractive.sdk.util.IAlog;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class u0 extends v0 {
    public static final String t = IAlog.a(u0.class);

    public u0(com.fyber.inneractive.sdk.flow.nativead.t tVar, Context context, com.fyber.inneractive.sdk.cache.e eVar) {
        super(tVar, context, eVar);
    }

    @Override // com.fyber.inneractive.sdk.network.v0, com.fyber.inneractive.sdk.network.t0
    public final void a(o0 o0Var, String str, String str2) throws IOException {
        d0 d0Var = this.s;
        if (d0Var == null) {
            IAlog.f("%s: failed to cache file: no cache helper", t);
            return;
        }
        d0Var.b(str2);
        if (o0Var == null || TextUtils.isEmpty(o0Var.b) || TextUtils.isEmpty(str)) {
            IAlog.f("%s: failed to cache file: empty result", t);
            return;
        }
        boolean zA = this.s.a(str, o0Var.b);
        Uri uri = (Uri) this.s.a().a;
        o0Var.a = uri;
        if (zA) {
            this.r.a(uri);
        } else {
            IAlog.b("%s: Failed to cache file", t);
        }
    }

    @Override // com.fyber.inneractive.sdk.network.t0
    public final void c() {
        this.a = true;
    }

    @Override // com.fyber.inneractive.sdk.network.v0, com.fyber.inneractive.sdk.network.t0
    public final a i() {
        e0 e0Var = new e0(this.q, this.r, com.fyber.inneractive.sdk.nativead.b.f.b);
        this.s = e0Var;
        com.fyber.inneractive.sdk.cache.n nVarA = e0Var.a();
        String str = nVarA.b;
        Uri uri = (Uri) nVarA.a;
        this.r.c();
        return new a(uri, str);
    }

    @Override // com.fyber.inneractive.sdk.network.v0, com.fyber.inneractive.sdk.network.t0
    public final o0 a(l lVar, Map map, int i) throws n0 {
        o0 o0Var = new o0();
        try {
            o0Var.b = new String(Base64.encode(com.fyber.inneractive.sdk.util.v.a(lVar.c), 0));
            return o0Var;
        } catch (Exception e) {
            IAlog.b("%s : failed parse cacheable network request", t, e);
            throw new n0(e);
        }
    }
}
