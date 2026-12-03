package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.android.gms.ads.RequestConfiguration;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lc3 {
    public final SharedPreferences a;
    public final pi3 b = new pi3();

    public lc3(Context context) {
        this.a = context.getSharedPreferences("odt_storage", 0);
    }

    public final String a() throws JSONException {
        String string = this.a.getString("odt", null);
        if (TextUtils.isEmpty(string)) {
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            String string2 = jSONArray.getString(0);
            return this.b.b(jSONArray.getString(1), Base64.decode(string2, 0));
        } catch (IOException e) {
            e = e;
            tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_EXTRACT_ENCRYPTED_DATA));
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        } catch (InvalidAlgorithmParameterException e2) {
            e = e2;
            tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_EXTRACT_ENCRYPTED_DATA));
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        } catch (InvalidKeyException e3) {
            e = e3;
            tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_EXTRACT_ENCRYPTED_DATA));
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        } catch (NoSuchAlgorithmException e4) {
            e = e4;
            tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_EXTRACT_ENCRYPTED_DATA));
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        } catch (NoSuchPaddingException e5) {
            e = e5;
            tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_EXTRACT_ENCRYPTED_DATA));
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        } catch (JSONException e6) {
            e = e6;
            tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_EXTRACT_ENCRYPTED_DATA));
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        } catch (Exception e7) {
            tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e7, ni3.FAILED_EXTRACT_ENCRYPTED_DATA));
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
    }

    public final void b(String str) {
        try {
            Pair pairA = this.b.a(str);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(pairA.first).put(pairA.second);
            this.a.edit().putString("odt", jSONArray.toString()).apply();
        } catch (IOException e) {
            e = e;
            tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_STORE_ENCRYPTED_DATA));
        } catch (InvalidAlgorithmParameterException e2) {
            e = e2;
            tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_STORE_ENCRYPTED_DATA));
        } catch (InvalidKeyException e3) {
            e = e3;
            tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_STORE_ENCRYPTED_DATA));
        } catch (NoSuchAlgorithmException e4) {
            e = e4;
            tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_STORE_ENCRYPTED_DATA));
        } catch (NoSuchPaddingException e5) {
            e = e5;
            tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e, ni3.FAILED_STORE_ENCRYPTED_DATA));
        } catch (Exception e6) {
            tf3.b(zj3.ENCRYPTION_EXCEPTION, ic3.a(e6, ni3.FAILED_STORE_ENCRYPTED_DATA));
        }
    }
}
