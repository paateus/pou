package com.unity3d.ads.core.data.repository;

import defpackage.fk2;
import defpackage.hk2;
import defpackage.kg1;
import defpackage.qn;
import defpackage.rh0;
import gatewayprotocol.v1.TransactionEventRequestOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidTransactionEventRepository implements TransactionEventRepository {
    private final kg1 _transactionEvents;
    private final fk2 transactionEvents;

    public AndroidTransactionEventRepository() {
        kg1 kg1VarA = hk2.a(10, 10, qn.b);
        this._transactionEvents = kg1VarA;
        this.transactionEvents = rh0.a(kg1VarA);
    }

    @Override // com.unity3d.ads.core.data.repository.TransactionEventRepository
    public void addTransactionEvent(TransactionEventRequestOuterClass.TransactionEventRequest transactionEventRequest) {
        transactionEventRequest.getClass();
        this._transactionEvents.d(transactionEventRequest);
    }

    @Override // com.unity3d.ads.core.data.repository.TransactionEventRepository
    public fk2 getTransactionEvents() {
        return this.transactionEvents;
    }
}
