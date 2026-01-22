package defpackage;
/* compiled from: PG */
/* renamed from: cqf  reason: default package */
/* loaded from: classes.dex */
final class cqf extends ogp implements oft {
    final /* synthetic */ cqi a;
    final /* synthetic */ cpn b;
    final /* synthetic */ long c;
    final /* synthetic */ String d;
    final /* synthetic */ elm e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cqf(cqi cqiVar, cpn cpnVar, elm elmVar, long j, String str) {
        super(1);
        this.a = cqiVar;
        this.b = cpnVar;
        this.e = elmVar;
        this.c = j;
        this.d = str;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        elq elqVar = (elq) obj;
        ogo.e(elqVar, "it");
        elqVar.l(6, this.a.b, this.b.name(), this.e);
        elqVar.k(6, this.a.c, this.c, this.e);
        elqVar.l(6, this.a.d, this.d, this.e);
        return ocn.a;
    }
}
