package defpackage;
/* compiled from: PG */
/* renamed from: gbx  reason: default package */
/* loaded from: classes.dex */
public final class gbx {
    public final fnv a;

    public gbx() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gbx) {
            return this.a.equals(((gbx) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        String obj = this.a.toString();
        return "EntitiesWrapper{entitiesData=" + obj + "}";
    }

    public gbx(fnv fnvVar) {
        this.a = fnvVar;
    }
}
