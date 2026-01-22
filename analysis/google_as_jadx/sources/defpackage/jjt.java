package defpackage;
/* compiled from: PG */
/* renamed from: jjt  reason: default package */
/* loaded from: classes.dex */
public final class jjt {
    private final osl a;
    private final kzi b;
    private final boolean c;

    public jjt() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jjt) {
            jjt jjtVar = (jjt) obj;
            if (this.a.equals(jjtVar.a) && this.b.equals(jjtVar.b)) {
                boolean z = jjtVar.c;
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003)) * 1000003) ^ 1237;
    }

    public final String toString() {
        kzi kziVar = this.b;
        String obj = this.a.toString();
        String obj2 = kziVar.toString();
        return "LoggedAppFlow{appFlow=" + obj + ", loggedTimeMillis=" + obj2 + ", sampledOut=false}";
    }

    public jjt(osl oslVar, kzi kziVar, boolean z) {
        if (oslVar == null) {
            throw new NullPointerException("Null appFlow");
        }
        this.a = oslVar;
        this.b = kziVar;
        this.c = false;
    }
}
