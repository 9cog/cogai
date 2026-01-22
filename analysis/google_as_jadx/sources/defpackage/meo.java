package defpackage;
/* compiled from: PG */
/* renamed from: meo  reason: default package */
/* loaded from: classes.dex */
public final class meo {
    public final meu a;

    public meo() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof meo) {
            return this.a.equals(((meo) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return this.a.toString();
    }

    public meo(meu meuVar) {
        this.a = meuVar;
    }
}
