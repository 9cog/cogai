package com.android.billingclient.api;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private final String f6072a;

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f6073b;

    /* renamed from: c  reason: collision with root package name */
    private final String f6074c;

    /* renamed from: d  reason: collision with root package name */
    private final String f6075d;

    /* renamed from: e  reason: collision with root package name */
    private final String f6076e;

    /* renamed from: f  reason: collision with root package name */
    private final String f6077f;

    /* renamed from: g  reason: collision with root package name */
    private final String f6078g;

    /* renamed from: h  reason: collision with root package name */
    private final String f6079h;

    /* renamed from: i  reason: collision with root package name */
    private final String f6080i;

    /* renamed from: j  reason: collision with root package name */
    private final String f6081j;

    /* renamed from: k  reason: collision with root package name */
    private final String f6082k;

    /* renamed from: l  reason: collision with root package name */
    private final List f6083l;

    /* renamed from: m  reason: collision with root package name */
    private final List f6084m;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f6085a;

        /* renamed from: b  reason: collision with root package name */
        private final long f6086b;

        /* renamed from: c  reason: collision with root package name */
        private final String f6087c;

        /* renamed from: d  reason: collision with root package name */
        private final String f6088d;

        /* renamed from: e  reason: collision with root package name */
        private final String f6089e;

        /* renamed from: f  reason: collision with root package name */
        private final String f6090f;

        /* renamed from: g  reason: collision with root package name */
        private final com.google.android.gms.internal.play_billing.j f6091g;

        /* renamed from: h  reason: collision with root package name */
        private final Long f6092h;

        /* renamed from: i  reason: collision with root package name */
        private final o0 f6093i;

        /* renamed from: j  reason: collision with root package name */
        private final s0 f6094j;

        /* renamed from: k  reason: collision with root package name */
        private final p0 f6095k;

        /* renamed from: l  reason: collision with root package name */
        private final q0 f6096l;

        /* renamed from: m  reason: collision with root package name */
        private final r0 f6097m;

        a(JSONObject jSONObject) {
            this.f6085a = jSONObject.optString("formattedPrice");
            this.f6086b = jSONObject.optLong("priceAmountMicros");
            this.f6087c = jSONObject.optString("priceCurrencyCode");
            String optString = jSONObject.optString("offerIdToken");
            this.f6088d = true == optString.isEmpty() ? null : optString;
            String optString2 = jSONObject.optString("offerId");
            this.f6089e = true == optString2.isEmpty() ? null : optString2;
            String optString3 = jSONObject.optString("purchaseOptionId");
            this.f6090f = true == optString3.isEmpty() ? null : optString3;
            jSONObject.optInt("offerType");
            JSONArray optJSONArray = jSONObject.optJSONArray("offerTags");
            ArrayList arrayList = new ArrayList();
            if (optJSONArray != null) {
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    arrayList.add(optJSONArray.getString(i10));
                }
            }
            this.f6091g = com.google.android.gms.internal.play_billing.j.z(arrayList);
            this.f6092h = jSONObject.has("fullPriceMicros") ? Long.valueOf(jSONObject.optLong("fullPriceMicros")) : null;
            JSONObject optJSONObject = jSONObject.optJSONObject("discountDisplayInfo");
            this.f6093i = optJSONObject == null ? null : new o0(optJSONObject);
            JSONObject optJSONObject2 = jSONObject.optJSONObject("validTimeWindow");
            this.f6094j = optJSONObject2 == null ? null : new s0(optJSONObject2);
            JSONObject optJSONObject3 = jSONObject.optJSONObject("limitedQuantityInfo");
            this.f6095k = optJSONObject3 == null ? null : new p0(optJSONObject3);
            JSONObject optJSONObject4 = jSONObject.optJSONObject("preorderDetails");
            this.f6096l = optJSONObject4 == null ? null : new q0(optJSONObject4);
            JSONObject optJSONObject5 = jSONObject.optJSONObject("rentalDetails");
            this.f6097m = optJSONObject5 != null ? new r0(optJSONObject5) : null;
        }

        public String a() {
            return this.f6085a;
        }

        public long b() {
            return this.f6086b;
        }

        public String c() {
            return this.f6087c;
        }

        public final String d() {
            return this.f6088d;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f6098a;

        /* renamed from: b  reason: collision with root package name */
        private final long f6099b;

        /* renamed from: c  reason: collision with root package name */
        private final String f6100c;

        /* renamed from: d  reason: collision with root package name */
        private final String f6101d;

        /* renamed from: e  reason: collision with root package name */
        private final int f6102e;

        /* renamed from: f  reason: collision with root package name */
        private final int f6103f;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(JSONObject jSONObject) {
            this.f6101d = jSONObject.optString("billingPeriod");
            this.f6100c = jSONObject.optString("priceCurrencyCode");
            this.f6098a = jSONObject.optString("formattedPrice");
            this.f6099b = jSONObject.optLong("priceAmountMicros");
            this.f6103f = jSONObject.optInt("recurrenceMode");
            this.f6102e = jSONObject.optInt("billingCycleCount");
        }

        public int a() {
            return this.f6102e;
        }

        public String b() {
            return this.f6101d;
        }

        public String c() {
            return this.f6098a;
        }

        public long d() {
            return this.f6099b;
        }

        public String e() {
            return this.f6100c;
        }

        public int f() {
            return this.f6103f;
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final List f6104a;

        c(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i10);
                    if (optJSONObject != null) {
                        arrayList.add(new b(optJSONObject));
                    }
                }
            }
            this.f6104a = arrayList;
        }

        public List<b> a() {
            return this.f6104a;
        }
    }

    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final String f6105a;

        /* renamed from: b  reason: collision with root package name */
        private final String f6106b;

        /* renamed from: c  reason: collision with root package name */
        private final String f6107c;

        /* renamed from: d  reason: collision with root package name */
        private final c f6108d;

        /* renamed from: e  reason: collision with root package name */
        private final List f6109e;

        /* renamed from: f  reason: collision with root package name */
        private final n0 f6110f;

        /* renamed from: g  reason: collision with root package name */
        private final t0 f6111g;

        d(JSONObject jSONObject) {
            this.f6105a = jSONObject.optString("basePlanId");
            String optString = jSONObject.optString("offerId");
            this.f6106b = true == optString.isEmpty() ? null : optString;
            this.f6107c = jSONObject.getString("offerIdToken");
            this.f6108d = new c(jSONObject.getJSONArray("pricingPhases"));
            JSONObject optJSONObject = jSONObject.optJSONObject("installmentPlanDetails");
            this.f6110f = optJSONObject == null ? null : new n0(optJSONObject);
            JSONObject optJSONObject2 = jSONObject.optJSONObject("transitionPlanDetails");
            this.f6111g = optJSONObject2 != null ? new t0(optJSONObject2) : null;
            ArrayList arrayList = new ArrayList();
            JSONArray optJSONArray = jSONObject.optJSONArray("offerTags");
            if (optJSONArray != null) {
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    arrayList.add(optJSONArray.getString(i10));
                }
            }
            this.f6109e = arrayList;
        }

        public String a() {
            return this.f6105a;
        }

        public String b() {
            return this.f6106b;
        }

        public List<String> c() {
            return this.f6109e;
        }

        public String d() {
            return this.f6107c;
        }

        public c e() {
            return this.f6108d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(String str) {
        this.f6072a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f6073b = jSONObject;
        String optString = jSONObject.optString("productId");
        this.f6074c = optString;
        String optString2 = jSONObject.optString("type");
        this.f6075d = optString2;
        if (TextUtils.isEmpty(optString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        if (TextUtils.isEmpty(optString2)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f6076e = jSONObject.optString("title");
        this.f6077f = jSONObject.optString("name");
        this.f6078g = jSONObject.optString("description");
        this.f6080i = jSONObject.optString("packageDisplayName");
        this.f6081j = jSONObject.optString("iconUrl");
        this.f6079h = jSONObject.optString("skuDetailsToken");
        this.f6082k = jSONObject.optString("serializedDocid");
        JSONArray optJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                arrayList.add(new d(optJSONArray.getJSONObject(i10)));
            }
            this.f6083l = arrayList;
        } else {
            this.f6083l = (optString2.equals("subs") || optString2.equals("play_pass_subs")) ? new ArrayList() : null;
        }
        JSONObject optJSONObject = this.f6073b.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray optJSONArray2 = this.f6073b.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList arrayList2 = new ArrayList();
        if (optJSONArray2 != null) {
            for (int i11 = 0; i11 < optJSONArray2.length(); i11++) {
                arrayList2.add(new a(optJSONArray2.getJSONObject(i11)));
            }
            this.f6084m = arrayList2;
        } else if (optJSONObject == null) {
            this.f6084m = null;
        } else {
            arrayList2.add(new a(optJSONObject));
            this.f6084m = arrayList2;
        }
    }

    public String a() {
        return this.f6078g;
    }

    public String b() {
        return this.f6077f;
    }

    public a c() {
        List list = this.f6084m;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (a) this.f6084m.get(0);
    }

    public String d() {
        return this.f6074c;
    }

    public String e() {
        return this.f6075d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            return TextUtils.equals(this.f6072a, ((i) obj).f6072a);
        }
        return false;
    }

    public List<d> f() {
        return this.f6083l;
    }

    public String g() {
        return this.f6076e;
    }

    public final String h() {
        return this.f6073b.optString("packageName");
    }

    public int hashCode() {
        return this.f6072a.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String i() {
        return this.f6079h;
    }

    public String j() {
        return this.f6082k;
    }

    public String toString() {
        List list = this.f6083l;
        String obj = this.f6073b.toString();
        String valueOf = String.valueOf(list);
        return "ProductDetails{jsonString='" + this.f6072a + "', parsedJson=" + obj + ", productId='" + this.f6074c + "', productType='" + this.f6075d + "', title='" + this.f6076e + "', productDetailsToken='" + this.f6079h + "', subscriptionOfferDetails=" + valueOf + "}";
    }
}
