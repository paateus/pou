package com.samsungapps.plasma;

import java.net.URL;

/* loaded from: /content/classes2.dex */
public class ItemInformation {
    private String a = null;
    private String b = null;

    @Deprecated
    private String c = null;

    @Deprecated
    private boolean d = true;

    @Deprecated
    private boolean e = true;
    private double f = -1.0d;
    private String g = null;
    private URL h = null;
    private URL i = null;
    private String j = null;
    private String k = null;
    private String l = null;
    private int m = 0;

    public int a() {
        return this.m;
    }

    @Deprecated
    public String getCurrencyUnit() {
        return this.c;
    }

    @Deprecated
    public boolean getCurrencyUnitHasPenny() {
        return this.e;
    }

    @Deprecated
    public boolean getCurrencyUnitPrecedes() {
        return this.d;
    }

    public String getItemDescription() {
        return this.j;
    }

    public URL getItemDownloadUrl() {
        return this.h;
    }

    public String getItemId() {
        return this.a;
    }

    public URL getItemImageUrl() {
        return this.i;
    }

    public String getItemName() {
        return this.b;
    }

    public double getItemPrice() {
        return this.f;
    }

    public String getItemPriceString() {
        return this.g;
    }

    public String getReserved1() {
        return this.k;
    }

    public String getReserved2() {
        return this.l;
    }

    @Deprecated
    public void setCurrencyUnit(String str) {
        this.c = str;
    }

    @Deprecated
    public void setCurrencyUnitHasPenny(boolean z) {
        this.e = z;
    }

    @Deprecated
    public void setCurrencyUnitPrecedes(boolean z) {
        this.d = z;
    }

    @Deprecated
    public void setItemDescription(String str) {
        this.j = str;
    }

    @Deprecated
    public void setItemDownloadUrl(URL url) {
        this.h = url;
    }

    @Deprecated
    public void setItemId(String str) {
        this.a = str;
    }

    @Deprecated
    public void setItemImageUrl(URL url) {
        this.i = url;
    }

    @Deprecated
    public void setItemName(String str) {
        this.b = str;
    }

    @Deprecated
    public void setItemPrice(double d) {
        this.f = d;
    }

    @Deprecated
    public void setReserved1(String str) {
        this.k = str;
    }

    @Deprecated
    public void setReserved2(String str) {
        this.l = str;
    }

    public void a(int i) {
        this.m = i;
    }

    public void a(String str) {
        this.g = str;
    }
}
