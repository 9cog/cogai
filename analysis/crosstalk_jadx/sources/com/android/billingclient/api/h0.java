package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.k5;
import com.google.android.gms.internal.play_billing.o5;
import com.google.android.gms.internal.play_billing.w6;
import com.google.android.gms.internal.play_billing.y5;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public interface h0 {

    /* renamed from: a  reason: collision with root package name */
    public static final com.google.android.gms.internal.play_billing.m f6068a = com.google.android.gms.internal.play_billing.m.c("com.android.vending.billing.PURCHASES_UPDATED", y5.PURCHASES_UPDATED_ACTION, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", y5.LOCAL_PURCHASES_UPDATED_ACTION, "com.android.vending.billing.ALTERNATIVE_BILLING", y5.ALTERNATIVE_BILLING_ACTION);

    void a(byte[] bArr);

    void b(int i10, List list, List list2, h hVar, boolean z9, boolean z10);

    void c(o5 o5Var);

    void d(int i10, List list, boolean z9, boolean z10);

    void e(k5 k5Var);

    void f(w6 w6Var);
}
