package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sh extends vz0.a implements ea4 {
    public sh() {
        super(a21.DEFAULT_INSTANCE);
    }

    public final void A(kk2 kk2Var) {
        d();
        ((a21) this.b).a(kk2Var);
    }

    public final void A0(int i) {
        d();
        ((a21) this.b).sequenceNumber_ = i;
    }

    public final void B(lv lvVar) {
        d();
        ((a21) this.b).a(lvVar);
    }

    public final void B0(long j) {
        d();
        ((a21) this.b).timeSinceSdkInitStartMillis_ = j;
    }

    public final void C(mm0 mm0Var) {
        d();
        a21 a21Var = (a21) this.b;
        a21Var.getClass();
        a21Var.deviceAdvertisedMemTier_ = mm0Var.getNumber();
    }

    public final void C0(String str) {
        d();
        ((a21) this.b).j(str);
    }

    public final void D(nm0 nm0Var) {
        d();
        a21 a21Var = (a21) this.b;
        a21Var.getClass();
        a21Var.deviceAvailableMemoryTier_ = nm0Var.getNumber();
    }

    public final void D0() {
        v11 v11Var = v11.OS_ANDROID;
        d();
        a21 a21Var = (a21) this.b;
        a21Var.getClass();
        a21Var.os_ = v11Var.getNumber();
    }

    public final void E(nm2 nm2Var) {
        d();
        ((a21) this.b).a(nm2Var);
    }

    public final void E0(int i) {
        d();
        ((a21) this.b).targetVersion_ = i;
    }

    public final void F(om0 om0Var) {
        d();
        a21 a21Var = (a21) this.b;
        a21Var.getClass();
        a21Var.deviceAvailableProcessorTier_ = om0Var.getNumber();
    }

    public final void F0(long j) {
        d();
        ((a21) this.b).traceDepth_ = j;
    }

    public final void G(on3 on3Var) {
        d();
        ((a21) this.b).a(on3Var);
    }

    public final void G0(String str) {
        d();
        ((a21) this.b).k(str);
    }

    public final void H(q11 q11Var) {
        d();
        a21 a21Var = (a21) this.b;
        a21Var.getClass();
        a21Var.cachedSignalState_ = q11Var.getNumber();
    }

    public final void H0(long j) {
        d();
        ((a21) this.b).traceId_ = j;
    }

    public final void I(qx1 qx1Var) {
        d();
        ((a21) this.b).a(qx1Var);
    }

    public final void I0(String str) {
        d();
        ((a21) this.b).l(str);
    }

    public final void J(r11 r11Var) {
        d();
        a21 a21Var = (a21) this.b;
        a21Var.getClass();
        a21Var.contentProviderType_ = r11Var.getNumber();
    }

    public final void J0(String str) {
        d();
        ((a21) this.b).m(str);
    }

    public final void K(s11 s11Var) {
        d();
        a21 a21Var = (a21) this.b;
        a21Var.getClass();
        a21Var.name_ = s11Var.getNumber();
    }

    public final void K0(String str) {
        d();
        ((a21) this.b).n(str);
    }

    public final void L0(String str) {
        d();
        ((a21) this.b).o(str);
    }

    public final void M(t11 t11Var) {
        d();
        a21 a21Var = (a21) this.b;
        a21Var.getClass();
        a21Var.format_ = t11Var.getNumber();
    }

    public final void M0(String str) {
        d();
        ((a21) this.b).p(str);
    }

    public final void N(u11 u11Var) {
        d();
        a21 a21Var = (a21) this.b;
        a21Var.getClass();
        a21Var.gmsgName_ = u11Var.getNumber();
    }

    public final void N0(String str) {
        d();
        ((a21) this.b).q(str);
    }

    public final void O(u61 u61Var) {
        d();
        ((a21) this.b).a(u61Var);
    }

    public final void O0(String str) {
        d();
        ((a21) this.b).r(str);
    }

    public final void P(vb2 vb2Var) {
        d();
        ((a21) this.b).a(vb2Var);
    }

    public final void P0(String str) {
        d();
        ((a21) this.b).s(str);
    }

    public final void Q(w11 w11Var) {
        d();
        a21 a21Var = (a21) this.b;
        a21Var.getClass();
        a21Var.processState_ = w11Var.getNumber();
    }

    public final void Q0(String str) {
        d();
        ((a21) this.b).t(str);
    }

    public final void R(wt2 wt2Var) {
        d();
        ((a21) this.b).a(wt2Var);
    }

    public final void R0(String str) {
        d();
        ((a21) this.b).u(str);
    }

    public final void S(x11 x11Var) {
        d();
        a21 a21Var = (a21) this.b;
        a21Var.getClass();
        a21Var.scarRequestType_ = x11Var.getNumber();
    }

    public final void S0(String str) {
        d();
        ((a21) this.b).v(str);
    }

    public final void T(y11 y11Var) {
        d();
        a21 a21Var = (a21) this.b;
        a21Var.getClass();
        a21Var.signalId_ = y11Var.getNumber();
    }

    public final void T0(String str) {
        d();
        ((a21) this.b).w(str);
    }

    public final void U(String str) {
        d();
        ((a21) this.b).b(str);
    }

    public final void U0(String str) {
        d();
        ((a21) this.b).x(str);
    }

    public final void V(ArrayList arrayList) {
        d();
        a21 a21Var = (a21) this.b;
        yh1.e eVar = a21Var.experimentId_;
        if (!eVar.b()) {
            a21Var.experimentId_ = vz0.a(eVar);
        }
        f.a(arrayList, a21Var.experimentId_);
    }

    public final void V0(String str) {
        d();
        ((a21) this.b).y(str);
    }

    public final void W(boolean z) {
        d();
        ((a21) this.b).hadCachedFlags_ = z;
    }

    public final void W0(String str) {
        d();
        ((a21) this.b).z(str);
    }

    public final void X(int i) {
        d();
        ((a21) this.b).customTabsNavigationEvent_ = i;
    }

    public final void X0(String str) {
        d();
        ((a21) this.b).A(str);
    }

    public final void Y(long j) {
        d();
        ((a21) this.b).cpuTimeMillis_ = j;
    }

    public final void Z(String str) {
        d();
        ((a21) this.b).c(str);
    }

    public final void a0(boolean z) {
        d();
        ((a21) this.b).isAsyncAdResponse_ = z;
    }

    public final void b0(int i) {
        d();
        ((a21) this.b).liveWebviewCount_ = i;
    }

    public final void c0(long j) {
        d();
        ((a21) this.b).deviceAdvertisedMemorySize_ = j;
    }

    public final void d0(String str) {
        d();
        ((a21) this.b).d(str);
    }

    public final void e0(boolean z) {
        d();
        ((a21) this.b).isFirstSessionAfterInstall_ = z;
    }

    public final void f0(int i) {
        d();
        ((a21) this.b).mediationChainLength_ = i;
    }

    public final void g0(long j) {
        d();
        ((a21) this.b).latencyMillis_ = j;
    }

    public final void h(String str) {
        d();
        ((a21) this.b).B(str);
    }

    public final void h0(String str) {
        d();
        ((a21) this.b).e(str);
    }

    public final void i(String str) {
        d();
        ((a21) this.b).C(str);
    }

    public final void i0(boolean z) {
        d();
        ((a21) this.b).isHtmlResponse_ = z;
    }

    public final void j(String str) {
        d();
        ((a21) this.b).D(str);
    }

    public final void j0(int i) {
        d();
        ((a21) this.b).networkType_ = i;
    }

    public final void k0(long j) {
        d();
        ((a21) this.b).parentTraceId_ = j;
    }

    public final void l(String str) {
        d();
        ((a21) this.b).E(str);
    }

    public final void l0(String str) {
        d();
        ((a21) this.b).f(str);
    }

    public final void m(String str) {
        d();
        ((a21) this.b).F(str);
    }

    public final void m0(boolean z) {
        d();
        ((a21) this.b).skipUninitializedAdapters_ = z;
    }

    public final void n(int i) {
        d();
        ((a21) this.b).adConfigurationIndex_ = i;
    }

    public final void n0(int i) {
        d();
        ((a21) this.b).networkTypeCoarse_ = i;
    }

    public final void o0(long j) {
        d();
        ((a21) this.b).samplingDenominator_ = j;
    }

    public final void p(long j) {
        d();
        ((a21) this.b).childCpuTimeMillis_ = j;
    }

    public final void p0(String str) {
        d();
        ((a21) this.b).g(str);
    }

    public final void q(ar2 ar2Var) {
        d();
        ((a21) this.b).a(ar2Var);
    }

    public final void q0(boolean z) {
        d();
        ((a21) this.b).success_ = z;
    }

    public final void r(cs1 cs1Var) {
        d();
        ((a21) this.b).a(cs1Var);
    }

    public final void r0(int i) {
        d();
        ((a21) this.b).previousAppExitReason_ = i;
    }

    public final void s(ea3 ea3Var) {
        d();
        ((a21) this.b).a(ea3Var);
    }

    public final void s0(long j) {
        d();
        ((a21) this.b).startTimeMillis_ = j;
    }

    public final void t(ep2 ep2Var) {
        d();
        ((a21) this.b).a(ep2Var);
    }

    public final void t0(String str) {
        d();
        ((a21) this.b).h(str);
    }

    public final void u(gf3 gf3Var) {
        d();
        ((a21) this.b).a(gf3Var);
    }

    public final void u0(boolean z) {
        d();
        ((a21) this.b).wereCachedFlagsReset_ = z;
    }

    public final void v(hv hvVar) {
        d();
        ((a21) this.b).a(hvVar);
    }

    public final List v0() {
        return Collections.unmodifiableList(((a21) this.b).experimentId_);
    }

    public final void w(hz3 hz3Var) {
        d();
        ((a21) this.b).a(hz3Var);
    }

    public final void w0(int i) {
        d();
        ((a21) this.b).previousAppExitSignal_ = i;
    }

    public final void x(ie ieVar) {
        d();
        ((a21) this.b).a(ieVar);
    }

    public final void x0(long j) {
        d();
        ((a21) this.b).timeSinceSdkInitCompleteMillis_ = j;
    }

    public final void y(k51 k51Var) {
        d();
        ((a21) this.b).a(k51Var);
    }

    public final void y0(String str) {
        d();
        ((a21) this.b).i(str);
    }

    public final void z(kh1 kh1Var) {
        d();
        ((a21) this.b).a(kh1Var);
    }

    public final String z0() {
        return ((a21) this.b).topException_;
    }
}
