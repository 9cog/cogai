package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: byo  reason: default package */
/* loaded from: classes.dex */
public final class byo implements ned {
    public static byl b(hdy hdyVar, ecw ecwVar, edg edgVar, nzn nznVar, cap capVar, edc edcVar, Optional optional, hnd hndVar, bxv bxvVar) {
        ogo.e(hdyVar, "configReader");
        ogo.e(ecwVar, "fullModelReader");
        ogo.e(edgVar, "rankerModelReader");
        ogo.e(nznVar, "screenContextProvider");
        ogo.e(capVar, "learningController");
        ogo.e(edcVar, "pim");
        ogo.e(optional, "activeUsersLogger");
        ogo.e(hndVar, "clock");
        ogo.e(bxvVar, "conversationSnapshotHolder");
        final byl bylVar = new byl(hdyVar, edgVar, nznVar, capVar, (ehd) ogy.e(optional), hndVar, bxvVar);
        ecwVar.d(new hel() { // from class: bym
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                gav gavVar = (gav) obj2;
                ogo.e((gav) obj, "<unused var>");
                byl.this.i();
            }
        });
        edcVar.c(new edb() { // from class: byn
            @Override // defpackage.edb
            public final void a() {
                byl.this.i();
            }
        });
        return bylVar;
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
