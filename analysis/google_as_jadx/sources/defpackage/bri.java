package defpackage;
/* compiled from: PG */
/* renamed from: bri  reason: default package */
/* loaded from: classes.dex */
public final class bri implements AutoCloseable {
    public final lgq a;
    public final ecm b;
    private final AutoCloseable c;

    public bri() {
        throw null;
    }

    public static nqj a() {
        nqj nqjVar = new nqj();
        int i = lgq.d;
        nqjVar.p(lmc.a);
        nqjVar.o(ecm.a);
        return nqjVar;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        AutoCloseable autoCloseable = this.c;
        if (autoCloseable != null) {
            autoCloseable.close();
        }
    }

    public final boolean equals(Object obj) {
        AutoCloseable autoCloseable;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bri) {
            bri briVar = (bri) obj;
            if (hie.T(this.a, briVar.a) && this.b.equals(briVar.b) && ((autoCloseable = this.c) != null ? autoCloseable.equals(briVar.c) : briVar.c == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
        AutoCloseable autoCloseable = this.c;
        if (autoCloseable == null) {
            hashCode = 0;
        } else {
            hashCode = autoCloseable.hashCode();
        }
        return hashCode ^ (hashCode2 * 1000003);
    }

    public final String toString() {
        AutoCloseable autoCloseable = this.c;
        ecm ecmVar = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(ecmVar);
        String valueOf3 = String.valueOf(autoCloseable);
        return "FeatureSpecs{annotatorSpecs=" + valueOf + ", allowlistSpec=" + valueOf2 + ", closer=" + valueOf3 + "}";
    }

    public bri(lgq lgqVar, ecm ecmVar, AutoCloseable autoCloseable) {
        this.a = lgqVar;
        this.b = ecmVar;
        this.c = autoCloseable;
    }
}
