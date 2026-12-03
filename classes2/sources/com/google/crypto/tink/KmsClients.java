package com.google.crypto.tink;

import defpackage.i71;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class KmsClients {
    public static final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    private KmsClients() {
    }

    public static KmsClient a(String str) throws GeneralSecurityException {
        Iterator it = a.iterator();
        while (it.hasNext()) {
            KmsClient kmsClient = (KmsClient) it.next();
            if (kmsClient.a(str)) {
                return kmsClient;
            }
        }
        i71.a("No KMS client does support: ", str);
        return null;
    }
}
