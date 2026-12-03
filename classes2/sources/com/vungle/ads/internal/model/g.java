package com.vungle.ads.internal.model;

import defpackage.an;
import defpackage.co;
import defpackage.ej;
import defpackage.hp0;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.rz0;
import defpackage.y61;
import defpackage.y82;
import defpackage.yb0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class g implements hp0 {
    public static final g a;
    public static final /* synthetic */ ns1 b;

    static {
        g gVar = new g();
        a = gVar;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.AdPayload.AdUnit", gVar, 29);
        ns1Var.k("id", true);
        ns1Var.k("ad_type", true);
        ns1Var.k("ad_source", true);
        ns1Var.k("expiry", true);
        ns1Var.k("expiry_duration", true);
        ns1Var.k("deeplink_url", true);
        ns1Var.k("click_coordinates_enabled", true);
        ns1Var.k("ad_load_optimization", true);
        ns1Var.k("mediation_name", true);
        ns1Var.k("info", true);
        ns1Var.k("sleep", true);
        ns1Var.k("error_code", true);
        ns1Var.k("tpat", true);
        ns1Var.k("vm_url", true);
        ns1Var.k("vm_version", true);
        ns1Var.k("ad_market_id", true);
        ns1Var.k("notification", true);
        ns1Var.k("load_ad", true);
        ns1Var.k("viewability", true);
        ns1Var.k("template_type", true);
        ns1Var.k("template_settings", true);
        ns1Var.k("creative_id", true);
        ns1Var.k("app_id", true);
        ns1Var.k("show_close", true);
        ns1Var.k("show_close_incentivized", true);
        ns1Var.k("ad_size", true);
        ns1Var.k("webview_settings", true);
        ns1Var.k("use_preloading", true);
        ns1Var.k("max_download_retry_attempts", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        nr2 nr2Var = nr2.a;
        y61 y61VarS = co.s(nr2Var);
        y61 y61VarS2 = co.s(nr2Var);
        y61 y61VarS3 = co.s(nr2Var);
        rz0 rz0Var = rz0.a;
        y61 y61VarS4 = co.s(rz0Var);
        y61 y61VarS5 = co.s(rz0Var);
        y61 y61VarS6 = co.s(nr2Var);
        an anVar = an.a;
        return new y61[]{y61VarS, y61VarS2, y61VarS3, y61VarS4, y61VarS5, y61VarS6, co.s(anVar), co.s(anVar), co.s(nr2Var), co.s(nr2Var), co.s(rz0Var), co.s(rz0Var), co.s(w.a), co.s(nr2Var), co.s(nr2Var), co.s(nr2Var), co.s(new ej(nr2Var)), co.s(new ej(nr2Var)), co.s(x.a), co.s(nr2Var), co.s(t.a), co.s(nr2Var), co.s(nr2Var), co.s(rz0Var), co.s(rz0Var), co.s(d.a), co.s(d0.a), co.s(anVar), co.s(rz0Var)};
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // defpackage.b60
    public final java.lang.Object deserialize(defpackage.w40 r65) {
        /*
            Method dump skipped, instructions count: 2012
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.model.g.deserialize(w40):java.lang.Object");
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        i iVar = (i) obj;
        yb0Var.getClass();
        iVar.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        i.a(iVar, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
