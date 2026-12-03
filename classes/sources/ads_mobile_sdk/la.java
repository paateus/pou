package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class la extends vz0.a implements ea4 {
    public la() {
        super(jm.DEFAULT_INSTANCE);
    }

    public final Map A() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(((jm) this.b).admobSignalAdapterConfigs_));
    }

    public final List B() {
        return Collections.unmodifiableList(((jm) this.b).loggingOnlyExperimentIds_);
    }

    public final Map C() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(((jm) this.b).signalAdapterConfigs_));
    }

    public final void D() {
        d();
        jm jmVar = (jm) this.b;
        jmVar.bitField0_ |= 1;
        jmVar.appSettingsVersion_ = 2;
    }

    public final void h(long j) {
        d();
        jm jmVar = (jm) this.b;
        jmVar.bitField0_ |= 4;
        jmVar.lastUpdateTimeMs_ = j;
    }

    public final void i(String str) {
        d();
        ((jm) this.b).b(str);
    }

    public final void j(ArrayList arrayList) {
        d();
        jm jmVar = (jm) this.b;
        yh1.e eVar = jmVar.loggingOnlyExperimentIds_;
        if (!eVar.b()) {
            jmVar.loggingOnlyExperimentIds_ = vz0.a(eVar);
        }
        f.a(arrayList, jmVar.loggingOnlyExperimentIds_);
    }

    public final void l(LinkedHashMap linkedHashMap) {
        d();
        jm jmVar = (jm) this.b;
        if (!jmVar.adManagerSignalAdapterConfigs_.d()) {
            jmVar.adManagerSignalAdapterConfigs_ = jmVar.adManagerSignalAdapterConfigs_.f();
        }
        jmVar.adManagerSignalAdapterConfigs_.putAll(linkedHashMap);
    }

    public final void m(long j) {
        d();
        jm jmVar = (jm) this.b;
        jmVar.bitField0_ |= 8;
        jmVar.serverCacheTtlSecs_ = j;
    }

    public final void n(String str) {
        d();
        ((jm) this.b).c(str);
    }

    public final void p(LinkedHashMap linkedHashMap) {
        d();
        jm jmVar = (jm) this.b;
        if (!jmVar.adUnitAndFormatToMediationConfigs_.d()) {
            jmVar.adUnitAndFormatToMediationConfigs_ = jmVar.adUnitAndFormatToMediationConfigs_.f();
        }
        jmVar.adUnitAndFormatToMediationConfigs_.putAll(linkedHashMap);
    }

    public final void q(LinkedHashMap linkedHashMap) {
        d();
        jm jmVar = (jm) this.b;
        if (!jmVar.adUnitAndFormatToRequestSignals_.d()) {
            jmVar.adUnitAndFormatToRequestSignals_ = jmVar.adUnitAndFormatToRequestSignals_.f();
        }
        jmVar.adUnitAndFormatToRequestSignals_.putAll(linkedHashMap);
    }

    public final void r(LinkedHashMap linkedHashMap) {
        d();
        jm jmVar = (jm) this.b;
        if (!jmVar.adUnitPatterns_.d()) {
            jmVar.adUnitPatterns_ = jmVar.adUnitPatterns_.f();
        }
        jmVar.adUnitPatterns_.putAll(linkedHashMap);
    }

    public final void s(LinkedHashMap linkedHashMap) {
        d();
        jm jmVar = (jm) this.b;
        if (!jmVar.adapterInitializationConfigs_.d()) {
            jmVar.adapterInitializationConfigs_ = jmVar.adapterInitializationConfigs_.f();
        }
        jmVar.adapterInitializationConfigs_.putAll(linkedHashMap);
    }

    public final void t(LinkedHashMap linkedHashMap) {
        d();
        jm jmVar = (jm) this.b;
        if (!jmVar.admobSignalAdapterConfigs_.d()) {
            jmVar.admobSignalAdapterConfigs_ = jmVar.admobSignalAdapterConfigs_.f();
        }
        jmVar.admobSignalAdapterConfigs_.putAll(linkedHashMap);
    }

    public final void u(LinkedHashMap linkedHashMap) {
        d();
        jm jmVar = (jm) this.b;
        if (!jmVar.signalAdapterConfigs_.d()) {
            jmVar.signalAdapterConfigs_ = jmVar.signalAdapterConfigs_.f();
        }
        jmVar.signalAdapterConfigs_.putAll(linkedHashMap);
    }

    public final Map v() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(((jm) this.b).adManagerSignalAdapterConfigs_));
    }

    public final Map w() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(((jm) this.b).adUnitAndFormatToMediationConfigs_));
    }

    public final Map x() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(((jm) this.b).adUnitAndFormatToRequestSignals_));
    }

    public final Map y() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(((jm) this.b).adUnitPatterns_));
    }

    public final Map z() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(((jm) this.b).adapterInitializationConfigs_));
    }
}
