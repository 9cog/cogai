package defpackage;
/* compiled from: PG */
/* renamed from: cqh  reason: default package */
/* loaded from: classes.dex */
final class cqh extends ogp implements oft {
    final /* synthetic */ oga a;
    final /* synthetic */ String b;
    final /* synthetic */ Object c;
    final /* synthetic */ elm d;
    private final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cqh(oga ogaVar, String str, Object obj, elm elmVar, int i) {
        super(1);
        this.e = i;
        this.a = ogaVar;
        this.b = str;
        this.c = obj;
        this.d = elmVar;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.e != 0) {
            elq elqVar = (elq) obj;
            ogo.e(elqVar, "it");
            this.a.a(elqVar, 6, this.b, this.c, this.d);
            return ocn.a;
        }
        elq elqVar2 = (elq) obj;
        ogo.e(elqVar2, "it");
        this.a.a(elqVar2, 6, this.b, this.c, this.d);
        return ocn.a;
    }
}
