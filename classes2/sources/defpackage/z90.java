package defpackage;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.hybrid.EciesPrivateKey;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.subtle.EciesAeadHkdfHybridDecrypt;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final /* synthetic */ class z90 implements PrimitiveConstructor.PrimitiveConstructionFunction {
    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object a(Key key) {
        return EciesAeadHkdfHybridDecrypt.a((EciesPrivateKey) key);
    }
}
