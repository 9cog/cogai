package defpackage;
/* compiled from: PG */
/* renamed from: gka  reason: default package */
/* loaded from: classes.dex */
final class gka implements obb {
    private final int a;
    private final gjz b;

    public gka(gjz gjzVar, int i) {
        this.b = gjzVar;
        this.a = i;
    }

    @Override // defpackage.obb
    public final void a(Object obj, obe obeVar) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        this.b.b((gkn) obj, obeVar);
                        return;
                    }
                    gjw gjwVar = (gjw) obj;
                    this.b.d(obeVar);
                    return;
                }
                gkl gklVar = (gkl) obj;
                this.b.e(obeVar);
                return;
            }
            this.b.c((gkp) obj, obeVar);
            return;
        }
        this.b.a((gjs) obj, obeVar);
    }
}
