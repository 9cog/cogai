package defpackage;
/* compiled from: PG */
/* renamed from: lpc  reason: default package */
/* loaded from: classes.dex */
final class lpc implements lol {
    private final lol a;
    private final Object b;

    public lpc(lol lolVar, Object obj) {
        lre.m(lolVar, "log site key");
        this.a = lolVar;
        lre.m(obj, "log site qualifier");
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lpc)) {
            return false;
        }
        lpc lpcVar = (lpc) obj;
        if (!this.a.equals(lpcVar.a) || !this.b.equals(lpcVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }

    public final String toString() {
        Object obj = this.b;
        String obj2 = this.a.toString();
        String obj3 = obj.toString();
        return "SpecializedLogSiteKey{ delegate='" + obj2 + "', qualifier='" + obj3 + "' }";
    }
}
