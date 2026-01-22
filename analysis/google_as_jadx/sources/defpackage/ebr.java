package defpackage;
/* compiled from: PG */
/* renamed from: ebr  reason: default package */
/* loaded from: classes.dex */
final class ebr extends ogp implements oft {
    private final /* synthetic */ int c;
    public static final ebr b = new ebr(1);
    public static final ebr a = new ebr(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ebr(int i) {
        super(1);
        this.c = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.c != 0) {
            ebl eblVar = (ebl) obj;
            ogo.e(eblVar, "obj");
            return eblVar.name();
        }
        ebj ebjVar = (ebj) obj;
        ogo.e(ebjVar, "obj");
        return ebjVar.name();
    }
}
