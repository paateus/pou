package ads_mobile_sdk;

import android.util.Base64;
import defpackage.ja4;
import defpackage.la4;
import defpackage.ng4;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class at {
    public final ex0 a;

    public at(ex0 ex0Var) {
        ex0Var.getClass();
        this.a = ex0Var;
    }

    public final ja4 a(String str) {
        ja4 j01Var;
        ja4 m01Var;
        SecretKey secretKeyGenerateKey;
        byte[] encoded;
        str.getClass();
        s11 s11Var = s11.CUI_NAME_BLOB_ENCRYPTION;
        WeakHashMap weakHashMap = hs3.a;
        rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
        try {
            try {
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
                keyGenerator.init(128);
                secretKeyGenerateKey = keyGenerator.generateKey();
                encoded = secretKeyGenerateKey.getEncoded();
            } catch (Exception e) {
                j01Var = new j01(e, null, null, 6);
            }
            if (encoded == null || encoded.length != 16) {
                m01Var = new m01("Encoded symmetric key had unexected length: " + (encoded != null ? Integer.valueOf(encoded.length) : null));
            } else {
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7PADDING");
                cipher.init(1, secretKeyGenerateKey);
                byte[] iv = cipher.getIV();
                if (iv.length != 16) {
                    m01Var = new m01("iv had unexpected length: " + iv.length);
                } else {
                    byte[] bArrDoFinal = cipher.doFinal(as2.w(str));
                    KeyGenerator keyGenerator2 = KeyGenerator.getInstance("HmacSHA1");
                    keyGenerator2.init(128);
                    SecretKey secretKeyGenerateKey2 = keyGenerator2.generateKey();
                    byte[] encoded2 = secretKeyGenerateKey2.getEncoded();
                    if (encoded2 == null || encoded2.length != 16) {
                        m01Var = new m01("Hmac is unexpected size: " + (encoded2 != null ? Integer.valueOf(encoded2.length) : null));
                    } else {
                        byte[] bArrB = ng4.b(encoded, encoded2);
                        if (bArrB == null) {
                            m01Var = new m01("Unable to compute sha1 of symmetric key.");
                        } else {
                            byte[] iv2 = cipher.getIV();
                            iv2.getClass();
                            byte[] bArrP = mj.p(bArrB, iv2);
                            bArrDoFinal.getClass();
                            byte[] bArrP2 = mj.p(bArrP, bArrDoFinal);
                            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(this.a.r(), 8)));
                            Cipher cipher2 = Cipher.getInstance("RSA/None/OAEPwithSHA-1andMGF1Padding");
                            cipher2.init(1, publicKeyGeneratePublic);
                            byte[] bArrDoFinal2 = cipher2.doFinal(((is1) is1.v().i(du.a(encoded)).h(du.a(encoded2)).j().b()).c());
                            byte[] bArrDecode = Base64.decode(this.a.s(), 11);
                            if (bArrDecode.length != 5) {
                                j01Var = new m01("sha1 has of public key has unexpected size: " + bArrDecode.length + "}");
                            } else {
                                bArrDoFinal2.getClass();
                                j01Var = new q01(Base64.encodeToString(mj.p(mj.p(mj.p(bArrDecode, bArrDoFinal2), bArrP2), ng4.a(secretKeyGenerateKey2, bArrP2)), 11));
                            }
                            m01Var = j01Var;
                        }
                    }
                }
            }
            if (m01Var instanceof i01) {
                xs3.a((i01) m01Var, false);
            }
            fu.a(rr3VarA, (Throwable) null);
            return m01Var;
        } catch (Throwable th) {
            try {
                rr3VarA.b(th);
                if (th instanceof la4) {
                    throw th;
                }
                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                    rr3VarA.a(th);
                }
                if (th instanceof dw2) {
                    throw new i21((dw2) th);
                }
                if (th instanceof CancellationException) {
                    throw new wz0(th);
                }
                if (th instanceof w01) {
                    throw th;
                }
                throw new b01(th);
            } finally {
            }
        }
    }
}
