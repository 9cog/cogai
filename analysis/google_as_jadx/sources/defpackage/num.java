package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: num  reason: default package */
/* loaded from: classes.dex */
public final class num {
    public final nif a;
    public ngi b;
    public boolean c = false;
    public ngj d = ngj.a(ngi.IDLE);

    public num(nif nifVar, ngi ngiVar) {
        this.a = nifVar;
        this.b = ngiVar;
    }

    public final ngi a() {
        return this.d.a;
    }

    public final void b(ngi ngiVar) {
        boolean z;
        this.b = ngiVar;
        if (ngiVar != ngi.READY && ngiVar != ngi.TRANSIENT_FAILURE) {
            if (ngiVar == ngi.IDLE) {
                z = false;
            } else {
                return;
            }
        } else {
            z = true;
        }
        this.c = z;
    }
}
