package com.unity3d.ads.core.data.repository;

import defpackage.fk2;
import defpackage.hk2;
import defpackage.kg1;
import defpackage.qn;
import defpackage.rh0;
import gatewayprotocol.v1.OperativeEventRequestOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class OperativeEventRepository {
    private final kg1 _operativeEvents;
    private final fk2 operativeEvents;

    public OperativeEventRepository() {
        kg1 kg1VarA = hk2.a(10, 10, qn.b);
        this._operativeEvents = kg1VarA;
        this.operativeEvents = rh0.a(kg1VarA);
    }

    public final void addOperativeEvent(OperativeEventRequestOuterClass.OperativeEventRequest operativeEventRequest) {
        operativeEventRequest.getClass();
        this._operativeEvents.d(operativeEventRequest);
    }

    public final fk2 getOperativeEvents() {
        return this.operativeEvents;
    }
}
