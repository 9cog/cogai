package defpackage;
/* compiled from: PG */
/* renamed from: nvg  reason: default package */
/* loaded from: classes.dex */
final class nvg implements nvn {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public nvg(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, ngf] */
    @Override // defpackage.nvn
    public final void a(nvw nvwVar) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                nvwVar.a.j((ngx) this.a);
                return;
            } else {
                nvwVar.a.h(this.a);
                return;
            }
        }
        nvwVar.a.i((ngu) this.a);
    }
}
