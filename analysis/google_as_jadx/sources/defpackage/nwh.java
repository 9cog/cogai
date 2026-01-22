package defpackage;
/* compiled from: PG */
/* renamed from: nwh  reason: default package */
/* loaded from: classes.dex */
final class nwh extends nwf {
    @Override // defpackage.nwf
    public final boolean a(nwi nwiVar) {
        synchronized (nwiVar) {
            if (nwiVar.a == 0) {
                nwiVar.a = -1;
                return true;
            }
            return false;
        }
    }

    @Override // defpackage.nwf
    public final void b(nwi nwiVar) {
        synchronized (nwiVar) {
            nwiVar.a = 0;
        }
    }
}
