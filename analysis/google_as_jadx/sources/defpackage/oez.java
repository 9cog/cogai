package defpackage;
/* compiled from: PG */
/* renamed from: oez  reason: default package */
/* loaded from: classes.dex */
public abstract class oez extends oev {
    public oez(oei oeiVar) {
        super(oeiVar);
        if (oeiVar != null && oeiVar.e() != oep.a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // defpackage.oei
    public final oeo e() {
        return oep.a;
    }
}
