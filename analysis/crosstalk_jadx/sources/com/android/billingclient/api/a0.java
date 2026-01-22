package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.c7;
import com.google.android.gms.internal.play_billing.d7;
import com.google.android.gms.internal.play_billing.w6;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class a0 implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    private final Object f5956a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private boolean f5957b = false;

    /* renamed from: c  reason: collision with root package name */
    private c2.g f5958c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ e f5959d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ a0(e eVar, c2.g gVar, c2.t tVar) {
        this.f5959d = eVar;
        this.f5958c = gVar;
    }

    private final void d(h hVar) {
        synchronized (this.f5956a) {
            c2.g gVar = this.f5958c;
            if (gVar != null) {
                gVar.a(hVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0234  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object a() {
        Bundle bundle;
        int i10;
        int i11;
        h0 h0Var;
        Context context;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        a1 a1Var;
        a1 a1Var2;
        boolean z9;
        d7 d7Var;
        int i27;
        d7 d7Var2;
        d7 d7Var3;
        d7 d7Var4;
        synchronized (this.f5956a) {
            if (!this.f5957b) {
                if (TextUtils.isEmpty(null)) {
                    bundle = null;
                } else {
                    bundle = new Bundle();
                    bundle.putString("accountName", null);
                }
                int i28 = 3;
                try {
                    context = this.f5959d.f6001e;
                    String packageName = context.getPackageName();
                    int i29 = 22;
                    i11 = 3;
                    while (true) {
                        if (i29 < 3) {
                            i29 = 0;
                            break;
                        }
                        if (bundle == null) {
                            try {
                                d7Var3 = this.f5959d.f6003g;
                                i11 = d7Var3.I(i29, packageName, "subs");
                            } catch (Exception e10) {
                                e = e10;
                                i28 = i11;
                                com.google.android.gms.internal.play_billing.b0.l("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                i10 = e instanceof DeadObjectException ? 101 : e instanceof RemoteException ? 100 : e instanceof SecurityException ? 102 : 42;
                                this.f5959d.f5997a = 0;
                                this.f5959d.f6003g = null;
                                i11 = i28;
                                h0Var = this.f5959d.f6002f;
                                if (i11 != 0) {
                                }
                                return null;
                            }
                        } else {
                            d7Var4 = this.f5959d.f6003g;
                            i11 = d7Var4.k1(i29, packageName, "subs", bundle);
                        }
                        if (i11 == 0) {
                            com.google.android.gms.internal.play_billing.b0.j("BillingClient", "highestLevelSupportedForSubs: " + i29);
                            break;
                        }
                        i29--;
                    }
                    boolean z10 = true;
                    this.f5959d.f6006j = i29 >= 5;
                    this.f5959d.f6005i = i29 >= 3;
                    if (i29 < 3) {
                        com.google.android.gms.internal.play_billing.b0.j("BillingClient", "In-app billing API does not support subscription on this device.");
                        i10 = 9;
                    } else {
                        i10 = 1;
                    }
                    int i30 = 22;
                    while (true) {
                        if (i30 < 3) {
                            break;
                        }
                        if (bundle == null) {
                            d7Var2 = this.f5959d.f6003g;
                            i11 = d7Var2.I(i30, packageName, "inapp");
                        } else {
                            d7Var = this.f5959d.f6003g;
                            i11 = d7Var.k1(i30, packageName, "inapp", bundle);
                        }
                        if (i11 == 0) {
                            this.f5959d.f6007k = i30;
                            i27 = this.f5959d.f6007k;
                            com.google.android.gms.internal.play_billing.b0.j("BillingClient", "mHighestLevelSupportedForInApp: " + i27);
                            break;
                        }
                        i30--;
                    }
                    e eVar = this.f5959d;
                    i12 = eVar.f6007k;
                    eVar.f6021y = i12 >= 22;
                    e eVar2 = this.f5959d;
                    i13 = eVar2.f6007k;
                    eVar2.f6020x = i13 >= 21;
                    e eVar3 = this.f5959d;
                    i14 = eVar3.f6007k;
                    eVar3.f6019w = i14 >= 20;
                    e eVar4 = this.f5959d;
                    i15 = eVar4.f6007k;
                    eVar4.f6018v = i15 >= 19;
                    e eVar5 = this.f5959d;
                    i16 = eVar5.f6007k;
                    eVar5.f6017u = i16 >= 18;
                    e eVar6 = this.f5959d;
                    i17 = eVar6.f6007k;
                    eVar6.f6016t = i17 >= 17;
                    e eVar7 = this.f5959d;
                    i18 = eVar7.f6007k;
                    eVar7.f6015s = i18 >= 16;
                    e eVar8 = this.f5959d;
                    i19 = eVar8.f6007k;
                    eVar8.f6014r = i19 >= 15;
                    e eVar9 = this.f5959d;
                    i20 = eVar9.f6007k;
                    eVar9.f6013q = i20 >= 14;
                    e eVar10 = this.f5959d;
                    i21 = eVar10.f6007k;
                    eVar10.f6012p = i21 >= 12;
                    e eVar11 = this.f5959d;
                    i22 = eVar11.f6007k;
                    eVar11.f6011o = i22 >= 10;
                    e eVar12 = this.f5959d;
                    i23 = eVar12.f6007k;
                    eVar12.f6010n = i23 >= 9;
                    e eVar13 = this.f5959d;
                    i24 = eVar13.f6007k;
                    eVar13.f6009m = i24 >= 8;
                    e eVar14 = this.f5959d;
                    i25 = eVar14.f6007k;
                    if (i25 < 6) {
                        z10 = false;
                    }
                    eVar14.f6008l = z10;
                    i26 = this.f5959d.f6007k;
                    if (i26 < 3) {
                        com.google.android.gms.internal.play_billing.b0.k("BillingClient", "In-app billing API version 3 is not supported on this device.");
                        i10 = 36;
                    }
                    if (i11 == 0) {
                        this.f5959d.f5997a = 2;
                        a1Var = this.f5959d.f6000d;
                        if (a1Var != null) {
                            a1Var2 = this.f5959d.f6000d;
                            z9 = this.f5959d.f6020x;
                            a1Var2.g(z9);
                        }
                    } else {
                        this.f5959d.f5997a = 0;
                        this.f5959d.f6003g = null;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
                h0Var = this.f5959d.f6002f;
                if (i11 != 0) {
                    h0Var.c(g0.d(6));
                    d(i0.f6123l);
                } else {
                    h hVar = i0.f6112a;
                    h0Var.e(g0.b(i10, 6, hVar));
                    d(hVar);
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b() {
        h0 h0Var;
        this.f5959d.f5997a = 0;
        this.f5959d.f6003g = null;
        h0Var = this.f5959d.f6002f;
        h hVar = i0.f6125n;
        h0Var.e(g0.b(24, 6, hVar));
        d(hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c() {
        synchronized (this.f5956a) {
            this.f5958c = null;
            this.f5957b = true;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Handler U;
        Future Y;
        h W;
        h0 h0Var;
        com.google.android.gms.internal.play_billing.b0.j("BillingClient", "Billing service connected.");
        this.f5959d.f6003g = c7.j(iBinder);
        Callable callable = new Callable() { // from class: com.android.billingclient.api.y
            @Override // java.util.concurrent.Callable
            public final Object call() {
                a0.this.a();
                return null;
            }
        };
        Runnable runnable = new Runnable() { // from class: com.android.billingclient.api.z
            @Override // java.lang.Runnable
            public final void run() {
                a0.this.b();
            }
        };
        e eVar = this.f5959d;
        U = eVar.U();
        Y = eVar.Y(callable, 30000L, runnable, U);
        if (Y == null) {
            e eVar2 = this.f5959d;
            W = eVar2.W();
            h0Var = eVar2.f6002f;
            h0Var.e(g0.b(25, 6, W));
            d(W);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        h0 h0Var;
        com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Billing service disconnected.");
        h0Var = this.f5959d.f6002f;
        h0Var.f(w6.B());
        this.f5959d.f6003g = null;
        this.f5959d.f5997a = 0;
        synchronized (this.f5956a) {
            c2.g gVar = this.f5958c;
            if (gVar != null) {
                gVar.b();
            }
        }
    }
}
