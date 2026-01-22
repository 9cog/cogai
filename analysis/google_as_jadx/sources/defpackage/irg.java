package defpackage;
/* compiled from: PG */
/* renamed from: irg  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class irg implements ihn {
    public final /* synthetic */ ily a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    private final /* synthetic */ int e;

    public /* synthetic */ irg(ily ilyVar, String str, Object obj, long j, int i) {
        this.e = i;
        this.a = ilyVar;
        this.b = str;
        this.d = obj;
        this.c = j;
    }

    @Override // defpackage.ihn
    public final void a(Object obj) {
        if (this.e != 0) {
            irj irjVar = (irj) obj;
            long j = this.c;
            Object obj2 = this.d;
            irjVar.f(this.a, this.b, (inc) obj2, j);
            return;
        }
        inc e = ((ino) this.d).e();
        long j2 = this.c;
        ((irj) obj).i(this.a, this.b, e, j2);
    }
}
