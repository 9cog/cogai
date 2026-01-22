package defpackage;
/* compiled from: PG */
/* renamed from: neb  reason: default package */
/* loaded from: classes.dex */
public final class neb implements ned {
    private neh a;

    public static void b(neb nebVar, neh nehVar) {
        ogl.U(nehVar);
        if (nebVar.a == null) {
            nebVar.a = nehVar;
            return;
        }
        throw new IllegalStateException();
    }

    @Override // defpackage.obt, defpackage.obs
    public final Object a() {
        neh nehVar = this.a;
        if (nehVar != null) {
            return nehVar.a();
        }
        throw new IllegalStateException();
    }
}
