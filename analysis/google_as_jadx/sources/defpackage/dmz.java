package defpackage;
/* compiled from: PG */
/* renamed from: dmz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dmz implements Runnable {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ dmz(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    dni dniVar = (dni) this.a;
                    int ordinal = dniVar.b.j.ordinal();
                    if (ordinal != 5 && ordinal != 6) {
                        return;
                    }
                    dniVar.b.T(dniVar.a.c);
                    return;
                }
                dnn dnnVar = (dnn) this.a;
                dmq dmqVar = dnnVar.f;
                if (dmqVar != null) {
                    if (dmqVar.g()) {
                        dnnVar.f.c();
                        dnnVar.f.a();
                        return;
                    }
                    dnnVar.N(true);
                    return;
                }
                return;
            }
            ((div) this.a).a();
            return;
        }
        ((div) this.a).h();
    }
}
