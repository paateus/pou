package com.unity3d.ads.core.domain.capability;

import com.google.protobuf.kotlin.DslList;
import com.unity3d.ads.core.domain.capability.AndroidGatherQuickCapabilities;
import defpackage.bw;
import defpackage.i81;
import defpackage.lm0;
import defpackage.yv;
import gatewayprotocol.v1.InitializationRequestOuterClass;
import gatewayprotocol.v1.QuickCapabilitiesKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidGatherQuickCapabilities implements GatherQuickCapabilities {
    private final g81 capabilities$delegate;
    private final List<CapabilitiesChecker> checkers;

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidGatherQuickCapabilities(List<? extends CapabilitiesChecker> list) {
        list.getClass();
        this.checkers = list;
        this.capabilities$delegate = i81.a(new lm0() { // from class: d8
            @Override // defpackage.lm0
            public final Object invoke() {
                return AndroidGatherQuickCapabilities.a(this.a);
            }
        });
    }

    public static InitializationRequestOuterClass.QuickCapabilities.Android a(AndroidGatherQuickCapabilities androidGatherQuickCapabilities) {
        QuickCapabilitiesKt quickCapabilitiesKt = QuickCapabilitiesKt.INSTANCE;
        QuickCapabilitiesKt.AndroidKt.Dsl.Companion companion = QuickCapabilitiesKt.AndroidKt.Dsl.Companion;
        InitializationRequestOuterClass.QuickCapabilities.Android.Builder builderNewBuilder = InitializationRequestOuterClass.QuickCapabilities.Android.newBuilder();
        builderNewBuilder.getClass();
        QuickCapabilitiesKt.AndroidKt.Dsl dsl_create = companion._create(builderNewBuilder);
        DslList capabilities = dsl_create.getCapabilities();
        List<CapabilitiesChecker> list = androidGatherQuickCapabilities.checkers;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            yv.B(arrayList, ((CapabilitiesChecker) it.next()).invoke());
        }
        dsl_create.addAllCapabilities(capabilities, bw.Q(arrayList));
        return dsl_create._build();
    }

    private final InitializationRequestOuterClass.QuickCapabilities.Android getCapabilities() {
        return (InitializationRequestOuterClass.QuickCapabilities.Android) this.capabilities$delegate.getValue();
    }

    @Override // com.unity3d.ads.core.domain.capability.GatherQuickCapabilities
    public InitializationRequestOuterClass.QuickCapabilities.Android invoke() {
        return getCapabilities();
    }
}
