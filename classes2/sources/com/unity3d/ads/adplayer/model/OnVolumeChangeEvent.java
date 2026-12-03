package com.unity3d.ads.adplayer.model;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class OnVolumeChangeEvent implements WebViewEvent {
    private final String category = "ADVIEWER";
    private final String name = "ON_VOLUME_CHANGE";
    private final Object[] parameters;

    public OnVolumeChangeEvent(double d) {
        this.parameters = new Object[]{Double.valueOf(d)};
    }

    @Override // com.unity3d.ads.adplayer.model.WebViewEvent
    public String getCategory() {
        return this.category;
    }

    @Override // com.unity3d.ads.adplayer.model.WebViewEvent
    public String getName() {
        return this.name;
    }

    @Override // com.unity3d.ads.adplayer.model.WebViewEvent
    public Object[] getParameters() {
        return this.parameters;
    }
}
