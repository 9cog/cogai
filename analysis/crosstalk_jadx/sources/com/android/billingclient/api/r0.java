package com.android.billingclient.api;

import org.json.JSONObject;
/* loaded from: classes.dex */
public final class r0 {

    /* renamed from: a  reason: collision with root package name */
    private final String f6179a;

    /* renamed from: b  reason: collision with root package name */
    private final String f6180b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r0(JSONObject jSONObject) {
        this.f6179a = jSONObject.getString("rentalPeriod");
        String optString = jSONObject.optString("rentalExpirationPeriod");
        this.f6180b = true == optString.isEmpty() ? null : optString;
    }
}
