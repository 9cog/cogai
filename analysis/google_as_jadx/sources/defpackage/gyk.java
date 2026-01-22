package defpackage;

import j$.util.Objects;
/* compiled from: PG */
/* renamed from: gyk  reason: default package */
/* loaded from: classes.dex */
final class gyk extends kyz {
    @Override // defpackage.kyz
    protected final /* synthetic */ int a(Object obj) {
        gvs gvsVar = (gvs) obj;
        return Objects.hash(gvsVar.d.c, gvsVar.c.c, Boolean.valueOf(gvsVar.e));
    }

    @Override // defpackage.kyz
    protected final /* synthetic */ boolean b(Object obj, Object obj2) {
        gvs gvsVar = (gvs) obj;
        gvs gvsVar2 = (gvs) obj2;
        if (gvsVar.d.c.equals(gvsVar2.d.c)) {
            if (gvsVar.c.c.equals(gvsVar2.c.c) && gvsVar.e == gvsVar2.e) {
                return true;
            }
            return false;
        }
        return false;
    }
}
