package io.flutter.plugins.inapppurchase;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import c2.q;
import com.android.billingclient.api.g;
import com.android.billingclient.api.i;
import io.flutter.plugins.inapppurchase.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class g0 implements Application.ActivityLifecycleCallbacks, e.b {

    /* renamed from: e  reason: collision with root package name */
    private com.android.billingclient.api.d f10495e;

    /* renamed from: f  reason: collision with root package name */
    private final io.flutter.plugins.inapppurchase.a f10496f;

    /* renamed from: g  reason: collision with root package name */
    private Activity f10497g;

    /* renamed from: h  reason: collision with root package name */
    private final Context f10498h;

    /* renamed from: i  reason: collision with root package name */
    final e.d f10499i;

    /* renamed from: j  reason: collision with root package name */
    private final HashMap<String, com.android.billingclient.api.i> f10500j = new HashMap<>();

    /* loaded from: classes.dex */
    class a implements c2.g {

        /* renamed from: a  reason: collision with root package name */
        private boolean f10501a = false;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e.a0 f10502b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Long f10503c;

        /* renamed from: io.flutter.plugins.inapppurchase.g0$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0145a implements e.b0 {
            C0145a() {
            }

            @Override // io.flutter.plugins.inapppurchase.e.b0
            public void a(Throwable th) {
                r6.b.b("IN_APP_PURCHASE", "onBillingServiceDisconnected handler error: " + th);
            }

            @Override // io.flutter.plugins.inapppurchase.e.b0
            public void b() {
            }
        }

        a(e.a0 a0Var, Long l10) {
            this.f10502b = a0Var;
            this.f10503c = l10;
        }

        @Override // c2.g
        public void a(com.android.billingclient.api.h hVar) {
            if (this.f10501a) {
                Log.d("InAppPurchasePlugin", "Tried to call onBillingSetupFinished multiple times.");
                return;
            }
            this.f10501a = true;
            this.f10502b.success(i0.c(hVar));
        }

        @Override // c2.g
        public void b() {
            g0.this.f10499i.h(this.f10503c, new C0145a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g0(Activity activity, Context context, e.d dVar, io.flutter.plugins.inapppurchase.a aVar) {
        this.f10496f = aVar;
        this.f10498h = context;
        this.f10497g = activity;
        this.f10499i = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void A(e.a0 a0Var, com.android.billingclient.api.h hVar, String str) {
        a0Var.success(i0.c(hVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void B(e.a0 a0Var, com.android.billingclient.api.h hVar, com.android.billingclient.api.b bVar) {
        a0Var.success(i0.a(hVar, bVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void C(e.a0 a0Var, com.android.billingclient.api.h hVar, com.android.billingclient.api.f fVar) {
        a0Var.success(i0.b(hVar, fVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void D(e.a0 a0Var, com.android.billingclient.api.h hVar) {
        a0Var.success(i0.c(hVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(e.a0 a0Var, com.android.billingclient.api.h hVar, List list) {
        L(list);
        a0Var.success(new e.o.a().b(i0.c(hVar)).c(i0.h(list)).a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void F(e.a0 a0Var, com.android.billingclient.api.h hVar, List list) {
        a0Var.success(new e.s.a().b(i0.c(hVar)).c(i0.k(list)).a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void G(e.a0 a0Var, com.android.billingclient.api.h hVar, List list) {
        a0Var.success(new e.u.a().b(i0.c(hVar)).c(i0.l(list)).a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void H(e.a0 a0Var, com.android.billingclient.api.h hVar) {
        a0Var.success(i0.c(hVar));
    }

    private void K(g.c.a aVar, int i10) {
        aVar.e(i10);
    }

    private void x() {
        com.android.billingclient.api.d dVar = this.f10495e;
        if (dVar != null) {
            dVar.d();
            this.f10495e = null;
        }
    }

    private e.a y() {
        return new e.a("UNAVAILABLE", "BillingClient is unset. Try reconnecting.", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void z(e.a0 a0Var, com.android.billingclient.api.h hVar) {
        a0Var.success(i0.c(hVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I() {
        x();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J(Activity activity) {
        this.f10497g = activity;
    }

    protected void L(List<com.android.billingclient.api.i> list) {
        if (list == null) {
            return;
        }
        for (com.android.billingclient.api.i iVar : list) {
            this.f10500j.put(iVar.d(), iVar);
        }
    }

    @Override // io.flutter.plugins.inapppurchase.e.b
    public void a(e.p pVar, final e.a0<e.s> a0Var) {
        com.android.billingclient.api.d dVar = this.f10495e;
        if (dVar == null) {
            a0Var.a(y());
            return;
        }
        try {
            dVar.l(c2.p.a().b(i0.w(pVar)).a(), new c2.m() { // from class: io.flutter.plugins.inapppurchase.f0
                @Override // c2.m
                public final void a(com.android.billingclient.api.h hVar, List list) {
                    g0.F(e.a0.this, hVar, list);
                }
            });
        } catch (RuntimeException e10) {
            a0Var.a(new e.a("error", e10.getMessage(), Log.getStackTraceString(e10)));
        }
    }

    @Override // io.flutter.plugins.inapppurchase.e.b
    public Boolean b(String str) {
        com.android.billingclient.api.d dVar = this.f10495e;
        if (dVar != null) {
            return Boolean.valueOf(dVar.g(str).b() == 0);
        }
        throw y();
    }

    @Override // io.flutter.plugins.inapppurchase.e.b
    public void c(final e.a0<e.g> a0Var) {
        com.android.billingclient.api.d dVar = this.f10495e;
        if (dVar == null) {
            a0Var.a(y());
            return;
        }
        try {
            dVar.c(new c2.f() { // from class: io.flutter.plugins.inapppurchase.a0
                @Override // c2.f
                public final void a(com.android.billingclient.api.h hVar, com.android.billingclient.api.b bVar) {
                    g0.B(e.a0.this, hVar, bVar);
                }
            });
        } catch (RuntimeException e10) {
            a0Var.a(new e.a("error", e10.getMessage(), Log.getStackTraceString(e10)));
        }
    }

    @Override // io.flutter.plugins.inapppurchase.e.b
    public Boolean d() {
        com.android.billingclient.api.d dVar = this.f10495e;
        if (dVar != null) {
            return Boolean.valueOf(dVar.h());
        }
        throw y();
    }

    @Override // io.flutter.plugins.inapppurchase.e.b
    public void e(final e.a0<e.i> a0Var) {
        com.android.billingclient.api.d dVar = this.f10495e;
        if (dVar == null) {
            a0Var.a(y());
            return;
        }
        try {
            dVar.e(c2.k.a().a(), new c2.h() { // from class: io.flutter.plugins.inapppurchase.e0
                @Override // c2.h
                public final void a(com.android.billingclient.api.h hVar, com.android.billingclient.api.f fVar) {
                    g0.C(e.a0.this, hVar, fVar);
                }
            });
        } catch (RuntimeException e10) {
            a0Var.a(new e.a("error", e10.getMessage(), Log.getStackTraceString(e10)));
        }
    }

    @Override // io.flutter.plugins.inapppurchase.e.b
    public void f(String str, final e.a0<e.k> a0Var) {
        if (this.f10495e == null) {
            a0Var.a(y());
            return;
        }
        try {
            c2.j jVar = new c2.j() { // from class: io.flutter.plugins.inapppurchase.c0
                @Override // c2.j
                public final void a(com.android.billingclient.api.h hVar, String str2) {
                    g0.A(e.a0.this, hVar, str2);
                }
            };
            this.f10495e.b(c2.i.b().b(str).a(), jVar);
        } catch (RuntimeException e10) {
            a0Var.a(new e.a("error", e10.getMessage(), Log.getStackTraceString(e10)));
        }
    }

    @Override // io.flutter.plugins.inapppurchase.e.b
    public void g(List<e.v> list, final e.a0<e.o> a0Var) {
        if (this.f10495e == null) {
            a0Var.a(y());
            return;
        }
        try {
            this.f10495e.k(com.android.billingclient.api.j.a().b(i0.v(list)).a(), new c2.l() { // from class: io.flutter.plugins.inapppurchase.y
                @Override // c2.l
                public final void a(com.android.billingclient.api.h hVar, List list2) {
                    g0.this.E(a0Var, hVar, list2);
                }
            });
        } catch (RuntimeException e10) {
            a0Var.a(new e.a("error", e10.getMessage(), Log.getStackTraceString(e10)));
        }
    }

    @Override // io.flutter.plugins.inapppurchase.e.b
    public e.k h(e.j jVar) {
        if (this.f10495e != null) {
            com.android.billingclient.api.i iVar = this.f10500j.get(jVar.f());
            if (iVar == null) {
                throw new e.a("NOT_FOUND", "Details for product " + jVar.f() + " are not available. It might because products were not fetched prior to the call. Please fetch the products first. An example of how to fetch the products could be found here: https://github.com/flutter/packages/blob/main/packages/in_app_purchase/in_app_purchase/README.md#loading-products-for-sale", null);
            }
            List<i.d> f10 = iVar.f();
            if (f10 != null) {
                boolean z9 = false;
                Iterator<i.d> it = f10.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    i.d next = it.next();
                    if (jVar.d() != null && jVar.d().equals(next.d())) {
                        z9 = true;
                        break;
                    }
                }
                if (!z9) {
                    throw new e.a("INVALID_OFFER_TOKEN", "Offer token " + jVar.d() + " for product " + jVar.f() + " is not valid. Make sure to only pass offer tokens that belong to the product. To obtain offer tokens for a product, fetch the products. An example of how to fetch the products could be found here: https://github.com/flutter/packages/blob/main/packages/in_app_purchase/in_app_purchase/README.md#loading-products-for-sale", null);
                }
            }
            if (jVar.g().longValue() == 0 || jVar.i().longValue() == 0) {
                if (jVar.e() != null || (jVar.g().longValue() == 0 && jVar.i().longValue() == 0)) {
                    if (jVar.e() != null && !this.f10500j.containsKey(jVar.e())) {
                        throw new e.a("IN_APP_PURCHASE_INVALID_OLD_PRODUCT", "Details for product " + jVar.e() + " are not available. It might because products were not fetched prior to the call. Please fetch the products first. An example of how to fetch the products could be found here: https://github.com/flutter/packages/blob/main/packages/in_app_purchase/in_app_purchase/README.md#loading-products-for-sale", null);
                    } else if (this.f10497g == null) {
                        throw new e.a("ACTIVITY_UNAVAILABLE", "Details for product " + jVar.f() + " are not available. This method must be run with the app in foreground.", null);
                    } else {
                        g.b.a a10 = g.b.a();
                        a10.c(iVar);
                        if (jVar.d() != null) {
                            a10.b(jVar.d());
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(a10.a());
                        g.a d10 = com.android.billingclient.api.g.a().d(arrayList);
                        if (jVar.b() != null && !jVar.b().isEmpty()) {
                            d10.b(jVar.b());
                        }
                        if (jVar.c() != null && !jVar.c().isEmpty()) {
                            d10.c(jVar.c());
                        }
                        g.c.a a11 = g.c.a();
                        if (jVar.e() != null && !jVar.e().isEmpty() && jVar.h() != null) {
                            a11.b(jVar.h());
                            if (jVar.g().longValue() != 0) {
                                K(a11, jVar.g().intValue());
                            }
                            if (jVar.i().longValue() != 0) {
                                a11.g(jVar.i().intValue());
                            }
                            d10.e(a11.a());
                        }
                        return i0.c(this.f10495e.i(this.f10497g, d10.a()));
                    }
                }
                throw new e.a("IN_APP_PURCHASE_REQUIRE_OLD_PRODUCT", "launchBillingFlow failed because oldProduct is null. You must provide a valid oldProduct in order to use a proration mode.", null);
            }
            throw new e.a("IN_APP_PURCHASE_CONFLICT_PRORATION_MODE_REPLACEMENT_MODE", "launchBillingFlow failed because you provided both prorationMode and replacementMode. You can only provide one of them.", null);
        }
        throw y();
    }

    @Override // io.flutter.plugins.inapppurchase.e.b
    public void i(Long l10, e.h hVar, e.a0<e.k> a0Var) {
        if (this.f10495e == null) {
            this.f10495e = this.f10496f.a(this.f10498h, this.f10499i, hVar);
        }
        try {
            this.f10495e.o(new a(a0Var, l10));
        } catch (RuntimeException e10) {
            a0Var.a(new e.a("error", e10.getMessage(), Log.getStackTraceString(e10)));
        }
    }

    @Override // io.flutter.plugins.inapppurchase.e.b
    public void j(final e.a0<e.k> a0Var) {
        com.android.billingclient.api.d dVar = this.f10495e;
        if (dVar == null) {
            a0Var.a(y());
            return;
        }
        try {
            dVar.f(new c2.d() { // from class: io.flutter.plugins.inapppurchase.b0
                @Override // c2.d
                public final void a(com.android.billingclient.api.h hVar) {
                    g0.D(e.a0.this, hVar);
                }
            });
        } catch (RuntimeException e10) {
            a0Var.a(new e.a("error", e10.getMessage(), Log.getStackTraceString(e10)));
        }
    }

    @Override // io.flutter.plugins.inapppurchase.e.b
    public void k(String str, final e.a0<e.k> a0Var) {
        if (this.f10495e == null) {
            a0Var.a(y());
            return;
        }
        try {
            this.f10495e.a(c2.a.b().b(str).a(), new c2.b() { // from class: io.flutter.plugins.inapppurchase.d0
                @Override // c2.b
                public final void a(com.android.billingclient.api.h hVar) {
                    g0.z(e.a0.this, hVar);
                }
            });
        } catch (RuntimeException e10) {
            a0Var.a(new e.a("error", e10.getMessage(), Log.getStackTraceString(e10)));
        }
    }

    @Override // io.flutter.plugins.inapppurchase.e.b
    public void l(final e.a0<e.k> a0Var) {
        e.a aVar;
        com.android.billingclient.api.d dVar = this.f10495e;
        if (dVar == null) {
            aVar = y();
        } else {
            Activity activity = this.f10497g;
            if (activity != null) {
                try {
                    dVar.n(activity, new c2.e() { // from class: io.flutter.plugins.inapppurchase.z
                        @Override // c2.e
                        public final void a(com.android.billingclient.api.h hVar) {
                            g0.H(e.a0.this, hVar);
                        }
                    });
                    return;
                } catch (RuntimeException e10) {
                    a0Var.a(new e.a("error", e10.getMessage(), Log.getStackTraceString(e10)));
                    return;
                }
            }
            aVar = new e.a("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null);
        }
        a0Var.a(aVar);
    }

    @Override // io.flutter.plugins.inapppurchase.e.b
    public void m() {
        x();
    }

    @Override // io.flutter.plugins.inapppurchase.e.b
    public void n(e.p pVar, final e.a0<e.u> a0Var) {
        if (this.f10495e == null) {
            a0Var.a(y());
            return;
        }
        try {
            q.a a10 = c2.q.a();
            a10.b(i0.w(pVar));
            this.f10495e.m(a10.a(), new c2.n() { // from class: io.flutter.plugins.inapppurchase.x
                @Override // c2.n
                public final void a(com.android.billingclient.api.h hVar, List list) {
                    g0.G(e.a0.this, hVar, list);
                }
            });
        } catch (RuntimeException e10) {
            a0Var.a(new e.a("error", e10.getMessage(), Log.getStackTraceString(e10)));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Context context;
        if (this.f10497g != activity || (context = this.f10498h) == null) {
            return;
        }
        ((Application) context).unregisterActivityLifecycleCallbacks(this);
        x();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
