package defpackage;

import ads_mobile_sdk.o30;
import ads_mobile_sdk.yr;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wc4 extends yr {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc4(md4 md4Var) {
        super(md4Var);
        md4Var.getClass();
    }

    public static JsonObject b(String str, o30 o30Var) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.B("bk", str);
        jsonObject.B("sk", str);
        jsonObject.z("type", Integer.valueOf(o30Var.a));
        return jsonObject;
    }

    public final String f() {
        JsonArray jsonArray = new JsonArray();
        o30 o30Var = o30.b;
        JsonObject jsonObject = new JsonObject();
        jsonObject.B("consent_key", "gad_has_consent_for_cookies");
        jsonObject.B("consent_value_match", "0");
        jsonObject.z("consent_value_type", 1);
        jsonArray.x(jsonObject);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.B("consent_key", "IABTCF_gdprApplies");
        jsonObject2.B("consent_value_match", "1");
        jsonObject2.z("consent_value_type", 1);
        jsonArray.x(jsonObject2);
        j03 j03Var = j03.a;
        String string = jsonArray.toString();
        string.getClass();
        string.getClass();
        return (String) a("gads:full_consent_check_map", string, yr.o);
    }

    public final String g() {
        JsonArray jsonArray = new JsonArray();
        o30 o30Var = o30.b;
        jsonArray.x(b("IABTCF_AddtlConsent", o30Var));
        jsonArray.x(b("IABConsent_CMPPresent", o30.d));
        o30 o30Var2 = o30.c;
        jsonArray.x(b("IABTCF_CmpSdkID", o30Var2));
        jsonArray.x(b("IABConsent_ConsentString", o30Var));
        jsonArray.x(b("IABTCF_gdprApplies", o30Var2));
        jsonArray.x(b("IABGPP_HDR_GppString", o30Var));
        jsonArray.x(b("IABGPP_GppSID", o30Var));
        jsonArray.x(b("gad_has_consent_for_cookies", o30Var2));
        jsonArray.x(b("IABConsent_ParsedPurposeConsents", o30Var));
        jsonArray.x(b("personalized_ad_status", o30Var));
        jsonArray.x(b("IABTCF_PolicyVersion", o30Var2));
        jsonArray.x(b("IABUSPrivacy_String", o30Var));
        jsonArray.x(b("IABTCF_PurposeConsents", o30Var));
        jsonArray.x(b("gad_rdp", o30Var2));
        jsonArray.x(b("IABConsent_SubjectToGDPR", o30Var));
        jsonArray.x(b("IABTCF_TCString", o30Var));
        jsonArray.x(b("IABConsent_ParsedVendorConsents", o30Var));
        jsonArray.x(b("UMP_eids", o30Var));
        j03 j03Var = j03.a;
        String string = jsonArray.toString();
        string.getClass();
        string.getClass();
        return (String) a("gads:sp:json_string", string, yr.o);
    }
}
