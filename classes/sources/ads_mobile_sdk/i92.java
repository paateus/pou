package ads_mobile_sdk;

import android.content.Context;
import android.media.AudioManager;
import android.os.PowerManager;
import android.util.DisplayMetrics;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class i92 {
    public boolean a;
    public final boolean b;
    public final boolean c;
    public long d;
    public final String e;
    public ey3 f;

    public i92(boolean z, boolean z2, boolean z3, long j, String str, ey3 ey3Var) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = j;
        this.e = str;
        this.f = ey3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JsonObject a(Context context, String str, String str2, km kmVar) {
        float f;
        String str3;
        JsonObject jsonObject;
        context.getClass();
        str.getClass();
        str2.getClass();
        kmVar.getClass();
        JsonArray jsonArray = new JsonArray();
        PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
        ey3 ey3Var = this.f;
        if (ey3Var == null) {
            jsonObject = new JsonObject();
        } else {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.B("afmaVersion", str);
            jsonObject2.x("activeViewJSON", new JsonObject());
            jsonObject2.z("timestamp", Long.valueOf(this.d));
            jsonObject2.y("isNative", Boolean.TRUE);
            jsonObject2.B("adFormat", "native");
            jsonObject2.y("isMraid", Boolean.FALSE);
            jsonObject2.B("hashCode", str2);
            jsonObject2.y("isStopped", Boolean.valueOf(this.c));
            jsonObject2.y("isPaused", Boolean.valueOf(this.b));
            jsonObject2.y("isScreenOn", Boolean.valueOf(powerManager.isInteractive()));
            jsonObject2.y("appMuted", Boolean.valueOf(kmVar.d));
            jsonObject2.z("appVolume", Float.valueOf(kmVar.c));
            AudioManager audioManager = (AudioManager) context.getSystemService(AudioManager.class);
            if (audioManager == null) {
                f = 0.0f;
                jsonObject2.z("deviceVolume", Float.valueOf(f));
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                jsonObject2.z("windowVisibility", Integer.valueOf(ey3Var.c));
                jsonObject2.y("isAttachedToWindow", Boolean.valueOf(ey3Var.e));
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.z("top", Integer.valueOf(ey3Var.f.top));
                jsonObject3.z("bottom", Integer.valueOf(ey3Var.f.bottom));
                jsonObject3.z("left", Integer.valueOf(ey3Var.f.left));
                jsonObject3.z("right", Integer.valueOf(ey3Var.f.right));
                j03 j03Var = j03.a;
                jsonObject2.x("viewBox", jsonObject3);
                JsonObject jsonObject4 = new JsonObject();
                jsonObject4.z("top", Integer.valueOf(ey3Var.d.top));
                jsonObject4.z("bottom", Integer.valueOf(ey3Var.d.bottom));
                jsonObject4.z("left", Integer.valueOf(ey3Var.d.left));
                jsonObject4.z("right", Integer.valueOf(ey3Var.d.right));
                jsonObject2.x("adBox", jsonObject4);
                JsonObject jsonObject5 = new JsonObject();
                jsonObject5.z("top", Integer.valueOf(ey3Var.g.top));
                jsonObject5.z("bottom", Integer.valueOf(ey3Var.g.bottom));
                jsonObject5.z("left", Integer.valueOf(ey3Var.g.left));
                jsonObject5.z("right", Integer.valueOf(ey3Var.g.right));
                jsonObject2.x("globalVisibleBox", jsonObject5);
                jsonObject2.y("globalVisibleBoxVisible", Boolean.valueOf(ey3Var.h));
                JsonObject jsonObject6 = new JsonObject();
                jsonObject6.z("top", Integer.valueOf(ey3Var.i.top));
                jsonObject6.z("bottom", Integer.valueOf(ey3Var.i.bottom));
                jsonObject6.z("left", Integer.valueOf(ey3Var.i.left));
                jsonObject6.z("right", Integer.valueOf(ey3Var.i.right));
                jsonObject2.x("localVisibleBox", jsonObject6);
                jsonObject2.y("localVisibleBoxVisible", Boolean.valueOf(ey3Var.j));
                JsonObject jsonObject7 = new JsonObject();
                jsonObject7.z("top", Integer.valueOf(ey3Var.k.top));
                jsonObject7.z("bottom", Integer.valueOf(ey3Var.k.bottom));
                jsonObject7.z("left", Integer.valueOf(ey3Var.k.left));
                jsonObject7.z("right", Integer.valueOf(ey3Var.k.right));
                jsonObject2.x("hitBox", jsonObject7);
                jsonObject2.z("screenDensity", Float.valueOf(displayMetrics.density));
                jsonObject2.y("isVisible", Boolean.valueOf(this.a));
                str3 = this.e;
                if (str3 != null && str3.length() != 0) {
                    jsonObject2.B("doneReasonCode", "u");
                }
                jsonObject = jsonObject2;
            } else {
                int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                int streamVolume = audioManager.getStreamVolume(3);
                if (streamMaxVolume != 0) {
                    f = streamVolume / streamMaxVolume;
                }
                jsonObject2.z("deviceVolume", Float.valueOf(f));
                DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                jsonObject2.z("windowVisibility", Integer.valueOf(ey3Var.c));
                jsonObject2.y("isAttachedToWindow", Boolean.valueOf(ey3Var.e));
                JsonObject jsonObject32 = new JsonObject();
                jsonObject32.z("top", Integer.valueOf(ey3Var.f.top));
                jsonObject32.z("bottom", Integer.valueOf(ey3Var.f.bottom));
                jsonObject32.z("left", Integer.valueOf(ey3Var.f.left));
                jsonObject32.z("right", Integer.valueOf(ey3Var.f.right));
                j03 j03Var2 = j03.a;
                jsonObject2.x("viewBox", jsonObject32);
                JsonObject jsonObject42 = new JsonObject();
                jsonObject42.z("top", Integer.valueOf(ey3Var.d.top));
                jsonObject42.z("bottom", Integer.valueOf(ey3Var.d.bottom));
                jsonObject42.z("left", Integer.valueOf(ey3Var.d.left));
                jsonObject42.z("right", Integer.valueOf(ey3Var.d.right));
                jsonObject2.x("adBox", jsonObject42);
                JsonObject jsonObject52 = new JsonObject();
                jsonObject52.z("top", Integer.valueOf(ey3Var.g.top));
                jsonObject52.z("bottom", Integer.valueOf(ey3Var.g.bottom));
                jsonObject52.z("left", Integer.valueOf(ey3Var.g.left));
                jsonObject52.z("right", Integer.valueOf(ey3Var.g.right));
                jsonObject2.x("globalVisibleBox", jsonObject52);
                jsonObject2.y("globalVisibleBoxVisible", Boolean.valueOf(ey3Var.h));
                JsonObject jsonObject62 = new JsonObject();
                jsonObject62.z("top", Integer.valueOf(ey3Var.i.top));
                jsonObject62.z("bottom", Integer.valueOf(ey3Var.i.bottom));
                jsonObject62.z("left", Integer.valueOf(ey3Var.i.left));
                jsonObject62.z("right", Integer.valueOf(ey3Var.i.right));
                jsonObject2.x("localVisibleBox", jsonObject62);
                jsonObject2.y("localVisibleBoxVisible", Boolean.valueOf(ey3Var.j));
                JsonObject jsonObject72 = new JsonObject();
                jsonObject72.z("top", Integer.valueOf(ey3Var.k.top));
                jsonObject72.z("bottom", Integer.valueOf(ey3Var.k.bottom));
                jsonObject72.z("left", Integer.valueOf(ey3Var.k.left));
                jsonObject72.z("right", Integer.valueOf(ey3Var.k.right));
                jsonObject2.x("hitBox", jsonObject72);
                jsonObject2.z("screenDensity", Float.valueOf(displayMetrics2.density));
                jsonObject2.y("isVisible", Boolean.valueOf(this.a));
                str3 = this.e;
                if (str3 != null) {
                    jsonObject2.B("doneReasonCode", "u");
                }
                jsonObject = jsonObject2;
            }
        }
        jsonArray.x(jsonObject);
        JsonObject jsonObject8 = new JsonObject();
        jsonObject8.x("units", jsonArray);
        return jsonObject8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i92)) {
            return false;
        }
        i92 i92Var = (i92) obj;
        return this.a == i92Var.a && this.b == i92Var.b && this.c == i92Var.c && this.d == i92Var.d && vz0.a(this.e, i92Var.e) && vz0.a(this.f, i92Var.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        ?? r2 = this.b;
        int i2 = r2;
        if (r2 != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        boolean z2 = this.c;
        int iHashCode = (Long.hashCode(this.d) + ((i3 + (z2 ? 1 : z2 ? 1 : 0)) * 31)) * 31;
        String str = this.e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ey3 ey3Var = this.f;
        return iHashCode2 + (ey3Var != null ? ey3Var.hashCode() : 0);
    }

    public final String toString() {
        return "NativeVideoViewabilityState(isVisible=" + this.a + ", isPaused=" + this.b + ", isStopped=" + this.c + ", timestamp=" + this.d + ", doneReason=" + this.e + ", viewabilityEvent=" + this.f + ")";
    }

    public /* synthetic */ i92() {
        this(false, false, false, 0L, null, null);
    }
}
