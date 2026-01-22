package defpackage;

import java.io.InputStream;
/* compiled from: PG */
/* renamed from: kax  reason: default package */
/* loaded from: classes.dex */
public final class kax {
    public final mpk a;
    private final mnl b;

    public kax() {
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [mpk, java.lang.Object] */
    public final mpk a(InputStream inputStream) {
        return this.a.getParserForType().g(inputStream, this.b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kax) {
            kax kaxVar = (kax) obj;
            if (this.a.equals(kaxVar.a) && this.b.equals(kaxVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        mnl mnlVar = this.b;
        String obj = this.a.toString();
        String obj2 = mnlVar.toString();
        return "ProtoSerializer{defaultValue=" + obj + ", extensionRegistryLite=" + obj2 + "}";
    }

    public kax(mpk mpkVar, mnl mnlVar) {
        if (mpkVar == null) {
            throw new NullPointerException("Null defaultValue");
        }
        this.a = mpkVar;
        if (mnlVar != null) {
            this.b = mnlVar;
            return;
        }
        throw new NullPointerException("Null extensionRegistryLite");
    }
}
