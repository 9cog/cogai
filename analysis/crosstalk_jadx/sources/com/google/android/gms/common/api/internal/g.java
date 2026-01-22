package com.google.android.gms.common.api.internal;

import z2.a;
import z2.a.b;
/* loaded from: classes.dex */
public abstract class g<A extends a.b, ResultT> {

    /* renamed from: a  reason: collision with root package name */
    private final y2.c[] f6392a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f6393b;

    /* renamed from: c  reason: collision with root package name */
    private final int f6394c;

    /* loaded from: classes.dex */
    public static class a<A extends a.b, ResultT> {

        /* renamed from: a  reason: collision with root package name */
        private a3.i f6395a;

        /* renamed from: c  reason: collision with root package name */
        private y2.c[] f6397c;

        /* renamed from: b  reason: collision with root package name */
        private boolean f6396b = true;

        /* renamed from: d  reason: collision with root package name */
        private int f6398d = 0;

        /* synthetic */ a(a3.d0 d0Var) {
        }

        public g<A, ResultT> a() {
            b3.r.b(this.f6395a != null, "execute parameter required");
            return new a0(this, this.f6397c, this.f6396b, this.f6398d);
        }

        public a<A, ResultT> b(a3.i<A, w3.m<ResultT>> iVar) {
            this.f6395a = iVar;
            return this;
        }

        public a<A, ResultT> c(boolean z9) {
            this.f6396b = z9;
            return this;
        }

        public a<A, ResultT> d(y2.c... cVarArr) {
            this.f6397c = cVarArr;
            return this;
        }

        public a<A, ResultT> e(int i10) {
            this.f6398d = i10;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public g(y2.c[] cVarArr, boolean z9, int i10) {
        this.f6392a = cVarArr;
        boolean z10 = false;
        if (cVarArr != null && z9) {
            z10 = true;
        }
        this.f6393b = z10;
        this.f6394c = i10;
    }

    public static <A extends a.b, ResultT> a<A, ResultT> a() {
        return new a<>(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void b(A a10, w3.m<ResultT> mVar);

    public boolean c() {
        return this.f6393b;
    }

    public final int d() {
        return this.f6394c;
    }

    public final y2.c[] e() {
        return this.f6392a;
    }
}
