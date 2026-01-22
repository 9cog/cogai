package com.android.billingclient.api;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.TextUtils;
import com.android.billingclient.api.g;
import com.android.billingclient.api.j;
import com.google.android.gms.internal.play_billing.d7;
import com.google.android.gms.internal.play_billing.e6;
import com.google.android.gms.internal.play_billing.f6;
import com.google.android.gms.internal.play_billing.j5;
import com.google.android.gms.internal.play_billing.k5;
import com.google.android.gms.internal.play_billing.k6;
import com.google.android.gms.internal.play_billing.m6;
import com.google.android.gms.internal.play_billing.n5;
import com.google.android.gms.internal.play_billing.o5;
import com.google.android.gms.internal.play_billing.q5;
import com.google.android.gms.internal.play_billing.u5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class e extends d {
    private boolean A;
    private ExecutorService B;

    /* renamed from: a  reason: collision with root package name */
    private volatile int f5997a;

    /* renamed from: b  reason: collision with root package name */
    private final String f5998b;

    /* renamed from: c  reason: collision with root package name */
    private final Handler f5999c;

    /* renamed from: d  reason: collision with root package name */
    private volatile a1 f6000d;

    /* renamed from: e  reason: collision with root package name */
    private Context f6001e;

    /* renamed from: f  reason: collision with root package name */
    private h0 f6002f;

    /* renamed from: g  reason: collision with root package name */
    private volatile d7 f6003g;

    /* renamed from: h  reason: collision with root package name */
    private volatile a0 f6004h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f6005i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f6006j;

    /* renamed from: k  reason: collision with root package name */
    private int f6007k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f6008l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f6009m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f6010n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f6011o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f6012p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f6013q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f6014r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f6015s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f6016t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f6017u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f6018v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f6019w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f6020x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f6021y;

    /* renamed from: z  reason: collision with root package name */
    private m0 f6022z;

    private e(Context context, m0 m0Var, c2.o oVar, String str, String str2, c2.r rVar, h0 h0Var, ExecutorService executorService) {
        this.f5997a = 0;
        this.f5999c = new Handler(Looper.getMainLooper());
        this.f6007k = 0;
        this.f5998b = str;
        q(context, oVar, m0Var, rVar, str, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(String str, Context context, h0 h0Var, ExecutorService executorService) {
        this.f5997a = 0;
        this.f5999c = new Handler(Looper.getMainLooper());
        this.f6007k = 0;
        String X = X();
        this.f5998b = X;
        this.f6001e = context.getApplicationContext();
        e6 E = f6.E();
        E.p(X);
        E.n(this.f6001e.getPackageName());
        this.f6002f = new j0(this.f6001e, (f6) E.i());
        this.f6001e.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(String str, m0 m0Var, Context context, c2.k0 k0Var, h0 h0Var, ExecutorService executorService) {
        this.f5997a = 0;
        this.f5999c = new Handler(Looper.getMainLooper());
        this.f6007k = 0;
        this.f5998b = X();
        this.f6001e = context.getApplicationContext();
        e6 E = f6.E();
        E.p(X());
        E.n(this.f6001e.getPackageName());
        this.f6002f = new j0(this.f6001e, (f6) E.i());
        com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f6000d = new a1(this.f6001e, null, null, null, null, this.f6002f);
        this.f6022z = m0Var;
        this.f6001e.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(String str, m0 m0Var, Context context, c2.o oVar, c2.c cVar, h0 h0Var, ExecutorService executorService) {
        String X = X();
        this.f5997a = 0;
        this.f5999c = new Handler(Looper.getMainLooper());
        this.f6007k = 0;
        this.f5998b = X;
        p(context, oVar, m0Var, cVar, X, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(String str, m0 m0Var, Context context, c2.o oVar, c2.r rVar, h0 h0Var, ExecutorService executorService) {
        this(context, m0Var, oVar, X(), null, rVar, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ c2.p0 T(e eVar, String str, int i10) {
        com.google.android.gms.internal.play_billing.b0.j("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        boolean z9 = true;
        Bundle d10 = com.google.android.gms.internal.play_billing.b0.d(eVar.f6010n, eVar.f6018v, true, false, eVar.f5998b);
        List list = null;
        String str2 = null;
        while (true) {
            try {
                Bundle v12 = eVar.f6010n ? eVar.f6003g.v1(z9 != eVar.f6018v ? 9 : 19, eVar.f6001e.getPackageName(), str, str2, d10) : eVar.f6003g.k0(3, eVar.f6001e.getPackageName(), str, str2);
                w0 a10 = x0.a(v12, "BillingClient", "getPurchase()");
                h a11 = a10.a();
                if (a11 != i0.f6123l) {
                    eVar.f6002f.e(g0.b(a10.b(), 9, a11));
                    return new c2.p0(a11, list);
                }
                ArrayList<String> stringArrayList = v12.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                ArrayList<String> stringArrayList2 = v12.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                ArrayList<String> stringArrayList3 = v12.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                boolean z10 = false;
                for (int i11 = 0; i11 < stringArrayList2.size(); i11++) {
                    String str3 = stringArrayList2.get(i11);
                    String str4 = stringArrayList3.get(i11);
                    com.google.android.gms.internal.play_billing.b0.j("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i11))));
                    try {
                        Purchase purchase = new Purchase(str3, str4);
                        if (TextUtils.isEmpty(purchase.i())) {
                            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "BUG: empty/null token!");
                            z10 = true;
                        }
                        arrayList.add(purchase);
                    } catch (JSONException e10) {
                        com.google.android.gms.internal.play_billing.b0.l("BillingClient", "Got an exception trying to decode the purchase!", e10);
                        h0 h0Var = eVar.f6002f;
                        h hVar = i0.f6121j;
                        h0Var.e(g0.b(51, 9, hVar));
                        return new c2.p0(hVar, null);
                    }
                }
                if (z10) {
                    eVar.f6002f.e(g0.b(26, 9, i0.f6121j));
                }
                str2 = v12.getString("INAPP_CONTINUATION_TOKEN");
                com.google.android.gms.internal.play_billing.b0.j("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                if (TextUtils.isEmpty(str2)) {
                    return new c2.p0(i0.f6123l, arrayList);
                }
                list = null;
                z9 = true;
            } catch (Exception e11) {
                h0 h0Var2 = eVar.f6002f;
                h hVar2 = i0.f6124m;
                h0Var2.e(g0.b(52, 9, hVar2));
                com.google.android.gms.internal.play_billing.b0.l("BillingClient", "Got exception trying to get purchasesm try to reconnect", e11);
                return new c2.p0(hVar2, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler U() {
        return Looper.myLooper() == null ? this.f5999c : new Handler(Looper.myLooper());
    }

    private final h V(final h hVar) {
        if (Thread.interrupted()) {
            return hVar;
        }
        this.f5999c.post(new Runnable() { // from class: com.android.billingclient.api.b1
            @Override // java.lang.Runnable
            public final void run() {
                e.this.I(hVar);
            }
        });
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h W() {
        return (this.f5997a == 0 || this.f5997a == 3) ? i0.f6124m : i0.f6121j;
    }

    @SuppressLint({"PrivateApi"})
    private static String X() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return "6.2.0";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Future Y(Callable callable, long j10, final Runnable runnable, Handler handler) {
        if (this.B == null) {
            this.B = Executors.newFixedThreadPool(com.google.android.gms.internal.play_billing.b0.f6773a, new u(this));
        }
        try {
            final Future submit = this.B.submit(callable);
            handler.postDelayed(new Runnable() { // from class: c2.b1
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = submit;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    Runnable runnable2 = runnable;
                    future.cancel(true);
                    com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }, (long) (j10 * 0.95d));
            return submit;
        } catch (Exception e10) {
            com.google.android.gms.internal.play_billing.b0.l("BillingClient", "Async task throws exception!", e10);
            return null;
        }
    }

    private final void Z(String str, final c2.m mVar) {
        if (!h()) {
            h0 h0Var = this.f6002f;
            h hVar = i0.f6124m;
            h0Var.e(g0.b(2, 11, hVar));
            mVar.a(hVar, null);
        } else if (Y(new w(this, str, mVar), 30000L, new Runnable() { // from class: com.android.billingclient.api.q
            @Override // java.lang.Runnable
            public final void run() {
                e.this.O(mVar);
            }
        }, U()) == null) {
            h W = W();
            this.f6002f.e(g0.b(25, 11, W));
            mVar.a(W, null);
        }
    }

    private final void a0(String str, final c2.n nVar) {
        if (!h()) {
            h0 h0Var = this.f6002f;
            h hVar = i0.f6124m;
            h0Var.e(g0.b(2, 9, hVar));
            nVar.a(hVar, com.google.android.gms.internal.play_billing.j.A());
        } else if (TextUtils.isEmpty(str)) {
            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Please provide a valid product type.");
            h0 h0Var2 = this.f6002f;
            h hVar2 = i0.f6118g;
            h0Var2.e(g0.b(50, 9, hVar2));
            nVar.a(hVar2, com.google.android.gms.internal.play_billing.j.A());
        } else if (Y(new v(this, str, nVar), 30000L, new Runnable() { // from class: com.android.billingclient.api.l
            @Override // java.lang.Runnable
            public final void run() {
                e.this.Q(nVar);
            }
        }, U()) == null) {
            h W = W();
            this.f6002f.e(g0.b(25, 9, W));
            nVar.a(W, com.google.android.gms.internal.play_billing.j.A());
        }
    }

    private final void b0(h hVar, int i10, int i11) {
        o5 o5Var = null;
        k5 k5Var = null;
        if (hVar.b() == 0) {
            h0 h0Var = this.f6002f;
            int i12 = g0.f6061a;
            try {
                n5 E = o5.E();
                E.p(5);
                k6 D = m6.D();
                D.n(i11);
                E.n((m6) D.i());
                o5Var = (o5) E.i();
            } catch (Exception e10) {
                com.google.android.gms.internal.play_billing.b0.l("BillingLogger", "Unable to create logging payload", e10);
            }
            h0Var.c(o5Var);
            return;
        }
        h0 h0Var2 = this.f6002f;
        int i13 = g0.f6061a;
        try {
            j5 G = k5.G();
            q5 G2 = u5.G();
            G2.q(hVar.b());
            G2.p(hVar.a());
            G2.r(i10);
            G.n(G2);
            G.q(5);
            k6 D2 = m6.D();
            D2.n(i11);
            G.p((m6) D2.i());
            k5Var = (k5) G.i();
        } catch (Exception e11) {
            com.google.android.gms.internal.play_billing.b0.l("BillingLogger", "Unable to create logging payload", e11);
        }
        h0Var2.e(k5Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ f0 h0(e eVar, String str) {
        com.google.android.gms.internal.play_billing.b0.j("BillingClient", "Querying purchase history, item type: ".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        Bundle d10 = com.google.android.gms.internal.play_billing.b0.d(eVar.f6010n, eVar.f6018v, true, false, eVar.f5998b);
        String str2 = null;
        while (eVar.f6008l) {
            try {
                Bundle O = eVar.f6003g.O(6, eVar.f6001e.getPackageName(), str, str2, d10);
                w0 a10 = x0.a(O, "BillingClient", "getPurchaseHistory()");
                h a11 = a10.a();
                if (a11 != i0.f6123l) {
                    eVar.f6002f.e(g0.b(a10.b(), 11, a11));
                    return new f0(a11, null);
                }
                ArrayList<String> stringArrayList = O.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                ArrayList<String> stringArrayList2 = O.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                ArrayList<String> stringArrayList3 = O.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                boolean z9 = false;
                for (int i10 = 0; i10 < stringArrayList2.size(); i10++) {
                    String str3 = stringArrayList2.get(i10);
                    String str4 = stringArrayList3.get(i10);
                    com.google.android.gms.internal.play_billing.b0.j("BillingClient", "Purchase record found for sku : ".concat(String.valueOf(stringArrayList.get(i10))));
                    try {
                        PurchaseHistoryRecord purchaseHistoryRecord = new PurchaseHistoryRecord(str3, str4);
                        if (TextUtils.isEmpty(purchaseHistoryRecord.e())) {
                            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "BUG: empty/null token!");
                            z9 = true;
                        }
                        arrayList.add(purchaseHistoryRecord);
                    } catch (JSONException e10) {
                        com.google.android.gms.internal.play_billing.b0.l("BillingClient", "Got an exception trying to decode the purchase!", e10);
                        h0 h0Var = eVar.f6002f;
                        h hVar = i0.f6121j;
                        h0Var.e(g0.b(51, 11, hVar));
                        return new f0(hVar, null);
                    }
                }
                if (z9) {
                    eVar.f6002f.e(g0.b(26, 11, i0.f6121j));
                }
                str2 = O.getString("INAPP_CONTINUATION_TOKEN");
                com.google.android.gms.internal.play_billing.b0.j("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                if (TextUtils.isEmpty(str2)) {
                    return new f0(i0.f6123l, arrayList);
                }
            } catch (RemoteException e11) {
                com.google.android.gms.internal.play_billing.b0.l("BillingClient", "Got exception trying to get purchase history, try to reconnect", e11);
                h0 h0Var2 = eVar.f6002f;
                h hVar2 = i0.f6124m;
                h0Var2.e(g0.b(59, 11, hVar2));
                return new f0(hVar2, null);
            }
        }
        com.google.android.gms.internal.play_billing.b0.k("BillingClient", "getPurchaseHistory is not supported on current device");
        return new f0(i0.f6128q, null);
    }

    private void p(Context context, c2.o oVar, m0 m0Var, c2.c cVar, String str, h0 h0Var) {
        this.f6001e = context.getApplicationContext();
        e6 E = f6.E();
        E.p(str);
        E.n(this.f6001e.getPackageName());
        if (h0Var == null) {
            h0Var = new j0(this.f6001e, (f6) E.i());
        }
        this.f6002f = h0Var;
        if (oVar == null) {
            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f6000d = new a1(this.f6001e, oVar, null, cVar, null, this.f6002f);
        this.f6022z = m0Var;
        this.A = cVar != null;
        this.f6001e.getPackageName();
    }

    private void q(Context context, c2.o oVar, m0 m0Var, c2.r rVar, String str, h0 h0Var) {
        this.f6001e = context.getApplicationContext();
        e6 E = f6.E();
        E.p(str);
        E.n(this.f6001e.getPackageName());
        if (h0Var == null) {
            h0Var = new j0(this.f6001e, (f6) E.i());
        }
        this.f6002f = h0Var;
        if (oVar == null) {
            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f6000d = new a1(this.f6001e, oVar, null, null, rVar, this.f6002f);
        this.f6022z = m0Var;
        this.A = rVar != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H(c2.b bVar) {
        h0 h0Var = this.f6002f;
        h hVar = i0.f6125n;
        h0Var.e(g0.b(24, 3, hVar));
        bVar.a(hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void I(h hVar) {
        if (this.f6000d.d() != null) {
            this.f6000d.d().a(hVar, null);
        } else {
            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "No valid listener is set in BroadcastManager");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void J(c2.j jVar, c2.i iVar) {
        h0 h0Var = this.f6002f;
        h hVar = i0.f6125n;
        h0Var.e(g0.b(24, 4, hVar));
        jVar.a(hVar, iVar.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void K(c2.f fVar) {
        h0 h0Var = this.f6002f;
        h hVar = i0.f6125n;
        h0Var.e(g0.b(24, 15, hVar));
        fVar.a(hVar, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void L(c2.h hVar) {
        h0 h0Var = this.f6002f;
        h hVar2 = i0.f6125n;
        h0Var.e(g0.b(24, 13, hVar2));
        hVar.a(hVar2, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void M(c2.d dVar) {
        h0 h0Var = this.f6002f;
        h hVar = i0.f6125n;
        h0Var.e(g0.b(24, 14, hVar));
        dVar.a(hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void N(c2.l lVar) {
        h0 h0Var = this.f6002f;
        h hVar = i0.f6125n;
        h0Var.e(g0.b(24, 7, hVar));
        lVar.a(hVar, new ArrayList());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void O(c2.m mVar) {
        h0 h0Var = this.f6002f;
        h hVar = i0.f6125n;
        h0Var.e(g0.b(24, 11, hVar));
        mVar.a(hVar, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Q(c2.n nVar) {
        h0 h0Var = this.f6002f;
        h hVar = i0.f6125n;
        h0Var.e(g0.b(24, 9, hVar));
        nVar.a(hVar, com.google.android.gms.internal.play_billing.j.A());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void R(c2.e eVar) {
        h0 h0Var = this.f6002f;
        h hVar = i0.f6125n;
        h0Var.e(g0.b(24, 16, hVar));
        eVar.a(hVar);
    }

    @Override // com.android.billingclient.api.d
    public final void a(final c2.a aVar, final c2.b bVar) {
        if (!h()) {
            h0 h0Var = this.f6002f;
            h hVar = i0.f6124m;
            h0Var.e(g0.b(2, 3, hVar));
            bVar.a(hVar);
        } else if (TextUtils.isEmpty(aVar.a())) {
            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Please provide a valid purchase token.");
            h0 h0Var2 = this.f6002f;
            h hVar2 = i0.f6120i;
            h0Var2.e(g0.b(26, 3, hVar2));
            bVar.a(hVar2);
        } else if (!this.f6010n) {
            h0 h0Var3 = this.f6002f;
            h hVar3 = i0.f6113b;
            h0Var3.e(g0.b(27, 3, hVar3));
            bVar.a(hVar3);
        } else if (Y(new Callable() { // from class: com.android.billingclient.api.f1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                e.this.l0(aVar, bVar);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.g1
            @Override // java.lang.Runnable
            public final void run() {
                e.this.H(bVar);
            }
        }, U()) == null) {
            h W = W();
            this.f6002f.e(g0.b(25, 3, W));
            bVar.a(W);
        }
    }

    @Override // com.android.billingclient.api.d
    public final void b(final c2.i iVar, final c2.j jVar) {
        if (!h()) {
            h0 h0Var = this.f6002f;
            h hVar = i0.f6124m;
            h0Var.e(g0.b(2, 4, hVar));
            jVar.a(hVar, iVar.a());
        } else if (Y(new Callable() { // from class: com.android.billingclient.api.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                e.this.m0(iVar, jVar);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.p
            @Override // java.lang.Runnable
            public final void run() {
                e.this.J(jVar, iVar);
            }
        }, U()) == null) {
            h W = W();
            this.f6002f.e(g0.b(25, 4, W));
            jVar.a(W, iVar.a());
        }
    }

    @Override // com.android.billingclient.api.d
    public void c(final c2.f fVar) {
        if (!h()) {
            h0 h0Var = this.f6002f;
            h hVar = i0.f6124m;
            h0Var.e(g0.b(2, 15, hVar));
            fVar.a(hVar, null);
        } else if (this.f6020x) {
            if (Y(new Callable() { // from class: com.android.billingclient.api.j1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    e.this.p0(fVar);
                    return null;
                }
            }, 30000L, new Runnable() { // from class: com.android.billingclient.api.k1
                @Override // java.lang.Runnable
                public final void run() {
                    e.this.K(fVar);
                }
            }, U()) == null) {
                h W = W();
                this.f6002f.e(g0.b(25, 15, W));
                fVar.a(W, null);
            }
        } else {
            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Current client doesn't support alternative billing only.");
            h0 h0Var2 = this.f6002f;
            h hVar2 = i0.E;
            h0Var2.e(g0.b(66, 15, hVar2));
            fVar.a(hVar2, null);
        }
    }

    @Override // com.android.billingclient.api.d
    public final void d() {
        this.f6002f.c(g0.d(12));
        try {
            try {
                if (this.f6000d != null) {
                    this.f6000d.f();
                }
                if (this.f6004h != null) {
                    this.f6004h.c();
                }
                if (this.f6004h != null && this.f6003g != null) {
                    com.google.android.gms.internal.play_billing.b0.j("BillingClient", "Unbinding from service.");
                    this.f6001e.unbindService(this.f6004h);
                    this.f6004h = null;
                }
                this.f6003g = null;
                ExecutorService executorService = this.B;
                if (executorService != null) {
                    executorService.shutdownNow();
                    this.B = null;
                }
            } catch (Exception e10) {
                com.google.android.gms.internal.play_billing.b0.l("BillingClient", "There was an exception while ending connection!", e10);
            }
        } finally {
            this.f5997a = 3;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Bundle d0(int i10, String str, String str2, g gVar, Bundle bundle) {
        return this.f6003g.P0(i10, this.f6001e.getPackageName(), str, str2, null, bundle);
    }

    @Override // com.android.billingclient.api.d
    public void e(c2.k kVar, final c2.h hVar) {
        if (!h()) {
            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Service disconnected.");
            h0 h0Var = this.f6002f;
            h hVar2 = i0.f6124m;
            h0Var.e(g0.b(2, 13, hVar2));
            hVar.a(hVar2, null);
        } else if (!this.f6017u) {
            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Current client doesn't support get billing config.");
            h0 h0Var2 = this.f6002f;
            h hVar3 = i0.A;
            h0Var2.e(g0.b(32, 13, hVar3));
            hVar.a(hVar3, null);
        } else {
            String str = this.f5998b;
            final Bundle bundle = new Bundle();
            bundle.putString("playBillingLibraryVersion", str);
            if (Y(new Callable() { // from class: com.android.billingclient.api.h1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    e.this.n0(bundle, hVar);
                    return null;
                }
            }, 30000L, new Runnable() { // from class: com.android.billingclient.api.i1
                @Override // java.lang.Runnable
                public final void run() {
                    e.this.L(hVar);
                }
            }, U()) == null) {
                h W = W();
                this.f6002f.e(g0.b(25, 13, W));
                hVar.a(W, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Bundle e0(String str, String str2) {
        return this.f6003g.n0(3, this.f6001e.getPackageName(), str, str2, null);
    }

    @Override // com.android.billingclient.api.d
    public void f(final c2.d dVar) {
        if (!h()) {
            h0 h0Var = this.f6002f;
            h hVar = i0.f6124m;
            h0Var.e(g0.b(2, 14, hVar));
            dVar.a(hVar);
        } else if (this.f6020x) {
            if (Y(new Callable() { // from class: com.android.billingclient.api.m
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    e.this.q0(dVar);
                    return null;
                }
            }, 30000L, new Runnable() { // from class: com.android.billingclient.api.n
                @Override // java.lang.Runnable
                public final void run() {
                    e.this.M(dVar);
                }
            }, U()) == null) {
                h W = W();
                this.f6002f.e(g0.b(25, 14, W));
                dVar.a(W);
            }
        } else {
            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Current client doesn't support alternative billing only.");
            h0 h0Var2 = this.f6002f;
            h hVar2 = i0.E;
            h0Var2.e(g0.b(66, 14, hVar2));
            dVar.a(hVar2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.android.billingclient.api.d
    public final h g(String str) {
        char c10;
        if (!h()) {
            h hVar = i0.f6124m;
            if (hVar.b() != 0) {
                this.f6002f.e(g0.b(2, 5, hVar));
            } else {
                this.f6002f.c(g0.d(5));
            }
            return hVar;
        }
        h hVar2 = i0.f6112a;
        switch (str.hashCode()) {
            case -422092961:
                if (str.equals("subscriptionsUpdate")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            case 96321:
                if (str.equals("aaa")) {
                    c10 = 4;
                    break;
                }
                c10 = 65535;
                break;
            case 97314:
                if (str.equals("bbb")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case 98307:
                if (str.equals("ccc")) {
                    c10 = 6;
                    break;
                }
                c10 = 65535;
                break;
            case 99300:
                if (str.equals("ddd")) {
                    c10 = 5;
                    break;
                }
                c10 = 65535;
                break;
            case 100293:
                if (str.equals("eee")) {
                    c10 = 7;
                    break;
                }
                c10 = 65535;
                break;
            case 101286:
                if (str.equals("fff")) {
                    c10 = '\b';
                    break;
                }
                c10 = 65535;
                break;
            case 102279:
                if (str.equals("ggg")) {
                    c10 = '\t';
                    break;
                }
                c10 = 65535;
                break;
            case 103272:
                if (str.equals("hhh")) {
                    c10 = '\n';
                    break;
                }
                c10 = 65535;
                break;
            case 104265:
                if (str.equals("iii")) {
                    c10 = 11;
                    break;
                }
                c10 = 65535;
                break;
            case 105258:
                if (str.equals("jjj")) {
                    c10 = '\f';
                    break;
                }
                c10 = 65535;
                break;
            case 106251:
                if (str.equals("kkk")) {
                    c10 = '\r';
                    break;
                }
                c10 = 65535;
                break;
            case 207616302:
                if (str.equals("priceChangeConfirmation")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            case 1987365622:
                if (str.equals("subscriptions")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        switch (c10) {
            case 0:
                h hVar3 = this.f6005i ? i0.f6123l : i0.f6126o;
                b0(hVar3, 9, 2);
                return hVar3;
            case 1:
                h hVar4 = this.f6006j ? i0.f6123l : i0.f6127p;
                b0(hVar4, 10, 3);
                return hVar4;
            case 2:
                h hVar5 = this.f6009m ? i0.f6123l : i0.f6129r;
                b0(hVar5, 35, 4);
                return hVar5;
            case 3:
                h hVar6 = this.f6012p ? i0.f6123l : i0.f6134w;
                b0(hVar6, 30, 5);
                return hVar6;
            case 4:
                h hVar7 = this.f6014r ? i0.f6123l : i0.f6130s;
                b0(hVar7, 31, 6);
                return hVar7;
            case 5:
                h hVar8 = this.f6013q ? i0.f6123l : i0.f6132u;
                b0(hVar8, 21, 7);
                return hVar8;
            case 6:
                h hVar9 = this.f6015s ? i0.f6123l : i0.f6131t;
                b0(hVar9, 19, 8);
                return hVar9;
            case 7:
                h hVar10 = this.f6015s ? i0.f6123l : i0.f6131t;
                b0(hVar10, 61, 9);
                return hVar10;
            case '\b':
                h hVar11 = this.f6016t ? i0.f6123l : i0.f6133v;
                b0(hVar11, 20, 10);
                return hVar11;
            case '\t':
                h hVar12 = this.f6017u ? i0.f6123l : i0.A;
                b0(hVar12, 32, 11);
                return hVar12;
            case '\n':
                h hVar13 = this.f6017u ? i0.f6123l : i0.B;
                b0(hVar13, 33, 12);
                return hVar13;
            case 11:
                h hVar14 = this.f6019w ? i0.f6123l : i0.D;
                b0(hVar14, 60, 13);
                return hVar14;
            case '\f':
                h hVar15 = this.f6020x ? i0.f6123l : i0.E;
                b0(hVar15, 66, 14);
                return hVar15;
            case '\r':
                h hVar16 = this.f6021y ? i0.f6123l : i0.f6136y;
                b0(hVar16, 103, 18);
                return hVar16;
            default:
                com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Unsupported feature: ".concat(str));
                h hVar17 = i0.f6137z;
                b0(hVar17, 34, 1);
                return hVar17;
        }
    }

    @Override // com.android.billingclient.api.d
    public final boolean h() {
        return (this.f5997a != 2 || this.f6003g == null || this.f6004h == null) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0421 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0466 A[Catch: Exception -> 0x04d0, CancellationException -> 0x04e7, TimeoutException -> 0x04e9, TRY_ENTER, TryCatch #4 {CancellationException -> 0x04e7, TimeoutException -> 0x04e9, Exception -> 0x04d0, blocks: (B:183:0x0466, B:185:0x0478, B:187:0x048c, B:190:0x04aa, B:192:0x04b6), top: B:210:0x0464 }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0478 A[Catch: Exception -> 0x04d0, CancellationException -> 0x04e7, TimeoutException -> 0x04e9, TryCatch #4 {CancellationException -> 0x04e7, TimeoutException -> 0x04e9, Exception -> 0x04d0, blocks: (B:183:0x0466, B:185:0x0478, B:187:0x048c, B:190:0x04aa, B:192:0x04b6), top: B:210:0x0464 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ba  */
    @Override // com.android.billingclient.api.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h i(Activity activity, final g gVar) {
        final String d10;
        final String e10;
        String str;
        String str2;
        int i10;
        Callable callable;
        long j10;
        Runnable runnable;
        Handler handler;
        e eVar;
        Future Y;
        int b10;
        String str3;
        boolean z9;
        String str4;
        SkuDetails skuDetails;
        g.b bVar;
        String str5;
        String str6;
        String str7;
        boolean z10;
        String h10;
        Intent intent;
        String str8;
        g.b bVar2;
        h0 h0Var;
        h hVar;
        k5 b11;
        final e eVar2 = this;
        if (eVar2.f6000d == null || eVar2.f6000d.d() == null) {
            h0 h0Var2 = eVar2.f6002f;
            h hVar2 = i0.F;
            h0Var2.e(g0.b(12, 2, hVar2));
            return hVar2;
        }
        if (h()) {
            ArrayList<SkuDetails> h11 = gVar.h();
            List i11 = gVar.i();
            SkuDetails skuDetails2 = (SkuDetails) com.google.android.gms.internal.play_billing.o.a(h11, null);
            g.b bVar3 = (g.b) com.google.android.gms.internal.play_billing.o.a(i11, null);
            if (skuDetails2 != null) {
                d10 = skuDetails2.a();
                e10 = skuDetails2.b();
            } else {
                d10 = bVar3.b().d();
                e10 = bVar3.b().e();
            }
            if (!e10.equals("subs") || eVar2.f6005i) {
                if (gVar.r() && !eVar2.f6008l) {
                    com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Current client doesn't support extra params for buy intent.");
                    h0 h0Var3 = eVar2.f6002f;
                    h hVar3 = i0.f6119h;
                    h0Var3.e(g0.b(18, 2, hVar3));
                    eVar2.V(hVar3);
                    return hVar3;
                } else if (h11.size() > 1 && !eVar2.f6015s) {
                    com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Current client doesn't support multi-item purchases.");
                    h0 h0Var4 = eVar2.f6002f;
                    h hVar4 = i0.f6131t;
                    h0Var4.e(g0.b(19, 2, hVar4));
                    eVar2.V(hVar4);
                    return hVar4;
                } else if (!i11.isEmpty() && !eVar2.f6016t) {
                    com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    h0 h0Var5 = eVar2.f6002f;
                    h hVar5 = i0.f6133v;
                    h0Var5.e(g0.b(20, 2, hVar5));
                    eVar2.V(hVar5);
                    return hVar5;
                } else {
                    if (eVar2.f6008l) {
                        boolean z11 = eVar2.f6010n;
                        boolean z12 = eVar2.A;
                        String str9 = eVar2.f5998b;
                        final Bundle bundle = new Bundle();
                        bundle.putString("playBillingLibraryVersion", str9);
                        if (gVar.c() != 0) {
                            b10 = gVar.c();
                        } else {
                            if (gVar.b() != 0) {
                                b10 = gVar.b();
                            }
                            if (!TextUtils.isEmpty(gVar.d())) {
                                bundle.putString("accountId", gVar.d());
                            }
                            if (!TextUtils.isEmpty(gVar.e())) {
                                bundle.putString("obfuscatedProfileId", gVar.e());
                            }
                            if (gVar.q()) {
                                bundle.putBoolean("isOfferPersonalizedByDeveloper", true);
                            }
                            if (!TextUtils.isEmpty(null)) {
                                bundle.putStringArrayList("skusToReplace", new ArrayList<>(Arrays.asList(null)));
                            }
                            if (!TextUtils.isEmpty(gVar.f())) {
                                bundle.putString("oldSkuPurchaseToken", gVar.f());
                            }
                            str3 = null;
                            if (!TextUtils.isEmpty(null)) {
                                bundle.putString("oldSkuPurchaseId", null);
                            }
                            if (!TextUtils.isEmpty(gVar.g())) {
                                bundle.putString("originalExternalTransactionId", gVar.g());
                                str3 = null;
                            }
                            if (!TextUtils.isEmpty(str3)) {
                                bundle.putString("paymentsPurchaseParams", str3);
                            }
                            if (z11) {
                                z9 = true;
                            } else {
                                z9 = true;
                                bundle.putBoolean("enablePendingPurchases", true);
                            }
                            if (z12) {
                                bundle.putBoolean("enableAlternativeBilling", z9);
                            }
                            str = "BUY_INTENT";
                            final String str10 = e10;
                            if (h11.isEmpty()) {
                                ArrayList<String> arrayList = new ArrayList<>();
                                ArrayList<String> arrayList2 = new ArrayList<>();
                                str5 = d10;
                                ArrayList<String> arrayList3 = new ArrayList<>();
                                str4 = "proxyPackageVersion";
                                ArrayList<Integer> arrayList4 = new ArrayList<>();
                                str6 = "BillingClient";
                                ArrayList<String> arrayList5 = new ArrayList<>();
                                boolean z13 = false;
                                boolean z14 = false;
                                boolean z15 = false;
                                boolean z16 = false;
                                for (SkuDetails skuDetails3 : h11) {
                                    if (skuDetails3.h().isEmpty()) {
                                        bVar2 = bVar3;
                                    } else {
                                        bVar2 = bVar3;
                                        arrayList.add(skuDetails3.h());
                                    }
                                    String e11 = skuDetails3.e();
                                    SkuDetails skuDetails4 = skuDetails2;
                                    String d11 = skuDetails3.d();
                                    int c10 = skuDetails3.c();
                                    String g10 = skuDetails3.g();
                                    arrayList2.add(e11);
                                    z13 |= !TextUtils.isEmpty(e11);
                                    arrayList3.add(d11);
                                    z14 |= !TextUtils.isEmpty(d11);
                                    arrayList4.add(Integer.valueOf(c10));
                                    z15 |= c10 != 0;
                                    z16 |= !TextUtils.isEmpty(g10);
                                    arrayList5.add(g10);
                                    bVar3 = bVar2;
                                    skuDetails2 = skuDetails4;
                                }
                                skuDetails = skuDetails2;
                                bVar = bVar3;
                                if (!arrayList.isEmpty()) {
                                    bundle.putStringArrayList("skuDetailsTokens", arrayList);
                                }
                                if (z13) {
                                    bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList2);
                                }
                                if (z14) {
                                    bundle.putStringArrayList("SKU_OFFER_ID_LIST", arrayList3);
                                }
                                if (z15) {
                                    bundle.putIntegerArrayList("SKU_OFFER_TYPE_LIST", arrayList4);
                                }
                                if (z16) {
                                    bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList5);
                                }
                                if (h11.size() > 1) {
                                    ArrayList<String> arrayList6 = new ArrayList<>(h11.size() - 1);
                                    ArrayList<String> arrayList7 = new ArrayList<>(h11.size() - 1);
                                    for (int i12 = 1; i12 < h11.size(); i12++) {
                                        arrayList6.add(((SkuDetails) h11.get(i12)).a());
                                        arrayList7.add(((SkuDetails) h11.get(i12)).b());
                                    }
                                    bundle.putStringArrayList("additionalSkus", arrayList6);
                                    bundle.putStringArrayList("additionalSkuTypes", arrayList7);
                                }
                            } else {
                                str4 = "proxyPackageVersion";
                                skuDetails = skuDetails2;
                                bVar = bVar3;
                                str5 = d10;
                                str6 = "BillingClient";
                                ArrayList<String> arrayList8 = new ArrayList<>(i11.size() - 1);
                                ArrayList<String> arrayList9 = new ArrayList<>(i11.size() - 1);
                                ArrayList<String> arrayList10 = new ArrayList<>();
                                ArrayList<String> arrayList11 = new ArrayList<>();
                                ArrayList<String> arrayList12 = new ArrayList<>();
                                for (int i13 = 0; i13 < i11.size(); i13++) {
                                    g.b bVar4 = (g.b) i11.get(i13);
                                    i b12 = bVar4.b();
                                    if (!b12.i().isEmpty()) {
                                        arrayList10.add(b12.i());
                                    }
                                    arrayList11.add(bVar4.c());
                                    if (!TextUtils.isEmpty(b12.j())) {
                                        arrayList12.add(b12.j());
                                    }
                                    if (i13 > 0) {
                                        arrayList8.add(((g.b) i11.get(i13)).b().d());
                                        arrayList9.add(((g.b) i11.get(i13)).b().e());
                                    }
                                }
                                bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList11);
                                if (!arrayList10.isEmpty()) {
                                    bundle.putStringArrayList("skuDetailsTokens", arrayList10);
                                }
                                if (!arrayList12.isEmpty()) {
                                    bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList12);
                                }
                                if (!arrayList8.isEmpty()) {
                                    bundle.putStringArrayList("additionalSkus", arrayList8);
                                    bundle.putStringArrayList("additionalSkuTypes", arrayList9);
                                }
                            }
                            eVar2 = this;
                            if (!bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !eVar2.f6013q) {
                                h0 h0Var6 = eVar2.f6002f;
                                h hVar6 = i0.f6132u;
                                h0Var6.e(g0.b(21, 2, hVar6));
                                eVar2.V(hVar6);
                                return hVar6;
                            }
                            if (skuDetails == null && !TextUtils.isEmpty(skuDetails.f())) {
                                h10 = skuDetails.f();
                            } else if (bVar != null || TextUtils.isEmpty(bVar.b().h())) {
                                str7 = null;
                                z10 = false;
                                if (!TextUtils.isEmpty(str7)) {
                                    bundle.putString("accountName", str7);
                                }
                                intent = activity.getIntent();
                                if (intent == null) {
                                    str2 = str6;
                                    com.google.android.gms.internal.play_billing.b0.k(str2, "Activity's intent is null.");
                                } else {
                                    str2 = str6;
                                    if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                                        String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                                        bundle.putString("proxyPackage", stringExtra);
                                        try {
                                            str8 = str4;
                                            try {
                                                bundle.putString(str8, eVar2.f6001e.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                                            } catch (PackageManager.NameNotFoundException unused) {
                                                bundle.putString(str8, "package not found");
                                                if (eVar2.f6016t) {
                                                }
                                                i10 = 78;
                                                final String str11 = str5;
                                                Callable callable2 = new Callable() { // from class: com.android.billingclient.api.t
                                                    @Override // java.util.concurrent.Callable
                                                    public final Object call() {
                                                        return e.this.d0(r2, str11, str10, gVar, bundle);
                                                    }
                                                };
                                                j10 = 5000;
                                                runnable = null;
                                                handler = eVar2.f5999c;
                                                eVar = this;
                                                callable = callable2;
                                                Y = eVar.Y(callable, j10, runnable, handler);
                                                if (Y != null) {
                                                }
                                            }
                                        } catch (PackageManager.NameNotFoundException unused2) {
                                            str8 = str4;
                                        }
                                    }
                                }
                                final int i14 = (eVar2.f6016t || i11.isEmpty()) ? (eVar2.f6014r || !z10) ? !eVar2.f6010n ? 9 : 6 : 15 : 17;
                                i10 = 78;
                                final String str112 = str5;
                                Callable callable22 = new Callable() { // from class: com.android.billingclient.api.t
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        return e.this.d0(i14, str112, str10, gVar, bundle);
                                    }
                                };
                                j10 = 5000;
                                runnable = null;
                                handler = eVar2.f5999c;
                                eVar = this;
                                callable = callable22;
                            } else {
                                h10 = bVar.b().h();
                            }
                            bundle.putString("skuPackageName", h10);
                            str7 = null;
                            z10 = true;
                            if (!TextUtils.isEmpty(str7)) {
                            }
                            intent = activity.getIntent();
                            if (intent == null) {
                            }
                            if (eVar2.f6016t) {
                            }
                            i10 = 78;
                            final String str1122 = str5;
                            Callable callable222 = new Callable() { // from class: com.android.billingclient.api.t
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    return e.this.d0(i14, str1122, str10, gVar, bundle);
                                }
                            };
                            j10 = 5000;
                            runnable = null;
                            handler = eVar2.f5999c;
                            eVar = this;
                            callable = callable222;
                        }
                        bundle.putInt("prorationMode", b10);
                        if (!TextUtils.isEmpty(gVar.d())) {
                        }
                        if (!TextUtils.isEmpty(gVar.e())) {
                        }
                        if (gVar.q()) {
                        }
                        if (!TextUtils.isEmpty(null)) {
                        }
                        if (!TextUtils.isEmpty(gVar.f())) {
                        }
                        str3 = null;
                        if (!TextUtils.isEmpty(null)) {
                        }
                        if (!TextUtils.isEmpty(gVar.g())) {
                        }
                        if (!TextUtils.isEmpty(str3)) {
                        }
                        if (z11) {
                        }
                        if (z12) {
                        }
                        str = "BUY_INTENT";
                        final String str102 = e10;
                        if (h11.isEmpty()) {
                        }
                        eVar2 = this;
                        if (!bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST")) {
                        }
                        if (skuDetails == null) {
                        }
                        if (bVar != null) {
                        }
                        str7 = null;
                        z10 = false;
                        if (!TextUtils.isEmpty(str7)) {
                        }
                        intent = activity.getIntent();
                        if (intent == null) {
                        }
                        if (eVar2.f6016t) {
                        }
                        i10 = 78;
                        final String str11222 = str5;
                        Callable callable2222 = new Callable() { // from class: com.android.billingclient.api.t
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return e.this.d0(i14, str11222, str102, gVar, bundle);
                            }
                        };
                        j10 = 5000;
                        runnable = null;
                        handler = eVar2.f5999c;
                        eVar = this;
                        callable = callable2222;
                    } else {
                        str = "BUY_INTENT";
                        str2 = "BillingClient";
                        i10 = 80;
                        callable = new Callable() { // from class: com.android.billingclient.api.c1
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return e.this.e0(d10, e10);
                            }
                        };
                        j10 = 5000;
                        runnable = null;
                        handler = eVar2.f5999c;
                        eVar = this;
                    }
                    Y = eVar.Y(callable, j10, runnable, handler);
                    try {
                        if (Y != null) {
                            h0 h0Var7 = eVar2.f6002f;
                            h hVar7 = i0.f6124m;
                            h0Var7.e(g0.b(25, 2, hVar7));
                            eVar2.V(hVar7);
                            return hVar7;
                        }
                        Bundle bundle2 = (Bundle) Y.get(5000L, TimeUnit.MILLISECONDS);
                        int b13 = com.google.android.gms.internal.play_billing.b0.b(bundle2, str2);
                        String g11 = com.google.android.gms.internal.play_billing.b0.g(bundle2, str2);
                        if (b13 == 0) {
                            Intent intent2 = new Intent(activity, ProxyBillingActivity.class);
                            String str12 = str;
                            intent2.putExtra(str12, (PendingIntent) bundle2.getParcelable(str12));
                            activity.startActivity(intent2);
                            return i0.f6123l;
                        }
                        com.google.android.gms.internal.play_billing.b0.k(str2, "Unable to buy item, Error response code: " + b13);
                        h a10 = i0.a(b13, g11);
                        h0 h0Var8 = eVar2.f6002f;
                        if (bundle2 != null) {
                            i10 = 23;
                        }
                        h0Var8.e(g0.b(i10, 2, a10));
                        eVar2.V(a10);
                        return a10;
                    } catch (CancellationException e12) {
                        e = e12;
                        com.google.android.gms.internal.play_billing.b0.l(str2, "Time out while launching billing flow. Try to reconnect", e);
                        h0 h0Var9 = eVar2.f6002f;
                        h hVar8 = i0.f6125n;
                        h0Var9.e(g0.b(4, 2, hVar8));
                        eVar2.V(hVar8);
                        return hVar8;
                    } catch (TimeoutException e13) {
                        e = e13;
                        com.google.android.gms.internal.play_billing.b0.l(str2, "Time out while launching billing flow. Try to reconnect", e);
                        h0 h0Var92 = eVar2.f6002f;
                        h hVar82 = i0.f6125n;
                        h0Var92.e(g0.b(4, 2, hVar82));
                        eVar2.V(hVar82);
                        return hVar82;
                    } catch (Exception e14) {
                        com.google.android.gms.internal.play_billing.b0.l(str2, "Exception while launching billing flow. Try to reconnect", e14);
                        h0 h0Var10 = eVar2.f6002f;
                        h hVar9 = i0.f6124m;
                        h0Var10.e(g0.b(5, 2, hVar9));
                        eVar2.V(hVar9);
                        return hVar9;
                    }
                }
            }
            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Current client doesn't support subscriptions.");
            h0Var = eVar2.f6002f;
            hVar = i0.f6126o;
            b11 = g0.b(9, 2, hVar);
        } else {
            h0Var = eVar2.f6002f;
            hVar = i0.f6124m;
            b11 = g0.b(2, 2, hVar);
        }
        h0Var.e(b11);
        eVar2.V(hVar);
        return hVar;
    }

    @Override // com.android.billingclient.api.d
    public final void k(final j jVar, final c2.l lVar) {
        if (!h()) {
            h0 h0Var = this.f6002f;
            h hVar = i0.f6124m;
            h0Var.e(g0.b(2, 7, hVar));
            lVar.a(hVar, new ArrayList());
        } else if (this.f6016t) {
            if (Y(new Callable() { // from class: com.android.billingclient.api.r
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    e.this.o0(jVar, lVar);
                    return null;
                }
            }, 30000L, new Runnable() { // from class: com.android.billingclient.api.s
                @Override // java.lang.Runnable
                public final void run() {
                    e.this.N(lVar);
                }
            }, U()) == null) {
                h W = W();
                this.f6002f.e(g0.b(25, 7, W));
                lVar.a(W, new ArrayList());
            }
        } else {
            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Querying product details is not supported.");
            h0 h0Var2 = this.f6002f;
            h hVar2 = i0.f6133v;
            h0Var2.e(g0.b(20, 7, hVar2));
            lVar.a(hVar2, new ArrayList());
        }
    }

    @Override // com.android.billingclient.api.d
    public final void l(c2.p pVar, c2.m mVar) {
        Z(pVar.b(), mVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object l0(c2.a aVar, c2.b bVar) {
        try {
            d7 d7Var = this.f6003g;
            String packageName = this.f6001e.getPackageName();
            String a10 = aVar.a();
            String str = this.f5998b;
            Bundle bundle = new Bundle();
            bundle.putString("playBillingLibraryVersion", str);
            Bundle C1 = d7Var.C1(9, packageName, a10, bundle);
            bVar.a(i0.a(com.google.android.gms.internal.play_billing.b0.b(C1, "BillingClient"), com.google.android.gms.internal.play_billing.b0.g(C1, "BillingClient")));
            return null;
        } catch (Exception e10) {
            com.google.android.gms.internal.play_billing.b0.l("BillingClient", "Error acknowledge purchase!", e10);
            h0 h0Var = this.f6002f;
            h hVar = i0.f6124m;
            h0Var.e(g0.b(28, 3, hVar));
            bVar.a(hVar);
            return null;
        }
    }

    @Override // com.android.billingclient.api.d
    public final void m(c2.q qVar, c2.n nVar) {
        a0(qVar.b(), nVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object m0(c2.i iVar, c2.j jVar) {
        int u9;
        String str;
        String a10 = iVar.a();
        try {
            com.google.android.gms.internal.play_billing.b0.j("BillingClient", "Consuming purchase with token: " + a10);
            if (this.f6010n) {
                d7 d7Var = this.f6003g;
                String packageName = this.f6001e.getPackageName();
                boolean z9 = this.f6010n;
                String str2 = this.f5998b;
                Bundle bundle = new Bundle();
                if (z9) {
                    bundle.putString("playBillingLibraryVersion", str2);
                }
                Bundle y9 = d7Var.y(9, packageName, a10, bundle);
                u9 = y9.getInt("RESPONSE_CODE");
                str = com.google.android.gms.internal.play_billing.b0.g(y9, "BillingClient");
            } else {
                u9 = this.f6003g.u(3, this.f6001e.getPackageName(), a10);
                str = "";
            }
            h a11 = i0.a(u9, str);
            if (u9 == 0) {
                com.google.android.gms.internal.play_billing.b0.j("BillingClient", "Successfully consumed purchase.");
            } else {
                com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Error consuming purchase with token. Response code: " + u9);
                this.f6002f.e(g0.b(23, 4, a11));
            }
            jVar.a(a11, a10);
            return null;
        } catch (Exception e10) {
            com.google.android.gms.internal.play_billing.b0.l("BillingClient", "Error consuming purchase!", e10);
            h0 h0Var = this.f6002f;
            h hVar = i0.f6124m;
            h0Var.e(g0.b(29, 4, hVar));
            jVar.a(hVar, a10);
            return null;
        }
    }

    @Override // com.android.billingclient.api.d
    public h n(final Activity activity, final c2.e eVar) {
        h0 h0Var;
        int i10;
        h hVar;
        if (activity != null) {
            if (!h()) {
                h0Var = this.f6002f;
                i10 = 2;
                hVar = i0.f6124m;
            } else if (this.f6020x) {
                final x xVar = new x(this, this.f5999c, eVar);
                if (Y(new Callable() { // from class: com.android.billingclient.api.d1
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        e.this.r0(activity, xVar, eVar);
                        return null;
                    }
                }, 30000L, new Runnable() { // from class: com.android.billingclient.api.e1
                    @Override // java.lang.Runnable
                    public final void run() {
                        e.this.R(eVar);
                    }
                }, this.f5999c) == null) {
                    h W = W();
                    this.f6002f.e(g0.b(25, 16, W));
                    return W;
                }
                return i0.f6123l;
            } else {
                com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Current Play Store version doesn't support alternative billing only.");
                h0Var = this.f6002f;
                i10 = 66;
                hVar = i0.E;
            }
            h0Var.e(g0.b(i10, 16, hVar));
            return hVar;
        }
        throw new IllegalArgumentException("Please provide a valid activity.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object n0(Bundle bundle, c2.h hVar) {
        h0 h0Var;
        h hVar2;
        try {
            this.f6003g.H0(18, this.f6001e.getPackageName(), bundle, new d0(hVar, this.f6002f, null));
        } catch (DeadObjectException e10) {
            com.google.android.gms.internal.play_billing.b0.l("BillingClient", "getBillingConfig got a dead object exception (try to reconnect).", e10);
            h0Var = this.f6002f;
            hVar2 = i0.f6124m;
            h0Var.e(g0.b(62, 13, hVar2));
            hVar.a(hVar2, null);
            return null;
        } catch (Exception e11) {
            com.google.android.gms.internal.play_billing.b0.l("BillingClient", "getBillingConfig got an exception.", e11);
            h0Var = this.f6002f;
            hVar2 = i0.f6121j;
            h0Var.e(g0.b(62, 13, hVar2));
            hVar.a(hVar2, null);
            return null;
        }
        return null;
    }

    @Override // com.android.billingclient.api.d
    public final void o(c2.g gVar) {
        if (h()) {
            com.google.android.gms.internal.play_billing.b0.j("BillingClient", "Service connection is valid. No need to re-initialize.");
            this.f6002f.c(g0.d(6));
            gVar.a(i0.f6123l);
            return;
        }
        int i10 = 1;
        if (this.f5997a == 1) {
            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Client is already in the process of connecting to billing service.");
            h0 h0Var = this.f6002f;
            h hVar = i0.f6115d;
            h0Var.e(g0.b(37, 6, hVar));
            gVar.a(hVar);
        } else if (this.f5997a == 3) {
            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
            h0 h0Var2 = this.f6002f;
            h hVar2 = i0.f6124m;
            h0Var2.e(g0.b(38, 6, hVar2));
            gVar.a(hVar2);
        } else {
            this.f5997a = 1;
            com.google.android.gms.internal.play_billing.b0.j("BillingClient", "Starting in-app billing setup.");
            this.f6004h = new a0(this, gVar, null);
            Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
            intent.setPackage("com.android.vending");
            List<ResolveInfo> queryIntentServices = this.f6001e.getPackageManager().queryIntentServices(intent, 0);
            if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                i10 = 41;
            } else {
                ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                if (serviceInfo != null) {
                    String str = serviceInfo.packageName;
                    String str2 = serviceInfo.name;
                    if (!"com.android.vending".equals(str) || str2 == null) {
                        com.google.android.gms.internal.play_billing.b0.k("BillingClient", "The device doesn't have valid Play Store.");
                        i10 = 40;
                    } else {
                        ComponentName componentName = new ComponentName(str, str2);
                        Intent intent2 = new Intent(intent);
                        intent2.setComponent(componentName);
                        intent2.putExtra("playBillingLibraryVersion", this.f5998b);
                        if (this.f6001e.bindService(intent2, this.f6004h, 1)) {
                            com.google.android.gms.internal.play_billing.b0.j("BillingClient", "Service was bonded successfully.");
                            return;
                        } else {
                            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "Connection to Billing service is blocked.");
                            i10 = 39;
                        }
                    }
                }
            }
            this.f5997a = 0;
            com.google.android.gms.internal.play_billing.b0.j("BillingClient", "Billing service unavailable on device.");
            h0 h0Var3 = this.f6002f;
            h hVar3 = i0.f6114c;
            h0Var3.e(g0.b(i10, 6, hVar3));
            gVar.a(hVar3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0139, code lost:
        r0.e(r2);
        r13 = "Item is unavailable for purchase.";
        r14 = 4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object o0(j jVar, c2.l lVar) {
        String str;
        Object obj;
        int i10;
        d7 d7Var;
        String packageName;
        Bundle bundle;
        com.google.android.gms.internal.play_billing.j jVar2;
        int i11;
        Object obj2;
        int i12;
        h0 h0Var;
        k5 b10;
        h0 h0Var2;
        k5 b11;
        ArrayList arrayList = new ArrayList();
        String c10 = jVar.c();
        com.google.android.gms.internal.play_billing.j b12 = jVar.b();
        int size = b12.size();
        int i13 = 0;
        while (true) {
            str = "Error trying to decode SkuDetails.";
            CharSequence charSequence = null;
            if (i13 >= size) {
                obj = null;
                str = "";
                i10 = 0;
                break;
            }
            int i14 = i13 + 20;
            ArrayList arrayList2 = new ArrayList(b12.subList(i13, i14 > size ? size : i14));
            ArrayList<String> arrayList3 = new ArrayList<>();
            int size2 = arrayList2.size();
            for (int i15 = 0; i15 < size2; i15++) {
                arrayList3.add(((j.b) arrayList2.get(i15)).b());
            }
            Bundle bundle2 = new Bundle();
            bundle2.putStringArrayList("ITEM_ID_LIST", arrayList3);
            bundle2.putString("playBillingLibraryVersion", this.f5998b);
            try {
                d7Var = this.f6003g;
                int i16 = true != this.f6019w ? 17 : 20;
                packageName = this.f6001e.getPackageName();
                String str2 = this.f5998b;
                if (TextUtils.isEmpty(null)) {
                    try {
                        this.f6001e.getPackageName();
                        charSequence = null;
                    } catch (Exception e10) {
                        e = e10;
                        obj = null;
                        i10 = 6;
                        com.google.android.gms.internal.play_billing.b0.l("BillingClient", "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                        this.f6002f.e(g0.b(43, 7, i0.f6121j));
                        str = "An internal error occurred.";
                        lVar.a(i0.a(i10, str), arrayList);
                        return obj;
                    }
                }
                if (TextUtils.isEmpty(charSequence)) {
                    this.f6001e.getPackageName();
                }
                bundle = new Bundle();
                bundle.putString("playBillingLibraryVersion", str2);
                bundle.putBoolean("enablePendingPurchases", true);
                bundle.putString("SKU_DETAILS_RESPONSE_FORMAT", "PRODUCT_DETAILS");
                ArrayList<String> arrayList4 = new ArrayList<>();
                ArrayList<String> arrayList5 = new ArrayList<>();
                jVar2 = b12;
                int size3 = arrayList2.size();
                i11 = size;
                int i17 = 0;
                boolean z9 = false;
                boolean z10 = false;
                while (i17 < size3) {
                    j.b bVar = (j.b) arrayList2.get(i17);
                    ArrayList arrayList6 = arrayList2;
                    try {
                        arrayList4.add(null);
                        z10 |= !TextUtils.isEmpty(null);
                        String c11 = bVar.c();
                        int i18 = size3;
                        if (c11.equals("first_party")) {
                            try {
                                com.google.android.gms.internal.play_billing.b.c(null, "Serialized DocId is required for constructing ExtraParams to query ProductDetails for all first party products.");
                                arrayList5.add(null);
                                z9 = true;
                            } catch (Exception e11) {
                                e = e11;
                                obj = null;
                                i10 = 6;
                                com.google.android.gms.internal.play_billing.b0.l("BillingClient", "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                                this.f6002f.e(g0.b(43, 7, i0.f6121j));
                                str = "An internal error occurred.";
                                lVar.a(i0.a(i10, str), arrayList);
                                return obj;
                            }
                        }
                        i17++;
                        size3 = i18;
                        arrayList2 = arrayList6;
                    } catch (Exception e12) {
                        e = e12;
                        obj = null;
                    }
                }
                if (z10) {
                    bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList4);
                }
                if (!arrayList5.isEmpty()) {
                    bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList5);
                }
                if (z9) {
                    obj2 = null;
                    if (!TextUtils.isEmpty(null)) {
                        bundle.putString("accountName", null);
                    }
                } else {
                    obj2 = null;
                }
                i12 = i16;
                obj = obj2;
                i10 = 6;
            } catch (Exception e13) {
                e = e13;
                obj = null;
            }
            try {
                Bundle q10 = d7Var.q(i12, packageName, c10, bundle2, bundle);
                if (q10 == null) {
                    com.google.android.gms.internal.play_billing.b0.k("BillingClient", "queryProductDetailsAsync got empty product details response.");
                    h0Var = this.f6002f;
                    b10 = g0.b(44, 7, i0.C);
                    break;
                } else if (q10.containsKey("DETAILS_LIST")) {
                    ArrayList<String> stringArrayList = q10.getStringArrayList("DETAILS_LIST");
                    if (stringArrayList == null) {
                        com.google.android.gms.internal.play_billing.b0.k("BillingClient", "queryProductDetailsAsync got null response list");
                        h0Var = this.f6002f;
                        b10 = g0.b(46, 7, i0.C);
                        break;
                    }
                    for (int i19 = 0; i19 < stringArrayList.size(); i19++) {
                        try {
                            i iVar = new i(stringArrayList.get(i19));
                            com.google.android.gms.internal.play_billing.b0.j("BillingClient", "Got product details: ".concat(iVar.toString()));
                            arrayList.add(iVar);
                        } catch (JSONException e14) {
                            com.google.android.gms.internal.play_billing.b0.l("BillingClient", "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e14);
                            h0Var2 = this.f6002f;
                            b11 = g0.b(47, 7, i0.a(6, "Error trying to decode SkuDetails."));
                        }
                    }
                    i13 = i14;
                    b12 = jVar2;
                    size = i11;
                } else {
                    int b13 = com.google.android.gms.internal.play_billing.b0.b(q10, "BillingClient");
                    str = com.google.android.gms.internal.play_billing.b0.g(q10, "BillingClient");
                    if (b13 != 0) {
                        com.google.android.gms.internal.play_billing.b0.k("BillingClient", "getSkuDetails() failed for queryProductDetailsAsync. Response code: " + b13);
                        this.f6002f.e(g0.b(23, 7, i0.a(b13, str)));
                        i10 = b13;
                    } else {
                        com.google.android.gms.internal.play_billing.b0.k("BillingClient", "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.");
                        h0Var2 = this.f6002f;
                        b11 = g0.b(45, 7, i0.a(6, str));
                    }
                }
            } catch (Exception e15) {
                e = e15;
                com.google.android.gms.internal.play_billing.b0.l("BillingClient", "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                this.f6002f.e(g0.b(43, 7, i0.f6121j));
                str = "An internal error occurred.";
                lVar.a(i0.a(i10, str), arrayList);
                return obj;
            }
        }
        h0Var2.e(b11);
        lVar.a(i0.a(i10, str), arrayList);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Void p0(c2.f fVar) {
        try {
            this.f6003g.O0(21, this.f6001e.getPackageName(), com.google.android.gms.internal.play_billing.b0.e(this.f5998b), new b0(fVar, this.f6002f, null));
        } catch (Exception unused) {
            h0 h0Var = this.f6002f;
            h hVar = i0.f6121j;
            h0Var.e(g0.b(70, 15, hVar));
            fVar.a(hVar, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Void q0(c2.d dVar) {
        try {
            this.f6003g.o1(21, this.f6001e.getPackageName(), com.google.android.gms.internal.play_billing.b0.e(this.f5998b), new e0(dVar, this.f6002f, null));
        } catch (Exception unused) {
            h0 h0Var = this.f6002f;
            h hVar = i0.f6121j;
            h0Var.e(g0.b(69, 14, hVar));
            dVar.a(hVar);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Void r0(Activity activity, ResultReceiver resultReceiver, c2.e eVar) {
        try {
            this.f6003g.M(21, this.f6001e.getPackageName(), com.google.android.gms.internal.play_billing.b0.e(this.f5998b), new c0(new WeakReference(activity), resultReceiver, null));
        } catch (Exception unused) {
            h0 h0Var = this.f6002f;
            h hVar = i0.f6121j;
            h0Var.e(g0.b(74, 16, hVar));
            eVar.a(hVar);
        }
        return null;
    }
}
