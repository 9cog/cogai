package com.android.billingclient.api;

import android.text.TextUtils;
import org.json.JSONObject;
@Deprecated
/* loaded from: classes.dex */
public class SkuDetails {

    /* renamed from: a  reason: collision with root package name */
    private final String f5952a;

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f5953b;

    public String a() {
        return this.f5953b.optString("productId");
    }

    public String b() {
        return this.f5953b.optString("type");
    }

    public int c() {
        return this.f5953b.optInt("offer_type");
    }

    public String d() {
        return this.f5953b.optString("offer_id");
    }

    public String e() {
        String optString = this.f5953b.optString("offerIdToken");
        return optString.isEmpty() ? this.f5953b.optString("offer_id_token") : optString;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SkuDetails) {
            return TextUtils.equals(this.f5952a, ((SkuDetails) obj).f5952a);
        }
        return false;
    }

    public final String f() {
        return this.f5953b.optString("packageName");
    }

    public String g() {
        return this.f5953b.optString("serializedDocid");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String h() {
        return this.f5953b.optString("skuDetailsToken");
    }

    public int hashCode() {
        return this.f5952a.hashCode();
    }

    public String toString() {
        return "SkuDetails: ".concat(String.valueOf(this.f5952a));
    }
}
