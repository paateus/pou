package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k1 extends vz0.a implements ea4 {
    public k1() {
        super(e11.DEFAULT_INSTANCE);
    }

    public final void A(boolean z) {
        d();
        ((e11) this.b).trapped_ = z;
    }

    public final void B(int i) {
        d();
        ((e11) this.b).liveWebviewCount_ = i;
    }

    public final void C(long j) {
        d();
        ((e11) this.b).samplingDenominator_ = j;
    }

    public final void D(String str) {
        d();
        ((e11) this.b).d(str);
    }

    public final void E(int i) {
        d();
        ((e11) this.b).mediationChainLength_ = i;
    }

    public final void F(long j) {
        d();
        ((e11) this.b).thresholdMemoryBytes_ = j;
    }

    public final void G(String str) {
        d();
        ((e11) this.b).e(str);
    }

    public final void H(int i) {
        d();
        ((e11) this.b).targetVersion_ = i;
    }

    public final void I(long j) {
        d();
        ((e11) this.b).timeMsec_ = j;
    }

    public final void J(String str) {
        d();
        ((e11) this.b).f(str);
    }

    public final void K(int i) {
        d();
        ((e11) this.b).totalCpu_ = i;
    }

    public final void M(long j) {
        d();
        ((e11) this.b).totalMemoryBytes_ = j;
    }

    public final void N(String str) {
        d();
        ((e11) this.b).g(str);
    }

    public final void O(String str) {
        d();
        ((e11) this.b).h(str);
    }

    public final void P() {
        d();
        e11 e11Var = (e11) this.b;
        e11Var.getClass();
        e11Var.activeCuiStack_ = vz0.i();
    }

    public final void Q(String str) {
        d();
        ((e11) this.b).i(str);
    }

    public final List R() {
        e11 e11Var = (e11) this.b;
        e11Var.getClass();
        return new yh1.d(e11Var.activeCuiStack_, e11.activeCuiStack_converter_);
    }

    public final void S(String str) {
        d();
        ((e11) this.b).j(str);
    }

    public final List T() {
        return Collections.unmodifiableList(((e11) this.b).experimentId_);
    }

    public final void U(String str) {
        d();
        ((e11) this.b).k(str);
    }

    public final List V() {
        return Collections.unmodifiableList(((e11) this.b).loadedAdsStats_);
    }

    public final void W(String str) {
        d();
        ((e11) this.b).l(str);
    }

    public final List X() {
        return Collections.unmodifiableList(((e11) this.b).showingAdsStats_);
    }

    public final void Y(String str) {
        d();
        ((e11) this.b).m(str);
    }

    public final void Z(String str) {
        d();
        ((e11) this.b).n(str);
    }

    public final boolean a0() {
        return ((e11) this.b).trapped_;
    }

    public final void b0() {
        ot1 ot1Var = ot1.OS_ANDROID;
        d();
        e11 e11Var = (e11) this.b;
        e11Var.getClass();
        e11Var.os_ = ot1Var.getNumber();
    }

    public final void c0(String str) {
        d();
        ((e11) this.b).o(str);
    }

    public final void d0(String str) {
        d();
        ((e11) this.b).p(str);
    }

    public final void e0(String str) {
        d();
        ((e11) this.b).q(str);
    }

    public final void f0(String str) {
        d();
        ((e11) this.b).r(str);
    }

    public final void g0(String str) {
        d();
        ((e11) this.b).s(str);
    }

    public final void h(int i) {
        d();
        ((e11) this.b).displayHeight_ = i;
    }

    public final void h0(String str) {
        d();
        ((e11) this.b).t(str);
    }

    public final void i(long j) {
        d();
        ((e11) this.b).availableMemoryBytes_ = j;
    }

    public final void i0(String str) {
        d();
        ((e11) this.b).u(str);
    }

    public final void j(a11 a11Var) {
        d();
        ((e11) this.b).a(a11Var);
    }

    public final void j0(String str) {
        d();
        ((e11) this.b).v(str);
    }

    public final void k0(String str) {
        d();
        ((e11) this.b).w(str);
    }

    public final void l(lv lvVar) {
        d();
        ((e11) this.b).a(lvVar);
    }

    public final void l0(String str) {
        d();
        ((e11) this.b).x(str);
    }

    public final void m(mm0 mm0Var) {
        d();
        e11 e11Var = (e11) this.b;
        e11Var.getClass();
        e11Var.deviceAdvertisedMemTier_ = mm0Var.getNumber();
    }

    public final void m0(String str) {
        d();
        ((e11) this.b).y(str);
    }

    public final void n(mt1 mt1Var) {
        d();
        e11 e11Var = (e11) this.b;
        e11Var.getClass();
        e11Var.activeCui_ = mt1Var.getNumber();
    }

    public final void n0(String str) {
        d();
        ((e11) this.b).z(str);
    }

    public final void p(nm0 nm0Var) {
        d();
        e11 e11Var = (e11) this.b;
        e11Var.getClass();
        e11Var.deviceAvailableMemoryTier_ = nm0Var.getNumber();
    }

    public final void q(nt1 nt1Var) {
        d();
        e11 e11Var = (e11) this.b;
        e11Var.getClass();
        e11Var.format_ = nt1Var.getNumber();
    }

    public final void r(om0 om0Var) {
        d();
        e11 e11Var = (e11) this.b;
        e11Var.getClass();
        e11Var.deviceAvailableProcessorTier_ = om0Var.getNumber();
    }

    public final void s(String str) {
        d();
        ((e11) this.b).b(str);
    }

    public final void t(ArrayList arrayList) {
        d();
        e11 e11Var = (e11) this.b;
        yh1.c cVar = e11Var.activeCuiStack_;
        if (!cVar.b()) {
            e11Var.activeCuiStack_ = vz0.a(cVar);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e11Var.activeCuiStack_.b(((mt1) obj).getNumber());
        }
    }

    public final void u(boolean z) {
        d();
        ((e11) this.b).lowMemory_ = z;
    }

    public final void v(int i) {
        d();
        ((e11) this.b).displayWidth_ = i;
    }

    public final void w(long j) {
        d();
        ((e11) this.b).deviceAdvertisedMemorySize_ = j;
    }

    public final void x(a11 a11Var) {
        d();
        ((e11) this.b).b(a11Var);
    }

    public final void y(String str) {
        d();
        ((e11) this.b).c(str);
    }

    public final void z(ArrayList arrayList) {
        d();
        e11 e11Var = (e11) this.b;
        yh1.e eVar = e11Var.experimentId_;
        if (!eVar.b()) {
            e11Var.experimentId_ = vz0.a(eVar);
        }
        f.a(arrayList, e11Var.experimentId_);
    }
}
