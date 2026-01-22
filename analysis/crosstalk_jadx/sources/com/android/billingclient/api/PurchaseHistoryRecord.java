package com.android.billingclient.api;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class PurchaseHistoryRecord {

    /* renamed from: a  reason: collision with root package name */
    private final String f5949a;

    /* renamed from: b  reason: collision with root package name */
    private final String f5950b;

    /* renamed from: c  reason: collision with root package name */
    private final JSONObject f5951c;

    public PurchaseHistoryRecord(String str, String str2) {
        this.f5949a = str;
        this.f5950b = str2;
        this.f5951c = new JSONObject(str);
    }

    private final ArrayList h() {
        ArrayList arrayList = new ArrayList();
        if (this.f5951c.has("productIds")) {
            JSONArray optJSONArray = this.f5951c.optJSONArray("productIds");
            if (optJSONArray != null) {
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    arrayList.add(optJSONArray.optString(i10));
                }
            }
        } else if (this.f5951c.has("productId")) {
            arrayList.add(this.f5951c.optString("productId"));
        }
        return arrayList;
    }

    public String a() {
        return this.f5951c.optString("developerPayload");
    }

    public String b() {
        return this.f5949a;
    }

    public List<String> c() {
        return h();
    }

    public long d() {
        return this.f5951c.optLong("purchaseTime");
    }

    public String e() {
        JSONObject jSONObject = this.f5951c;
        return jSONObject.optString("token", jSONObject.optString("purchaseToken"));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PurchaseHistoryRecord) {
            PurchaseHistoryRecord purchaseHistoryRecord = (PurchaseHistoryRecord) obj;
            return TextUtils.equals(this.f5949a, purchaseHistoryRecord.b()) && TextUtils.equals(this.f5950b, purchaseHistoryRecord.g());
        }
        return false;
    }

    public int f() {
        return this.f5951c.optInt("quantity", 1);
    }

    public String g() {
        return this.f5950b;
    }

    public int hashCode() {
        return this.f5949a.hashCode();
    }

    public String toString() {
        return "PurchaseHistoryRecord. Json: ".concat(String.valueOf(this.f5949a));
    }
}
