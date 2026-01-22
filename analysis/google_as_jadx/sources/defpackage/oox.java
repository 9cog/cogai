package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: oox  reason: default package */
/* loaded from: classes.dex */
public final class oox implements oku {
    public final ooz a;
    public final long b;
    public final Object c;
    public final oei d;

    public oox(ooz oozVar, long j, Object obj, oei oeiVar) {
        this.a = oozVar;
        this.b = j;
        this.c = obj;
        this.d = oeiVar;
    }

    @Override // defpackage.oku
    public final void bC() {
        ooz oozVar = this.a;
        synchronized (oozVar) {
            if (this.b < oozVar.c()) {
                return;
            }
            Object[] objArr = oozVar.a;
            ogo.b(objArr);
            if (opa.a(objArr, this.b) != this) {
                return;
            }
            opa.b(objArr, this.b, opa.a);
            oozVar.f();
        }
    }
}
