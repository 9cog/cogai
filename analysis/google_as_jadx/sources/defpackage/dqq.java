package defpackage;
/* compiled from: PG */
/* renamed from: dqq  reason: default package */
/* loaded from: classes.dex */
public final class dqq implements edl {
    public static final dqq a = new dqq();

    private dqq() {
    }

    @Override // defpackage.edl
    public final /* synthetic */ Object a(Object obj) {
        neq neqVar = (neq) obj;
        ogo.e(neqVar, "flags");
        boolean z = true;
        if (!neqVar.c && !neqVar.b) {
            z = false;
        }
        return new jas(z, neqVar.b, neqVar.a);
    }
}
