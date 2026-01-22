package defpackage;
/* compiled from: PG */
/* renamed from: eik  reason: default package */
/* loaded from: classes.dex */
public final class eik implements edl {
    @Override // defpackage.edl
    public final /* synthetic */ Object a(Object obj) {
        nev nevVar = (nev) obj;
        eii eiiVar = new eii();
        eiiVar.b(true);
        eiiVar.a(0);
        eiiVar.c(0);
        eiiVar.d(0);
        eiiVar.b(nevVar.b);
        eiiVar.a((int) nevVar.a);
        eiiVar.c((int) nevVar.c);
        eiiVar.d((int) nevVar.d);
        if (eiiVar.e != 15) {
            StringBuilder sb = new StringBuilder();
            if ((1 & eiiVar.e) == 0) {
                sb.append(" enableScheduledTasks");
            }
            if ((eiiVar.e & 2) == 0) {
                sb.append(" defaultLogSampleInterval");
            }
            if ((eiiVar.e & 4) == 0) {
                sb.append(" groupStatsLogSampleInterval");
            }
            if ((eiiVar.e & 8) == 0) {
                sb.append(" storageStatsLogSampleInterval");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        return new eij(eiiVar.a, eiiVar.b, eiiVar.c, eiiVar.d);
    }
}
