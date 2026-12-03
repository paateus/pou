package ads_mobile_sdk;

import android.util.Base64;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.KeysetHandle;
import com.google.crypto.tink.TinkProtoKeysetFormat;
import com.google.crypto.tink.aead.AeadConfig;
import com.google.crypto.tink.aead.PredefinedAeadParameters;
import defpackage.ja4;
import defpackage.la4;
import defpackage.z94;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p70 extends nc1 {
    public final o20 c;
    public final g83 d;
    public final z94 e;
    public final ex0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p70(o20 o20Var, g83 g83Var, z94 z94Var, ex0 ex0Var) {
        super((s11) null, 3);
        o20Var.getClass();
        g83Var.getClass();
        z94Var.getClass();
        ex0Var.getClass();
        this.c = o20Var;
        this.d = g83Var;
        this.e = z94Var;
        this.f = ex0Var;
    }

    public final ja4 g() {
        try {
            try {
                ex0 ex0Var = this.f;
                ex0Var.getClass();
                if (!((Boolean) ex0Var.a("gads:block_init_on_crypto:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                    try {
                        AeadConfig.c();
                    } catch (GeneralSecurityException e) {
                        ((as3) this.e).a("CryptoUtil: AeadConfig.register()", (Throwable) e);
                    }
                }
                byte[] bArrEncode = Base64.encode(TinkProtoKeysetFormat.a(KeysetHandle.o(PredefinedAeadParameters.a), InsecureSecretKeyAccess.a()), 11);
                bArrEncode.getClass();
                return new q01(new String(bArrEncode, defpackage.zs.b));
            } catch (GeneralSecurityException e2) {
                ((as3) this.e).a("CryptoUtils.generateKey", (Throwable) e2);
                return new j01(e2, null, null, 6);
            }
        } catch (IOException e3) {
            ((as3) this.e).a("CryptoUtils.generateKey", (Throwable) e3);
            return new j01(e3, null, null, 6);
        }
    }

    public final void i() {
        g83 g83Var = this.d;
        s11 s11Var = s11.CUI_NAME_SDKINIT_INIT_CRYPTO;
        List listL = tv.l();
        ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
        if (hs3.b().a == null) {
            tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
            try {
                try {
                    AeadConfig.c();
                } catch (GeneralSecurityException e) {
                    ((as3) this.e).a("CryptoUtil: AeadConfig.register()", (Throwable) e);
                }
                j03 j03Var = j03.a;
                fu.a(tu2VarA, (Throwable) null);
                return;
            } catch (Throwable th) {
                try {
                    tu2VarA.b(th);
                    if (th instanceof la4) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        tu2VarA.a(th);
                    }
                    if (th instanceof dw2) {
                        throw new i21((dw2) th);
                    }
                    if (th instanceof CancellationException) {
                        throw new wz0(th);
                    }
                    if (!(th instanceof w01)) {
                        throw new b01(th);
                    }
                    throw th;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        fu.a(tu2VarA, th2);
                        throw th3;
                    }
                }
            }
        }
        rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
        try {
            try {
                AeadConfig.c();
            } catch (Throwable th4) {
                try {
                    rr3VarA.b(th4);
                    if (th4 instanceof la4) {
                        throw th4;
                    }
                    if (!(th4 instanceof dw2) && !(th4 instanceof CancellationException)) {
                        rr3VarA.a(th4);
                    }
                    if (th4 instanceof dw2) {
                        throw new i21((dw2) th4);
                    }
                    if (th4 instanceof CancellationException) {
                        throw new wz0(th4);
                    }
                    if (!(th4 instanceof w01)) {
                        throw new b01(th4);
                    }
                    throw th4;
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        fu.a(rr3VarA, th5);
                        throw th6;
                    }
                }
            }
        } catch (GeneralSecurityException e2) {
            ((as3) this.e).a("CryptoUtil: AeadConfig.register()", (Throwable) e2);
        }
        j03 j03Var2 = j03.a;
        fu.a(rr3VarA, (Throwable) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ads_mobile_sdk.nc1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(r10 r10Var) {
        n70 n70Var;
        if (r10Var instanceof n70) {
            n70Var = (n70) r10Var;
            int i = n70Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                n70Var.d = i - Integer.MIN_VALUE;
            } else {
                n70Var = new n70(this, r10Var);
            }
        }
        Object obj = n70Var.b;
        Object objF = xz0.f();
        int i2 = n70Var.d;
        if (i2 == 0) {
            n32.b(obj);
            ex0 ex0Var = this.f;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:block_init_on_crypto:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                i();
                return new q01(j03.a);
            }
            n70Var.a = this;
            n70Var.d = 1;
            if (ub3.a(n70Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = n70Var.a;
            n32.b(obj);
        }
        o20 o20Var = this.c;
        o70 o70Var = new o70(this, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(o70Var, null), 2, (Object) null);
        return new q01(j03.a);
    }
}
