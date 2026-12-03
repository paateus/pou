package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.zzgl;
import com.google.android.gms.internal.play_billing.zzgp;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class zzgl<MessageType extends zzgp<MessageType, BuilderType>, BuilderType extends zzgl<MessageType, BuilderType>> extends zzez<MessageType, BuilderType> {
    public final zzgp a;
    public zzgp b;

    public zzgl(zzgp zzgpVar) {
        this.a = zzgpVar;
        if (zzgpVar.j()) {
            kn.a("Default instance must be immutable.");
            throw null;
        }
        this.b = zzgpVar.x();
    }

    public static void g(Object obj, Object obj2) {
        zzhy.a().b(obj.getClass()).c(obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzez
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final zzgl clone() {
        zzgl zzglVar = (zzgl) this.a.n(5, null, null);
        zzglVar.b = o();
        return zzglVar;
    }

    public final zzgl i(zzgp zzgpVar) {
        zzgp zzgpVar2 = this.a;
        if (!zzgpVar2.getClass().isInstance(zzgpVar)) {
            kn.a("mergeFrom(MessageLite) can only merge messages of the same type.");
            return null;
        }
        if (!zzgpVar2.equals(zzgpVar)) {
            if (!this.b.j()) {
                n();
            }
            g(this.b, zzgpVar);
        }
        return this;
    }

    public final zzgp j() {
        zzgp zzgpVarO = o();
        if (zzgpVarO.q()) {
            return zzgpVarO;
        }
        throw new zzip(zzgpVarO);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhq
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public zzgp o() {
        boolean zJ = this.b.j();
        zzgp zzgpVar = this.b;
        if (!zJ) {
            return zzgpVar;
        }
        zzgpVar.D();
        return this.b;
    }

    public final void m() {
        if (this.b.j()) {
            return;
        }
        n();
    }

    public void n() {
        zzgp zzgpVarX = this.a.x();
        g(zzgpVarX, this.b);
        this.b = zzgpVarX;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final boolean q() {
        return zzgp.m(this.b, false);
    }
}
