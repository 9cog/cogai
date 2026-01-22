package defpackage;
/* compiled from: PG */
/* renamed from: ags  reason: default package */
/* loaded from: classes.dex */
public final class ags extends ofb implements ofx {
    int a;
    final /* synthetic */ oft b;
    private /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ags(oft oftVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = oftVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ags) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        Throwable th;
        aha ahaVar;
        oeq oeqVar = oeq.a;
        if (this.a != 0) {
            ahaVar = (aha) this.c;
            try {
                obr.k(obj);
            } catch (Throwable th2) {
                th = th2;
                ahaVar.a();
                throw th;
            }
        } else {
            obr.k(obj);
            oel oelVar = ((okh) this.c).bJ().get(aha.c);
            ogo.b(oelVar);
            aha ahaVar2 = (aha) oelVar;
            ahaVar2.b.incrementAndGet();
            try {
                oft oftVar = this.b;
                this.c = ahaVar2;
                this.a = 1;
                Object a = oftVar.a(this);
                if (a != oeqVar) {
                    obj = a;
                    ahaVar = ahaVar2;
                } else {
                    return oeqVar;
                }
            } catch (Throwable th3) {
                th = th3;
                ahaVar = ahaVar2;
                ahaVar.a();
                throw th;
            }
        }
        ahaVar.a();
        return obj;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        ags agsVar = new ags(this.b, oeiVar);
        agsVar.c = obj;
        return agsVar;
    }
}
