package defpackage;
/* compiled from: PG */
/* renamed from: iaf  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iaf implements lzc {
    public final /* synthetic */ ial a;
    private final /* synthetic */ int b;

    public /* synthetic */ iaf(ial ialVar, int i) {
        this.b = i;
        this.a = ialVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        if (this.b != 0) {
            ial ialVar = this.a;
            return knj.D(ialVar.b.c(), new iae(ialVar, (Boolean) obj, 3), ialVar.d);
        }
        ial ialVar2 = this.a;
        return knj.D(ialVar2.b(ialVar2.c.a()), new iae(ialVar2, (igi) obj, 5), ialVar2.d);
    }
}
