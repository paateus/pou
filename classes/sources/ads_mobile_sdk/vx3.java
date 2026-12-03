package ads_mobile_sdk;

import defpackage.o54;
import defpackage.z94;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vx3 implements o54 {
    public final z94 a;
    public final o20 b;

    public vx3(z94 z94Var, o20 o20Var) {
        z94Var.getClass();
        o20Var.getClass();
        this.a = z94Var;
        this.b = o20Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) throws NumberFormatException {
        q41 q41VarD;
        String str;
        k41 k41Var;
        try {
            q41VarD = r31Var.d();
            str = (String) map.get("duration");
        } catch (NumberFormatException e) {
            xs3.a("Exception handling video metadata", e, 4);
            ((as3) this.a).a("VideoMetadataGmsgHandler.onGmsg", (Throwable) e);
        }
        if (str == null) {
            xs3.a("Invalid videoMeta gmsg with no duration.", null, 6);
            return j03.a;
        }
        float f = Float.parseFloat(str);
        if (q41VarD == null) {
            boolean zA = vz0.a("1", map.get("customControlsAllowed"));
            vz0.a("1", map.get("clickToExpandAllowed"));
            q41 q41Var = new q41(this.b, r31Var, f, zA);
            synchronized (r31Var) {
                try {
                    if (r31Var.d() != null) {
                        f01.a("Attempt to create multiple GmaWebViewVideoController.", (Throwable) null);
                    } else {
                        r31Var.r = q41Var;
                    }
                    j03 j03Var = j03.a;
                } finally {
                }
            }
            q41VarD = q41Var;
        }
        boolean zA2 = vz0.a("1", map.get("muted"));
        String str2 = (String) map.get("playbackState");
        if (str2 == null) {
            xs3.a("Invalid videoMeta gmsg with no playback state.", null, 6);
            return j03.a;
        }
        int i = Integer.parseInt(str2);
        k41[] k41VarArrValues = k41.values();
        int length = k41VarArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                k41Var = null;
                break;
            }
            k41Var = k41VarArrValues[i2];
            if (k41Var.a != i) {
                i2++;
            }
        }
        if (k41Var == null) {
            k41Var = k41.b;
        }
        String str3 = (String) map.get("aspectRatio");
        if (str3 != null) {
            q41VarD.a(f, k41Var, zA2, Float.parseFloat(str3));
            return j03.a;
        }
        xs3.a("Invalid videoMeta gmsg with no aspect ratio.", null, 6);
        return j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_VIDEO_METADATA;
    }

    @Override // defpackage.o54
    public final boolean i() {
        return true;
    }
}
