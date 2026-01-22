package defpackage;
/* compiled from: PG */
/* renamed from: cfq  reason: default package */
/* loaded from: classes.dex */
final class cfq {
    private int a;
    private int b;
    private int c;
    private lhz d;
    private chv e;
    private byte f;

    public final cfr a() {
        lhz lhzVar;
        chv chvVar;
        if (this.f == 7 && (lhzVar = this.d) != null && (chvVar = this.e) != null) {
            return new cfr(this.a, this.b, this.c, lhzVar, chvVar);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f & 1) == 0) {
            sb.append(" clientUid");
        }
        if ((this.f & 2) == 0) {
            sb.append(" state");
        }
        if ((this.f & 4) == 0) {
            sb.append(" volumeLevel");
        }
        if (this.d == null) {
            sb.append(" packageNames");
        }
        if (this.e == null) {
            sb.append(" audioSource");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(chv chvVar) {
        if (chvVar != null) {
            this.e = chvVar;
            return;
        }
        throw new NullPointerException("Null audioSource");
    }

    public final void c(int i) {
        this.a = i;
        this.f = (byte) (this.f | 1);
    }

    public final void d(lhz lhzVar) {
        if (lhzVar != null) {
            this.d = lhzVar;
            return;
        }
        throw new NullPointerException("Null packageNames");
    }

    public final void e(int i) {
        this.b = i;
        this.f = (byte) (this.f | 2);
    }

    public final void f(int i) {
        this.c = i;
        this.f = (byte) (this.f | 4);
    }
}
