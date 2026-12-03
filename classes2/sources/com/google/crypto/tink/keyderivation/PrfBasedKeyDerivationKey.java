package com.google.crypto.tink.keyderivation;

import com.google.crypto.tink.prf.PrfKey;
import com.google.crypto.tink.prf.PrfParameters;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class PrfBasedKeyDerivationKey extends KeyDerivationKey {
    public final PrfBasedKeyDerivationParameters a;
    public final PrfKey b;
    public final Integer c;

    public PrfBasedKeyDerivationKey(PrfBasedKeyDerivationParameters prfBasedKeyDerivationParameters, PrfKey prfKey, Integer num) {
        this.a = prfBasedKeyDerivationParameters;
        this.b = prfKey;
        this.c = num;
    }

    public static PrfBasedKeyDerivationKey d(PrfBasedKeyDerivationParameters prfBasedKeyDerivationParameters, PrfKey prfKey, Integer num) throws GeneralSecurityException {
        if (!prfBasedKeyDerivationParameters.d().equals(prfKey.b())) {
            StringBuilder sb = new StringBuilder("PrfParameters of passed in PrfBasedKeyDerivationParameters and passed in prfKey parameters object must match. DerivationParameters gave: ");
            sb.append(prfBasedKeyDerivationParameters.d());
            PrfParameters prfParametersB = prfKey.b();
            sb.append(", key gives: ");
            sb.append(prfParametersB);
            throw new GeneralSecurityException(sb.toString());
        }
        if (prfBasedKeyDerivationParameters.b().a() && num == null) {
            av3.a("Derived key has an ID requirement, but no idRequirement was passed in on creation of this key");
            return null;
        }
        if (prfBasedKeyDerivationParameters.b().a() || num == null) {
            return new PrfBasedKeyDerivationKey(prfBasedKeyDerivationParameters, prfKey, num);
        }
        av3.a("Derived key has no ID requirement, but idRequirement was passed in on creation of this key");
        return null;
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.c;
    }

    @Override // com.google.crypto.tink.keyderivation.KeyDerivationKey
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public PrfBasedKeyDerivationParameters b() {
        return this.a;
    }

    public PrfKey f() {
        return this.b;
    }
}
