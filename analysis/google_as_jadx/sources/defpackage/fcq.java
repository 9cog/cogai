package defpackage;
/* compiled from: PG */
/* renamed from: fcq  reason: default package */
/* loaded from: classes.dex */
public final class fcq extends ogp implements oft {
    final /* synthetic */ fcr a;
    final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fcq(fcr fcrVar, Object obj, int i) {
        super(1);
        this.c = i;
        this.a = fcrVar;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.lang.Iterable] */
    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                bdx bdxVar = (bdx) obj;
                ogo.e(bdxVar, "_connection");
                this.a.b.c(bdxVar, this.b);
                return ocn.a;
            }
            bdx bdxVar2 = (bdx) obj;
            ogo.e(bdxVar2, "_connection");
            this.a.c.c(bdxVar2, this.b);
            return ocn.a;
        }
        bdx bdxVar3 = (bdx) obj;
        ogo.e(bdxVar3, "_connection");
        this.a.b.d(bdxVar3, this.b);
        return ocn.a;
    }
}
