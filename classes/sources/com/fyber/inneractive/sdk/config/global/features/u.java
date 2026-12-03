package com.fyber.inneractive.sdk.config.global.features;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class u extends i {
    public static final t e = t.NONE;

    public u() {
        super("video_player");
    }

    @Override // com.fyber.inneractive.sdk.config.global.features.i
    public final i b() {
        u uVar = new u();
        a(uVar);
        return uVar;
    }

    public final t c() {
        String strA = a("click_action", e.mKey);
        for (t tVar : t.values()) {
            if (strA.equalsIgnoreCase(tVar.mKey)) {
                return tVar;
            }
        }
        return t.NONE;
    }
}
