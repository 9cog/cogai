package defpackage;
/* compiled from: PG */
/* renamed from: eka  reason: default package */
/* loaded from: classes.dex */
public final class eka {
    public static final eka a;
    public final fni b;
    private final Cfor c;

    static {
        Cfor cfor = Cfor.a;
        fni fniVar = fni.a;
        if (cfor != null) {
            if (fniVar != null) {
                a = new eka(cfor, fniVar);
                return;
            }
            throw new NullPointerException("Null context");
        }
        throw new NullPointerException("Null hierarchy");
    }

    public eka() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eka) {
            eka ekaVar = (eka) obj;
            if (this.c.equals(ekaVar.c) && this.b.equals(ekaVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() ^ ((this.c.hashCode() ^ 1000003) * 1000003)) * 1000003;
    }

    public final String toString() {
        fni fniVar = this.b;
        String valueOf = String.valueOf(this.c);
        String valueOf2 = String.valueOf(fniVar);
        return "ScreenContent{hierarchy=" + valueOf + ", context=" + valueOf2 + ", contentUri=null}";
    }

    public eka(Cfor cfor, fni fniVar) {
        this.c = cfor;
        this.b = fniVar;
    }
}
