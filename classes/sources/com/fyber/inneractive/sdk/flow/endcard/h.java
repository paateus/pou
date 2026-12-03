package com.fyber.inneractive.sdk.flow.endcard;

import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.flow.z0;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h {
    public static final String d = IAlog.a(h.class);
    public final com.fyber.inneractive.sdk.config.r a;
    public final int b;
    public final z0 c;

    public h(z0 z0Var) {
        this.c = z0Var;
        com.fyber.inneractive.sdk.config.r rVar = IAConfigManager.Q.u.b;
        this.a = rVar;
        this.b = rVar.a("vast_endcard_x_delay", 5, 0);
    }

    public final void a(m mVar) {
        b bVar;
        com.fyber.inneractive.sdk.model.vast.o oVar;
        if (mVar.a.size() < 1) {
            return;
        }
        b bVarA = mVar.a();
        com.fyber.inneractive.sdk.model.vast.i iVar = com.fyber.inneractive.sdk.model.vast.i.FMP_End_Card;
        ArrayList arrayList = mVar.a;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                bVar = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            bVar = (b) obj;
            if (bVar.i() == iVar) {
                break;
            }
        }
        if (this.c.a >= 0) {
            if (bVarA == null) {
                IAlog.a("%sapplyEndcardTimeUnderPolicy was called with a null endcard", d);
                return;
            } else {
                IAlog.a("%s: applying endcard time under skip/close policy", d);
                bVarA.f = this.c.b;
                return;
            }
        }
        if (bVarA != null && bVarA.i() != com.fyber.inneractive.sdk.model.vast.i.FMP_End_Card && bVarA.i() != com.fyber.inneractive.sdk.model.vast.i.Default_End_Card && bVarA.l() && (oVar = bVarA.c.e.f) != null && oVar.d && bVar != null && bVar.l()) {
            a(bVarA, bVar.l());
            a(bVar, true, bVarA.k());
        } else if (bVarA == bVar || bVarA == null || bVarA.g() == com.fyber.inneractive.sdk.util.g.DEFAULT_ENDCARD) {
            a(bVarA, false, false);
        } else {
            a(bVarA, false);
        }
    }

    public final void a(b bVar, boolean z) {
        int iB;
        if (bVar == null) {
            IAlog.a("%sapplyVastCompanionEndCardTime was called with a null endcard", d);
            return;
        }
        if (bVar.k()) {
            com.fyber.inneractive.sdk.config.r rVar = this.a;
            if (z) {
                iB = rVar.b("d_e_pl_dl_pl", this.b, 0);
            } else {
                iB = rVar.b("d_e_pl", this.b, 0);
            }
        } else {
            com.fyber.inneractive.sdk.config.r rVar2 = this.a;
            if (z) {
                iB = rVar2.b("d_e_npl_dl_npl", this.b, 0);
            } else {
                iB = rVar2.b("d_e_npl", this.b, 0);
            }
        }
        bVar.f = iB;
    }

    public final void a(b bVar, boolean z, boolean z2) {
        int iB;
        if (bVar == null) {
            IAlog.a("%sapplyNonVastCompanionEndCardTime was called with a null endcard", IAlog.a(this));
            return;
        }
        if (z) {
            com.fyber.inneractive.sdk.config.r rVar = this.a;
            if (z2) {
                iB = rVar.b("d_e_pl_dl_dl", this.b, 0);
            } else {
                iB = rVar.b("d_e_npl_dl_dl", this.b, 0);
            }
        } else {
            iB = this.a.b("d_e_def", this.b, 0);
        }
        bVar.f = iB;
    }
}
