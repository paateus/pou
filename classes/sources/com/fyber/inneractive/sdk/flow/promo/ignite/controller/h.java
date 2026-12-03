package com.fyber.inneractive.sdk.flow.promo.ignite.controller;

import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.ignite.o;
import com.fyber.inneractive.sdk.ignite.r;
import com.fyber.inneractive.sdk.network.t;
import com.fyber.inneractive.sdk.util.IAlog;
import defpackage.rd3;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h implements rd3 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ m d;

    public h(m mVar, String str, String str2, String str3) {
        this.d = mVar;
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // defpackage.rd3
    public final void a() throws JSONException {
        IAlog.a("%sonReconnectSuccess", m.I);
        m mVar = this.d;
        String str = this.a;
        String str2 = this.b;
        mVar.getClass();
        if (str == null || !str.equals(o.INSTALL_STALLED.a())) {
            mVar.g();
            return;
        }
        mVar.a(false, str2);
        com.fyber.inneractive.sdk.flow.promo.ignite.model.a aVar = mVar.e;
        mVar.f.a(aVar.a, new com.fyber.inneractive.sdk.ignite.i(aVar.b, aVar.c, mVar.j));
    }

    @Override // defpackage.rd3
    public final void a(String str) {
        IAlog.a("%sonReconnectFailed: %s", m.I, str);
        m mVar = this.d;
        String str2 = this.a;
        String str3 = this.c;
        mVar.h();
        x xVarJ = mVar.j();
        r rVar = mVar.e.c;
        if (xVarJ == null) {
            IAlog.a("%s : unable to send event - no listener", new Object[0]);
        } else {
            xVarJ.a(t.IGNITE_FLOW_FAILED_TO_INSTALL_APP, str2, str3, rVar);
        }
    }
}
