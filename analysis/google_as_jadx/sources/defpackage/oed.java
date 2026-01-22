package defpackage;
/* compiled from: PG */
/* renamed from: oed  reason: default package */
/* loaded from: classes.dex */
public final class oed implements oem {
    private final oft a;
    private final oem b;

    public oed(oem oemVar, oft oftVar) {
        ogo.e(oemVar, "baseKey");
        this.a = oftVar;
        this.b = oemVar instanceof oed ? ((oed) oemVar).b : oemVar;
    }

    public final oel a(oel oelVar) {
        return (oel) this.a.a(oelVar);
    }

    public final boolean b(oem oemVar) {
        ogo.e(oemVar, "key");
        if (oemVar != this && this.b != oemVar) {
            return false;
        }
        return true;
    }

    public oed() {
        this(oek.b, okc.a);
    }
}
