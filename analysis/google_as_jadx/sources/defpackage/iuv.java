package defpackage;
/* compiled from: PG */
/* renamed from: iuv  reason: default package */
/* loaded from: classes.dex */
public final class iuv implements ivr {
    public final lgq a;

    public iuv() {
        throw null;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, kzk] */
    /* JADX WARN: Type inference failed for: r4v3, types: [ivr, java.lang.Object] */
    private final ivr e(imh imhVar) {
        lgq lgqVar = this.a;
        int i = ((lmc) lgqVar).c;
        int i2 = 0;
        while (i2 < i) {
            icq icqVar = (icq) lgqVar.get(i2);
            i2++;
            if (icqVar.a.a(imhVar)) {
                return icqVar.b;
            }
        }
        throw new IllegalArgumentException("No scheduler found for params: ".concat(String.valueOf(String.valueOf(imhVar))));
    }

    @Override // defpackage.ivr
    public final void a(imh imhVar) {
        e(imhVar).a(imhVar);
    }

    @Override // defpackage.ivr
    public final void b(imh imhVar) {
        e(imhVar).b(imhVar);
    }

    @Override // defpackage.ivr
    public final void c(imh imhVar, int i) {
        e(imhVar).c(imhVar, i);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [ivr, java.lang.Object] */
    @Override // defpackage.ivr
    public final boolean d(imh imhVar) {
        lgq lgqVar = this.a;
        int i = ((lmc) lgqVar).c;
        int i2 = 0;
        while (i2 < i) {
            boolean d = ((icq) lgqVar.get(i2)).b.d(imhVar);
            i2++;
            if (d) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof iuv) {
            return hie.T(this.a, ((iuv) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return "ForwardingTaskScheduler{schedulers=" + valueOf + "}";
    }

    public iuv(lgq lgqVar) {
        this.a = lgqVar;
    }
}
