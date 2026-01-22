package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.c;
import z2.a;
import z2.a.b;
/* loaded from: classes.dex */
public class f<A extends a.b, L> {

    /* renamed from: a  reason: collision with root package name */
    public final e<A, L> f6381a;

    /* renamed from: b  reason: collision with root package name */
    public final h f6382b;

    /* renamed from: c  reason: collision with root package name */
    public final Runnable f6383c;

    /* loaded from: classes.dex */
    public static class a<A extends a.b, L> {

        /* renamed from: a  reason: collision with root package name */
        private a3.i f6384a;

        /* renamed from: b  reason: collision with root package name */
        private a3.i f6385b;

        /* renamed from: d  reason: collision with root package name */
        private c f6387d;

        /* renamed from: e  reason: collision with root package name */
        private y2.c[] f6388e;

        /* renamed from: g  reason: collision with root package name */
        private int f6390g;

        /* renamed from: c  reason: collision with root package name */
        private Runnable f6386c = new Runnable() { // from class: a3.w
            @Override // java.lang.Runnable
            public final void run() {
            }
        };

        /* renamed from: f  reason: collision with root package name */
        private boolean f6389f = true;

        /* synthetic */ a(a3.x xVar) {
        }

        public f<A, L> a() {
            b3.r.b(this.f6384a != null, "Must set register function");
            b3.r.b(this.f6385b != null, "Must set unregister function");
            b3.r.b(this.f6387d != null, "Must set holder");
            return new f<>(new y(this, this.f6387d, this.f6388e, this.f6389f, this.f6390g), new z(this, (c.a) b3.r.l(this.f6387d.b(), "Key must not be null")), this.f6386c, null);
        }

        public a<A, L> b(a3.i<A, w3.m<Void>> iVar) {
            this.f6384a = iVar;
            return this;
        }

        public a<A, L> c(boolean z9) {
            this.f6389f = z9;
            return this;
        }

        public a<A, L> d(y2.c... cVarArr) {
            this.f6388e = cVarArr;
            return this;
        }

        public a<A, L> e(int i10) {
            this.f6390g = i10;
            return this;
        }

        public a<A, L> f(a3.i<A, w3.m<Boolean>> iVar) {
            this.f6385b = iVar;
            return this;
        }

        public a<A, L> g(c<L> cVar) {
            this.f6387d = cVar;
            return this;
        }
    }

    /* synthetic */ f(e eVar, h hVar, Runnable runnable, a3.y yVar) {
        this.f6381a = eVar;
        this.f6382b = hVar;
        this.f6383c = runnable;
    }

    public static <A extends a.b, L> a<A, L> a() {
        return new a<>(null);
    }
}
