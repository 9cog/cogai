package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
public final class e0 extends a3.r {

    /* renamed from: b  reason: collision with root package name */
    private final g f6378b;

    /* renamed from: c  reason: collision with root package name */
    private final w3.m f6379c;

    /* renamed from: d  reason: collision with root package name */
    private final a3.j f6380d;

    public e0(int i10, g gVar, w3.m mVar, a3.j jVar) {
        super(i10);
        this.f6379c = mVar;
        this.f6378b = gVar;
        this.f6380d = jVar;
        if (i10 == 2 && gVar.c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void a(Status status) {
        this.f6379c.d(this.f6380d.a(status));
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void b(Exception exc) {
        this.f6379c.d(exc);
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void c(r rVar) {
        try {
            this.f6378b.b(rVar.w(), this.f6379c);
        } catch (DeadObjectException e10) {
            throw e10;
        } catch (RemoteException e11) {
            a(g0.e(e11));
        } catch (RuntimeException e12) {
            this.f6379c.d(e12);
        }
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void d(j jVar, boolean z9) {
        jVar.b(this.f6379c, z9);
    }

    @Override // a3.r
    public final boolean f(r rVar) {
        return this.f6378b.c();
    }

    @Override // a3.r
    public final y2.c[] g(r rVar) {
        return this.f6378b.e();
    }
}
