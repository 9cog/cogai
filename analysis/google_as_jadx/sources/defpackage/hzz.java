package defpackage;
/* compiled from: PG */
/* renamed from: hzz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hzz implements lzc {
    public final /* synthetic */ iac a;
    private final /* synthetic */ int b;

    public /* synthetic */ hzz(iac iacVar, int i) {
        this.b = i;
        this.a = iacVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                iac iacVar = this.a;
                return knj.D(iacVar.n(iacVar.a.e()), new hzx(iacVar, (igi) obj, 6), iacVar.b);
            }
            iac iacVar2 = this.a;
            return knj.D(iacVar2.n(iacVar2.a.b()), new hzx(iacVar2, (igi) obj, 11), iacVar2.b);
        }
        iac iacVar3 = this.a;
        return knj.D(iacVar3.n(iacVar3.a.k()), new hzx(iacVar3, (igi) obj, 3), iacVar3.b);
    }
}
