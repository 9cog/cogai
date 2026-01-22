package defpackage;
/* compiled from: PG */
/* renamed from: obg  reason: default package */
/* loaded from: classes.dex */
public class obg extends obf {
    final /* synthetic */ obh a;

    /* JADX INFO: Access modifiers changed from: protected */
    public obg(obh obhVar) {
        this.a = obhVar;
    }

    @Override // defpackage.obf, defpackage.nia
    public void f(ngi ngiVar, nig nigVar) {
        obh obhVar = this.a;
        if (obhVar.c != ngi.SHUTDOWN) {
            obhVar.c = ngiVar;
            obhVar.d = nigVar;
            obj objVar = obhVar.e;
            if (!objVar.i) {
                objVar.g();
            }
        }
    }

    @Override // defpackage.obf
    protected final nia g() {
        return this.a.e.h;
    }
}
