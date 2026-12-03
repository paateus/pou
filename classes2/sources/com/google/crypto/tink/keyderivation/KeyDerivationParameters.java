package com.google.crypto.tink.keyderivation;

import com.google.crypto.tink.Parameters;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class KeyDerivationParameters extends Parameters {
    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return b().a();
    }

    public abstract Parameters b();
}
