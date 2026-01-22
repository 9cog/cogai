package com.android.billingclient.api;

import org.json.JSONObject;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final String f6027a;

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f6028b;

    /* renamed from: c  reason: collision with root package name */
    private final String f6029c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(String str) {
        this.f6027a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f6028b = jSONObject;
        this.f6029c = jSONObject.optString("countryCode");
    }

    public String a() {
        return this.f6029c;
    }
}
