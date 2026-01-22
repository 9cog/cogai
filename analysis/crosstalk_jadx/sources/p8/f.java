package p8;

import i8.g1;
/* loaded from: classes.dex */
public class f extends g1 {

    /* renamed from: h  reason: collision with root package name */
    private final int f12678h;

    /* renamed from: i  reason: collision with root package name */
    private final int f12679i;

    /* renamed from: j  reason: collision with root package name */
    private final long f12680j;

    /* renamed from: k  reason: collision with root package name */
    private final String f12681k;

    /* renamed from: l  reason: collision with root package name */
    private a f12682l = S();

    public f(int i10, int i11, long j10, String str) {
        this.f12678h = i10;
        this.f12679i = i11;
        this.f12680j = j10;
        this.f12681k = str;
    }

    private final a S() {
        return new a(this.f12678h, this.f12679i, this.f12680j, this.f12681k);
    }

    @Override // i8.g0
    public void P(q7.g gVar, Runnable runnable) {
        a.n(this.f12682l, runnable, null, false, 6, null);
    }

    public final void T(Runnable runnable, i iVar, boolean z9) {
        this.f12682l.l(runnable, iVar, z9);
    }
}
