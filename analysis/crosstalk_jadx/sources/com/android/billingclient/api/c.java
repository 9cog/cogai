package com.android.billingclient.api;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;
@Deprecated
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final String f5973a;

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f5974b;

    /* renamed from: c  reason: collision with root package name */
    private final List f5975c;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f5976a;

        /* renamed from: b  reason: collision with root package name */
        private final String f5977b;

        /* renamed from: c  reason: collision with root package name */
        private final String f5978c;

        /* synthetic */ a(JSONObject jSONObject, c2.g0 g0Var) {
            this.f5976a = jSONObject.optString("productId");
            this.f5977b = jSONObject.optString("productType");
            String optString = jSONObject.optString("offerToken");
            this.f5978c = true == optString.isEmpty() ? null : optString;
        }

        public String a() {
            return this.f5976a;
        }

        public String b() {
            return this.f5978c;
        }

        public String c() {
            return this.f5977b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                a aVar = (a) obj;
                return this.f5976a.equals(aVar.a()) && this.f5977b.equals(aVar.c()) && Objects.equals(this.f5978c, aVar.b());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.f5976a, this.f5977b, this.f5978c);
        }

        public String toString() {
            return String.format("{id: %s, type: %s, offer token: %s}", this.f5976a, this.f5977b, this.f5978c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(String str) {
        this.f5973a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f5974b = jSONObject;
        JSONArray optJSONArray = jSONObject.optJSONArray("products");
        ArrayList arrayList = new ArrayList();
        if (optJSONArray != null) {
            for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i10);
                if (optJSONObject != null) {
                    arrayList.add(new a(optJSONObject, null));
                }
            }
        }
        this.f5975c = arrayList;
    }
}
