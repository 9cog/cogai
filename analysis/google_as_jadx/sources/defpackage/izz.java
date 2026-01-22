package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: izz  reason: default package */
/* loaded from: classes.dex */
public final class izz implements izb {
    private final izd a;
    private final Set b;
    private final hie c;

    public izz(izd izdVar, hie hieVar, Set set) {
        ogo.e(izdVar, "descriptor");
        ogo.e(set, "connectionTypes");
        this.a = izdVar;
        this.c = hieVar;
        this.b = set;
    }

    @Override // defpackage.izb
    public final izd a() {
        return this.a;
    }

    @Override // defpackage.izb
    public final Set b() {
        return this.b;
    }

    @Override // defpackage.izb
    public final hie d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof izz)) {
            return false;
        }
        izz izzVar = (izz) obj;
        if (ogo.i(this.a, izzVar.a) && ogo.i(this.c, izzVar.c) && ogo.i(this.b, izzVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.c.hashCode()) * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "ManagedDataType(descriptor=" + this.a + ", managementStrategy=" + this.c + ", connectionTypes=" + this.b + ")";
    }

    @Override // defpackage.izb
    public final /* synthetic */ void c() {
    }
}
