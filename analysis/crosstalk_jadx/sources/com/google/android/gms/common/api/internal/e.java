package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.c;
import z2.a;
import z2.a.b;
/* loaded from: classes.dex */
public abstract class e<A extends a.b, L> {

    /* renamed from: a  reason: collision with root package name */
    private final c f6374a;

    /* renamed from: b  reason: collision with root package name */
    private final y2.c[] f6375b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f6376c;

    /* renamed from: d  reason: collision with root package name */
    private final int f6377d;

    /* JADX INFO: Access modifiers changed from: protected */
    public e(c<L> cVar, y2.c[] cVarArr, boolean z9, int i10) {
        this.f6374a = cVar;
        this.f6375b = cVarArr;
        this.f6376c = z9;
        this.f6377d = i10;
    }

    public void a() {
        this.f6374a.a();
    }

    public c.a<L> b() {
        return this.f6374a.b();
    }

    public y2.c[] c() {
        return this.f6375b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void d(A a10, w3.m<Void> mVar);

    public final int e() {
        return this.f6377d;
    }

    public final boolean f() {
        return this.f6376c;
    }
}
