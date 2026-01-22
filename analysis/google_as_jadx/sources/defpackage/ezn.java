package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ezn  reason: default package */
/* loaded from: classes.dex */
public final class ezn extends ogp implements oft {
    final /* synthetic */ Object a;
    final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ezn(Object obj, Object obj2, int i) {
        super(1);
        this.c = i;
        this.a = obj;
        this.b = obj2;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, oft] */
    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.c != 0) {
            fcs fcsVar = (fcs) obj;
            ogo.e(fcsVar, "it");
            ewl m = ((ezt) this.b).m(fcsVar);
            if (m == null) {
                return false;
            }
            return (Boolean) this.a.a(m);
        }
        fcs fcsVar2 = (fcs) obj;
        ogo.e(fcsVar2, "it");
        ewl m2 = ((ezt) this.a).m(fcsVar2);
        if (m2 == null) {
            return false;
        }
        return Boolean.valueOf(ogo.i(m2, this.b));
    }
}
