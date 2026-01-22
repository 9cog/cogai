package defpackage;
/* compiled from: PG */
/* renamed from: acw  reason: default package */
/* loaded from: classes.dex */
public final class acw extends ace {
    public static final acg a = new acv();
    public final qb b = new qb();
    public boolean c = false;

    public final void a() {
        this.c = false;
    }

    public final act b() {
        return (act) qc.a(this.b, 54321);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ace
    public final void c() {
        int b = this.b.b();
        for (int i = 0; i < b; i++) {
            ((act) this.b.c(i)).k();
        }
        qb qbVar = this.b;
        int i2 = qbVar.d;
        Object[] objArr = qbVar.c;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        qbVar.d = 0;
        qbVar.a = false;
    }
}
