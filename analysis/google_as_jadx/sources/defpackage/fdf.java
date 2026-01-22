package defpackage;
/* compiled from: PG */
/* renamed from: fdf  reason: default package */
/* loaded from: classes.dex */
final class fdf extends ogp implements oft {
    final /* synthetic */ fdh a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fdf(fdh fdhVar) {
        super(1);
        this.a = fdhVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
        if (r5.a != defpackage.evx.c) goto L11;
     */
    @Override // defpackage.oft
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        ewi ewiVar = (ewi) obj;
        ogo.e(ewiVar, "it");
        boolean z = false;
        if (ewiVar instanceof ewi) {
            if (!fdh.a.contains(ewiVar.b)) {
                fdh fdhVar = this.a;
                if (ewiVar.a != evx.b) {
                    if (((exb) fdhVar.b.f()).C) {
                    }
                }
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
