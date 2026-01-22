package defpackage;
/* compiled from: PG */
/* renamed from: iur  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iur implements ihn {
    public final /* synthetic */ ily a;
    public final /* synthetic */ String b;
    public final /* synthetic */ inc c;
    public final /* synthetic */ long d;
    private final /* synthetic */ int e;

    public /* synthetic */ iur(ily ilyVar, String str, inc incVar, long j, int i) {
        this.e = i;
        this.a = ilyVar;
        this.b = str;
        this.c = incVar;
        this.d = j;
    }

    @Override // defpackage.ihn
    public final void a(Object obj) {
        if (this.e != 0) {
            long j = this.d;
            inc incVar = this.c;
            ((irj) obj).i(this.a, this.b, incVar, j);
            return;
        }
        long j2 = this.d;
        inc incVar2 = this.c;
        ((irj) obj).f(this.a, this.b, incVar2, j2);
    }
}
