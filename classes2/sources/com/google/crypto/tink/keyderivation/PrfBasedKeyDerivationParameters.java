package com.google.crypto.tink.keyderivation;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.prf.PrfParameters;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class PrfBasedKeyDerivationParameters extends KeyDerivationParameters {
    public final PrfParameters a;
    public final Parameters b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder {
        public PrfParameters a = null;
        public Parameters b = null;

        public PrfBasedKeyDerivationParameters a() throws GeneralSecurityException {
            PrfParameters prfParameters = this.a;
            if (prfParameters == null) {
                av3.a("PrfParameters must be set.");
                return null;
            }
            Parameters parameters = this.b;
            if (parameters != null) {
                return new PrfBasedKeyDerivationParameters(prfParameters, parameters);
            }
            av3.a("DerivedKeyParameters must be set.");
            return null;
        }

        public Builder b(Parameters parameters) {
            this.b = parameters;
            return this;
        }

        public Builder c(PrfParameters prfParameters) {
            this.a = prfParameters;
            return this;
        }
    }

    public PrfBasedKeyDerivationParameters(PrfParameters prfParameters, Parameters parameters) {
        this.a = prfParameters;
        this.b = parameters;
    }

    public static Builder c() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.keyderivation.KeyDerivationParameters
    public Parameters b() {
        return this.b;
    }

    public PrfParameters d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PrfBasedKeyDerivationParameters)) {
            return false;
        }
        PrfBasedKeyDerivationParameters prfBasedKeyDerivationParameters = (PrfBasedKeyDerivationParameters) obj;
        return prfBasedKeyDerivationParameters.d().equals(d()) && prfBasedKeyDerivationParameters.b().equals(b());
    }

    public int hashCode() {
        return Objects.hash(PrfBasedKeyDerivationParameters.class, this.a, this.b);
    }

    public String toString() {
        return String.format("PrfBasedKeyDerivationParameters(%s, %s)", this.a, this.b);
    }
}
