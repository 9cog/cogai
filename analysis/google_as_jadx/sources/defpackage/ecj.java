package defpackage;
/* compiled from: PG */
/* renamed from: ecj  reason: default package */
/* loaded from: classes.dex */
public abstract class ecj implements ecw {
    private final hmg b = new hmg((Object) null);
    public int a = 0;

    @Override // defpackage.ecw
    public final edg a(ecz eczVar) {
        return new eci(this, eczVar);
    }

    protected abstract Object b();

    @Override // defpackage.ecw
    public final synchronized Object c() {
        hmg hmgVar = this.b;
        Object c = hmgVar.c();
        if (c == null) {
            Object d = hmgVar.d(b());
            this.a++;
            return d;
        }
        return c;
    }

    @Override // defpackage.ecw
    public final void d(hel helVar) {
        this.b.e(helVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void e() {
        hmg hmgVar = this.b;
        Object b = b();
        if (!b.equals(hmgVar.c())) {
            this.a++;
            this.b.f(b);
        }
    }
}
