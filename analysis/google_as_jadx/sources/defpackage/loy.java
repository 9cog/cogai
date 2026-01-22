package defpackage;
/* compiled from: PG */
/* renamed from: loy  reason: default package */
/* loaded from: classes.dex */
public abstract class loy {
    public static final loy c = new lou();
    public static final loy d = new lou();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static loy b(loy loyVar, loy loyVar2) {
        loy loyVar3;
        if (loyVar == null) {
            return loyVar2;
        }
        if (loyVar2 == null) {
            return loyVar;
        }
        loy loyVar4 = c;
        if (loyVar != loyVar4 && loyVar2 != (loyVar3 = d)) {
            if (loyVar2 != loyVar4 && loyVar != loyVar3) {
                return new lov(loyVar, loyVar2);
            }
            return loyVar2;
        }
        return loyVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void a();
}
