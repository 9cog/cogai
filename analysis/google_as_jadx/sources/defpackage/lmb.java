package defpackage;
/* compiled from: PG */
/* renamed from: lmb  reason: default package */
/* loaded from: classes.dex */
final class lmb extends lge {
    static final lmb a = new lmb();
    final transient Object[] b;
    private final transient Object c;
    private final transient int d;
    private final transient int e;
    private final transient lmb f;

    private lmb() {
        this.c = null;
        this.b = new Object[0];
        this.d = 0;
        this.e = 0;
        this.f = this;
    }

    @Override // defpackage.lge
    public final lge a() {
        return this.f;
    }

    @Override // defpackage.lgy
    public final lhz bw() {
        return new lme(this, this.b, this.d, this.e);
    }

    @Override // defpackage.lgy
    public final boolean c() {
        return false;
    }

    @Override // defpackage.lgy
    public final lhz d() {
        return new lmf(this, new lmg(this.b, this.d, this.e));
    }

    @Override // defpackage.lgy, java.util.Map
    public final Object get(Object obj) {
        Object t = lmh.t(this.c, this.b, this.e, this.d, obj);
        if (t == null) {
            return null;
        }
        return t;
    }

    @Override // java.util.Map
    public final int size() {
        return this.e;
    }

    @Override // defpackage.lge, defpackage.lgy
    public Object writeReplace() {
        return super.writeReplace();
    }

    private lmb(Object obj, Object[] objArr, int i, lmb lmbVar) {
        this.c = obj;
        this.b = objArr;
        this.d = 1;
        this.e = i;
        this.f = lmbVar;
    }

    public lmb(Object[] objArr, int i) {
        this.b = objArr;
        this.e = i;
        this.d = 0;
        int C = i >= 2 ? lhz.C(i) : 0;
        this.c = lmh.s(objArr, i, C, 0);
        this.f = new lmb(lmh.s(objArr, i, C, 1), objArr, i, this);
    }
}
