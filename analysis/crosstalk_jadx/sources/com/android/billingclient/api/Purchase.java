package com.android.billingclient.api;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Purchase {

    /* renamed from: a  reason: collision with root package name */
    private final String f5946a;

    /* renamed from: b  reason: collision with root package name */
    private final String f5947b;

    /* renamed from: c  reason: collision with root package name */
    private final JSONObject f5948c;

    public Purchase(String str, String str2) {
        this.f5946a = str;
        this.f5947b = str2;
        this.f5948c = new JSONObject(str);
    }

    private final ArrayList n() {
        ArrayList arrayList = new ArrayList();
        if (this.f5948c.has("productIds")) {
            JSONArray optJSONArray = this.f5948c.optJSONArray("productIds");
            if (optJSONArray != null) {
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    arrayList.add(optJSONArray.optString(i10));
                }
            }
        } else if (this.f5948c.has("productId")) {
            arrayList.add(this.f5948c.optString("productId"));
        }
        return arrayList;
    }

    public a a() {
        JSONObject jSONObject = this.f5948c;
        String optString = jSONObject.optString("obfuscatedAccountId");
        String optString2 = jSONObject.optString("obfuscatedProfileId");
        if (optString == null && optString2 == null) {
            return null;
        }
        return new a(optString, optString2);
    }

    public String b() {
        return this.f5948c.optString("developerPayload");
    }

    public String c() {
        String optString = this.f5948c.optString("orderId");
        if (TextUtils.isEmpty(optString)) {
            return null;
        }
        return optString;
    }

    public String d() {
        return this.f5946a;
    }

    public String e() {
        return this.f5948c.optString("packageName");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Purchase) {
            Purchase purchase = (Purchase) obj;
            return TextUtils.equals(this.f5946a, purchase.d()) && TextUtils.equals(this.f5947b, purchase.k());
        }
        return false;
    }

    public List<String> f() {
        return n();
    }

    public int g() {
        return this.f5948c.optInt("purchaseState", 1) != 4 ? 1 : 2;
    }

    public long h() {
        return this.f5948c.optLong("purchaseTime");
    }

    public int hashCode() {
        return this.f5946a.hashCode();
    }

    public String i() {
        JSONObject jSONObject = this.f5948c;
        return jSONObject.optString("token", jSONObject.optString("purchaseToken"));
    }

    public int j() {
        return this.f5948c.optInt("quantity", 1);
    }

    public String k() {
        return this.f5947b;
    }

    public boolean l() {
        return this.f5948c.optBoolean("acknowledged", true);
    }

    public boolean m() {
        return this.f5948c.optBoolean("autoRenewing");
    }

    public String toString() {
        return "Purchase. Json: ".concat(String.valueOf(this.f5946a));
    }
}
