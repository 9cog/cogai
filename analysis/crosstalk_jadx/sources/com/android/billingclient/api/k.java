package com.android.billingclient.api;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private final String f6151a;

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f6152b;

    /* renamed from: c  reason: collision with root package name */
    private final List<a> f6153c;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f6154a;

        /* renamed from: b  reason: collision with root package name */
        private final String f6155b;

        /* renamed from: c  reason: collision with root package name */
        private final String f6156c;

        private a(JSONObject jSONObject) {
            this.f6154a = jSONObject.optString("productId");
            this.f6155b = jSONObject.optString("productType");
            String optString = jSONObject.optString("offerToken");
            this.f6156c = true == optString.isEmpty() ? null : optString;
        }

        public String a() {
            return this.f6154a;
        }

        public String b() {
            return this.f6156c;
        }

        public String c() {
            return this.f6155b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                a aVar = (a) obj;
                return this.f6154a.equals(aVar.a()) && this.f6155b.equals(aVar.c()) && Objects.equals(this.f6156c, aVar.b());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.f6154a, this.f6155b, this.f6156c);
        }

        public String toString() {
            return String.format("{id: %s, type: %s, offer token: %s}", this.f6154a, this.f6155b, this.f6156c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(String str) {
        this.f6151a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f6152b = jSONObject;
        this.f6153c = d(jSONObject.optJSONArray("products"));
    }

    private static List<a> d(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i10);
                if (optJSONObject != null) {
                    arrayList.add(new a(optJSONObject));
                }
            }
        }
        return arrayList;
    }

    public String a() {
        return this.f6152b.optString("externalTransactionToken");
    }

    public String b() {
        String optString = this.f6152b.optString("originalExternalTransactionId");
        if (optString.isEmpty()) {
            return null;
        }
        return optString;
    }

    public List<a> c() {
        return this.f6153c;
    }
}
