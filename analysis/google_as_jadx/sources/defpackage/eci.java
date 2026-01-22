package defpackage;
/* compiled from: PG */
/* renamed from: eci  reason: default package */
/* loaded from: classes.dex */
final class eci implements edg {
    final /* synthetic */ ecz a;
    final /* synthetic */ ecj b;
    private int c = 0;
    private int d = -1;
    private Object e;

    public eci(ecj ecjVar, ecz eczVar) {
        this.a = eczVar;
        this.b = ecjVar;
    }

    @Override // defpackage.edg
    public final synchronized int a() {
        return this.b.f();
    }

    @Override // defpackage.edg
    public final synchronized Object b() {
        int a = this.a.a();
        if (this.e == null || this.c < this.b.a || this.d != a) {
            this.e = this.a.b(this.b.c());
            this.c = this.b.a;
            this.d = a;
        }
        return this.e;
    }
}
