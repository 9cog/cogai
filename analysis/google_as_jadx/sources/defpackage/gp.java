package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: gp  reason: default package */
/* loaded from: classes.dex */
public final class gp implements fr {
    final /* synthetic */ gq a;

    public gp(gq gqVar) {
        this.a = gqVar;
    }

    @Override // defpackage.fr
    public final void a(fg fgVar, boolean z) {
        if (fgVar instanceof ga) {
            fgVar.a().i(false);
        }
        fr frVar = this.a.e;
        if (frVar != null) {
            frVar.a(fgVar, z);
        }
    }

    @Override // defpackage.fr
    public final boolean b(fg fgVar) {
        gq gqVar = this.a;
        if (fgVar != gqVar.c) {
            fi fiVar = ((ga) fgVar).l;
            fr frVar = gqVar.e;
            if (frVar != null) {
                return frVar.b(fgVar);
            }
            return false;
        }
        return false;
    }
}
