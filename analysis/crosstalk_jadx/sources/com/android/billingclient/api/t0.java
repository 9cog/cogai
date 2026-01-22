package com.android.billingclient.api;

import com.android.billingclient.api.i;
import org.json.JSONObject;
/* loaded from: classes.dex */
public final class t0 {

    /* renamed from: a  reason: collision with root package name */
    private final String f6189a;

    /* renamed from: b  reason: collision with root package name */
    private final String f6190b;

    /* renamed from: c  reason: collision with root package name */
    private final String f6191c;

    /* renamed from: d  reason: collision with root package name */
    private final String f6192d;

    /* renamed from: e  reason: collision with root package name */
    private final String f6193e;

    /* renamed from: f  reason: collision with root package name */
    private final i.b f6194f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t0(JSONObject jSONObject) {
        this.f6189a = jSONObject.getString("productId");
        this.f6190b = jSONObject.optString("title");
        this.f6191c = jSONObject.optString("name");
        this.f6192d = jSONObject.optString("description");
        this.f6193e = jSONObject.optString("basePlanId");
        JSONObject optJSONObject = jSONObject.optJSONObject("pricingPhase");
        this.f6194f = optJSONObject == null ? null : new i.b(optJSONObject);
    }
}
