package com.google.android.gms.common.api.internal;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class w implements w3.f {

    /* renamed from: a  reason: collision with root package name */
    private final b f6451a;

    /* renamed from: b  reason: collision with root package name */
    private final int f6452b;

    /* renamed from: c  reason: collision with root package name */
    private final a3.b f6453c;

    /* renamed from: d  reason: collision with root package name */
    private final long f6454d;

    /* renamed from: e  reason: collision with root package name */
    private final long f6455e;

    w(b bVar, int i10, a3.b bVar2, long j10, long j11, String str, String str2) {
        this.f6451a = bVar;
        this.f6452b = i10;
        this.f6453c = bVar2;
        this.f6454d = j10;
        this.f6455e = j11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static w b(b bVar, int i10, a3.b bVar2) {
        boolean z9;
        if (bVar.d()) {
            b3.t a10 = b3.s.b().a();
            if (a10 == null) {
                z9 = true;
            } else if (!a10.d()) {
                return null;
            } else {
                z9 = a10.e();
                r s9 = bVar.s(bVar2);
                if (s9 != null) {
                    if (!(s9.w() instanceof b3.c)) {
                        return null;
                    }
                    b3.c cVar = (b3.c) s9.w();
                    if (cVar.I() && !cVar.c()) {
                        b3.f c10 = c(s9, cVar, i10);
                        if (c10 == null) {
                            return null;
                        }
                        s9.H();
                        z9 = c10.f();
                    }
                }
            }
            return new w(bVar, i10, bVar2, z9 ? System.currentTimeMillis() : 0L, z9 ? SystemClock.elapsedRealtime() : 0L, null, null);
        }
        return null;
    }

    private static b3.f c(r rVar, b3.c cVar, int i10) {
        int[] c10;
        int[] d10;
        b3.f G = cVar.G();
        if (G == null || !G.e() || ((c10 = G.c()) != null ? !h3.a.a(c10, i10) : !((d10 = G.d()) == null || !h3.a.a(d10, i10))) || rVar.t() >= G.b()) {
            return null;
        }
        return G;
    }

    @Override // w3.f
    public final void a(w3.l lVar) {
        r s9;
        int i10;
        int i11;
        int i12;
        int i13;
        int b10;
        long j10;
        long j11;
        int i14;
        if (this.f6451a.d()) {
            b3.t a10 = b3.s.b().a();
            if ((a10 == null || a10.d()) && (s9 = this.f6451a.s(this.f6453c)) != null && (s9.w() instanceof b3.c)) {
                b3.c cVar = (b3.c) s9.w();
                boolean z9 = true;
                boolean z10 = this.f6454d > 0;
                int y9 = cVar.y();
                if (a10 != null) {
                    z10 &= a10.e();
                    int b11 = a10.b();
                    int c10 = a10.c();
                    i10 = a10.f();
                    if (cVar.I() && !cVar.c()) {
                        b3.f c11 = c(s9, cVar, this.f6452b);
                        if (c11 == null) {
                            return;
                        }
                        z9 = (!c11.f() || this.f6454d <= 0) ? false : false;
                        c10 = c11.b();
                        z10 = z9;
                    }
                    i11 = b11;
                    i12 = c10;
                } else {
                    i10 = 0;
                    i11 = 5000;
                    i12 = 100;
                }
                b bVar = this.f6451a;
                if (lVar.m()) {
                    i13 = 0;
                    b10 = 0;
                } else {
                    if (lVar.k()) {
                        i13 = 100;
                    } else {
                        Exception i15 = lVar.i();
                        if (i15 instanceof z2.b) {
                            Status a11 = ((z2.b) i15).a();
                            int c12 = a11.c();
                            y2.a b12 = a11.b();
                            if (b12 == null) {
                                i13 = c12;
                            } else {
                                b10 = b12.b();
                                i13 = c12;
                            }
                        } else {
                            i13 = 101;
                        }
                    }
                    b10 = -1;
                }
                if (z10) {
                    long j12 = this.f6454d;
                    long j13 = this.f6455e;
                    long currentTimeMillis = System.currentTimeMillis();
                    i14 = (int) (SystemClock.elapsedRealtime() - j13);
                    j10 = j12;
                    j11 = currentTimeMillis;
                } else {
                    j10 = 0;
                    j11 = 0;
                    i14 = -1;
                }
                bVar.C(new b3.p(this.f6452b, i13, b10, j10, j11, null, null, y9, i14), i10, i11, i12);
            }
        }
    }
}
