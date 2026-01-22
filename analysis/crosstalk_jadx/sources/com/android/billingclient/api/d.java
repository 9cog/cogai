package com.android.billingclient.api;

import android.app.Activity;
import android.content.Context;
import java.util.concurrent.ExecutorService;
/* loaded from: classes.dex */
public abstract class d {

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private volatile m0 f5984a;

        /* renamed from: b  reason: collision with root package name */
        private final Context f5985b;

        /* renamed from: c  reason: collision with root package name */
        private volatile c2.o f5986c;

        /* renamed from: d  reason: collision with root package name */
        private volatile c2.c f5987d;

        /* renamed from: e  reason: collision with root package name */
        private volatile c2.r f5988e;

        /* renamed from: f  reason: collision with root package name */
        private volatile boolean f5989f;

        /* renamed from: g  reason: collision with root package name */
        private volatile boolean f5990g;

        /* synthetic */ a(Context context, c2.a1 a1Var) {
            this.f5985b = context;
        }

        public d a() {
            if (this.f5985b != null) {
                if (this.f5987d == null || this.f5988e == null) {
                    if (this.f5986c != null) {
                        if (this.f5984a != null) {
                            return this.f5986c != null ? this.f5988e == null ? new e((String) null, this.f5984a, this.f5985b, this.f5986c, this.f5987d, (h0) null, (ExecutorService) null) : new e((String) null, this.f5984a, this.f5985b, this.f5986c, this.f5988e, (h0) null, (ExecutorService) null) : new e(null, this.f5984a, this.f5985b, null, null, null);
                        }
                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                    } else if (this.f5987d == null) {
                        if (this.f5988e == null) {
                            if (this.f5989f || this.f5990g) {
                                return new e(null, this.f5985b, null, null);
                            }
                            throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                        }
                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                    } else {
                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling Alternative Billing.");
                    }
                }
                throw new IllegalArgumentException("Please provide only one valid listener for alternative billing/user choice billing updates.");
            }
            throw new IllegalArgumentException("Please provide a valid Context.");
        }

        public a b() {
            this.f5989f = true;
            return this;
        }

        public a c() {
            l0 l0Var = new l0(null);
            l0Var.a();
            this.f5984a = l0Var.b();
            return this;
        }

        public a d(c2.r rVar) {
            this.f5988e = rVar;
            return this;
        }

        public a e(c2.o oVar) {
            this.f5986c = oVar;
            return this;
        }
    }

    public static a j(Context context) {
        return new a(context, null);
    }

    public abstract void a(c2.a aVar, c2.b bVar);

    public abstract void b(c2.i iVar, c2.j jVar);

    public abstract void c(c2.f fVar);

    public abstract void d();

    public abstract void e(c2.k kVar, c2.h hVar);

    public abstract void f(c2.d dVar);

    public abstract h g(String str);

    public abstract boolean h();

    public abstract h i(Activity activity, g gVar);

    public abstract void k(j jVar, c2.l lVar);

    public abstract void l(c2.p pVar, c2.m mVar);

    public abstract void m(c2.q qVar, c2.n nVar);

    public abstract h n(Activity activity, c2.e eVar);

    public abstract void o(c2.g gVar);
}
