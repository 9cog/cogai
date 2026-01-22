package com.android.billingclient.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.internal.play_billing.k5;
import com.google.android.gms.internal.play_billing.s1;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class z0 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private boolean f6212a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f6213b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f6214c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ a1 f6215d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z0(a1 a1Var, boolean z9) {
        this.f6215d = a1Var;
        this.f6213b = z9;
    }

    private final void c(Bundle bundle, h hVar, int i10) {
        h0 h0Var;
        h0 h0Var2;
        if (bundle.getByteArray("FAILURE_LOGGING_PAYLOAD") == null) {
            h0Var2 = this.f6215d.f5964e;
            h0Var2.e(g0.b(23, i10, hVar));
            return;
        }
        try {
            h0Var = this.f6215d.f5964e;
            h0Var.e(k5.C(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD"), s1.a()));
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.b0.k("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        boolean z9;
        h0 h0Var;
        if (this.f6212a) {
            return;
        }
        a1 a1Var = this.f6215d;
        z9 = a1Var.f5967h;
        this.f6214c = z9;
        h0Var = a1Var.f5964e;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < intentFilter.countActions(); i10++) {
            arrayList.add(g0.a(intentFilter.getAction(i10)));
        }
        h0Var.d(2, arrayList, false, this.f6214c);
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(this, intentFilter, true != this.f6213b ? 4 : 2);
        } else {
            context.registerReceiver(this, intentFilter);
        }
        this.f6212a = true;
    }

    public final synchronized void b(Context context) {
        if (!this.f6212a) {
            com.google.android.gms.internal.play_billing.b0.k("BillingBroadcastManager", "Receiver is not registered.");
            return;
        }
        context.unregisterReceiver(this);
        this.f6212a = false;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        h0 h0Var;
        h0 h0Var2;
        c2.o oVar;
        h0 h0Var3;
        h0 h0Var4;
        c2.c cVar;
        h0 h0Var5;
        c2.o oVar2;
        c2.r rVar;
        c2.c cVar2;
        h0 h0Var6;
        c2.r rVar2;
        h0 h0Var7;
        c2.o oVar3;
        c2.r rVar3;
        h0 h0Var8;
        c2.o oVar4;
        c2.o oVar5;
        h0 h0Var9;
        c2.o oVar6;
        c2.o oVar7;
        Bundle extras = intent.getExtras();
        if (extras == null) {
            com.google.android.gms.internal.play_billing.b0.k("BillingBroadcastManager", "Bundle is null.");
            h0Var9 = this.f6215d.f5964e;
            h hVar = i0.f6121j;
            h0Var9.e(g0.b(11, 1, hVar));
            a1 a1Var = this.f6215d;
            oVar6 = a1Var.f5961b;
            if (oVar6 != null) {
                oVar7 = a1Var.f5961b;
                oVar7.a(hVar, null);
                return;
            }
            return;
        }
        h f10 = com.google.android.gms.internal.play_billing.b0.f(intent, "BillingBroadcastManager");
        String action = intent.getAction();
        int i10 = true != Objects.equals(extras.getString("INTENT_SOURCE"), "LAUNCH_BILLING_FLOW") ? 1 : 2;
        if (extras.getByteArray("BROADCAST_RECEIVER_LOGGING_PAYLOAD") != null) {
            try {
                h0Var = this.f6215d.f5964e;
                h0Var.a(extras.getByteArray("BROADCAST_RECEIVER_LOGGING_PAYLOAD"));
            } catch (Throwable unused) {
                com.google.android.gms.internal.play_billing.b0.k("BillingBroadcastManager", "Failed parsing Api failure.");
            }
        }
        if (action.equals("com.android.vending.billing.PURCHASES_UPDATED") || action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
            List<Purchase> i11 = com.google.android.gms.internal.play_billing.b0.i(extras);
            if (f10.b() == 0) {
                h0Var3 = this.f6215d.f5964e;
                h0Var3.c(g0.d(i10));
            } else {
                c(extras, f10, i10);
            }
            h0Var2 = this.f6215d.f5964e;
            h0Var2.b(4, com.google.android.gms.internal.play_billing.j.B(g0.a(action)), i11, f10, false, this.f6214c);
            oVar = this.f6215d.f5961b;
            oVar.a(f10, i11);
        } else if (action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
            h0Var4 = this.f6215d.f5964e;
            h0Var4.d(4, com.google.android.gms.internal.play_billing.j.B(g0.a(action)), false, this.f6214c);
            if (f10.b() != 0) {
                c(extras, f10, i10);
                oVar5 = this.f6215d.f5961b;
                oVar5.a(f10, com.google.android.gms.internal.play_billing.j.A());
                return;
            }
            a1 a1Var2 = this.f6215d;
            cVar = a1Var2.f5962c;
            if (cVar == null) {
                rVar3 = a1Var2.f5963d;
                if (rVar3 == null) {
                    com.google.android.gms.internal.play_billing.b0.k("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                    h0Var8 = this.f6215d.f5964e;
                    h hVar2 = i0.f6121j;
                    h0Var8.e(g0.b(77, i10, hVar2));
                    oVar4 = this.f6215d.f5961b;
                    oVar4.a(hVar2, com.google.android.gms.internal.play_billing.j.A());
                    return;
                }
            }
            String string = extras.getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
            if (string == null) {
                com.google.android.gms.internal.play_billing.b0.k("BillingBroadcastManager", "Couldn't find alternative billing user choice data in bundle.");
                h0Var7 = this.f6215d.f5964e;
                h hVar3 = i0.f6121j;
                h0Var7.e(g0.b(16, i10, hVar3));
                oVar3 = this.f6215d.f5961b;
                oVar3.a(hVar3, com.google.android.gms.internal.play_billing.j.A());
                return;
            }
            try {
                rVar = this.f6215d.f5963d;
                if (rVar != null) {
                    k kVar = new k(string);
                    rVar2 = this.f6215d.f5963d;
                    rVar2.a(kVar);
                } else {
                    c cVar3 = new c(string);
                    cVar2 = this.f6215d.f5962c;
                    cVar2.a(cVar3);
                }
                h0Var6 = this.f6215d.f5964e;
                h0Var6.c(g0.d(i10));
            } catch (JSONException unused2) {
                com.google.android.gms.internal.play_billing.b0.k("BillingBroadcastManager", String.format("Error when parsing invalid user choice data: [%s]", string));
                h0Var5 = this.f6215d.f5964e;
                h hVar4 = i0.f6121j;
                h0Var5.e(g0.b(17, i10, hVar4));
                oVar2 = this.f6215d.f5961b;
                oVar2.a(hVar4, com.google.android.gms.internal.play_billing.j.A());
            }
        }
    }
}
