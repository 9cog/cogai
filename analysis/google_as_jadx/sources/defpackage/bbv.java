package defpackage;
/* compiled from: PG */
/* renamed from: bbv  reason: default package */
/* loaded from: classes.dex */
public final class bbv extends bga {
    final /* synthetic */ bfz a;
    final /* synthetic */ bga b;
    final /* synthetic */ bcb c;

    public bbv(bfz bfzVar, bga bgaVar, bcb bcbVar) {
        this.a = bfzVar;
        this.b = bgaVar;
        this.c = bcbVar;
    }

    @Override // defpackage.bga
    public final /* bridge */ /* synthetic */ Object a(bfz bfzVar) {
        Object obj;
        this.a.a(bfzVar.a, bfzVar.b, ((bcb) bfzVar.c).a, ((bcb) bfzVar.d).a, bfzVar.e, bfzVar.f, bfzVar.g);
        String str = (String) this.b.a(this.a);
        if (bfzVar.f == 1.0f) {
            obj = bfzVar.d;
        } else {
            obj = bfzVar.c;
        }
        bcb bcbVar = (bcb) obj;
        this.c.a(str, bcbVar.b, bcbVar.c, bcbVar.m, bcbVar.d, bcbVar.e, bcbVar.f, bcbVar.g, bcbVar.h, bcbVar.i, bcbVar.j, bcbVar.k, bcbVar.l);
        return this.c;
    }
}
