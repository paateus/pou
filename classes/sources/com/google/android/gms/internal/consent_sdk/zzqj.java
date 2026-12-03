package com.google.android.gms.internal.consent_sdk;

import com.google.android.gms.internal.consent_sdk.zzqj;
import com.google.android.gms.internal.consent_sdk.zzqm;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class zzqj<MessageType extends zzqm<MessageType, BuilderType>, BuilderType extends zzqj<MessageType, BuilderType>> extends zzoz<MessageType, BuilderType> {
    public final zzqm a;
    public zzqm b;

    public zzqj(zzqm zzqmVar) {
        this.a = zzqmVar;
        if (zzqmVar.g()) {
            kn.a("Default instance must be immutable.");
            throw null;
        }
        this.b = zzqmVar.n();
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzoz
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final zzqj clone() {
        zzqj zzqjVar = (zzqj) this.a.i(5, null, null);
        zzqjVar.b = o();
        return zzqjVar;
    }

    public final zzqm g() {
        zzqm zzqmVarO = o();
        if (zzqmVarO.q()) {
            return zzqmVarO;
        }
        throw new zzso(zzqmVarO);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrp
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public zzqm o() {
        boolean zG = this.b.g();
        zzqm zzqmVar = this.b;
        if (!zG) {
            return zzqmVar;
        }
        zzqmVar.w();
        return this.b;
    }

    public final void i() {
        if (this.b.g()) {
            return;
        }
        j();
    }

    public void j() {
        zzqm zzqmVarN = this.a.n();
        zzrx.a().b(zzqmVarN.getClass()).e(zzqmVarN, this.b);
        this.b = zzqmVarN;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrr
    public final boolean q() {
        return zzqm.j(this.b, false);
    }
}
