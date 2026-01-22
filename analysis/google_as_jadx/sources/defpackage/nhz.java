package defpackage;
/* compiled from: PG */
/* renamed from: nhz  reason: default package */
/* loaded from: classes.dex */
public final class nhz extends nig {
    private final nic a;

    public nhz(nic nicVar) {
        a.x(nicVar, "result");
        this.a = nicVar;
    }

    @Override // defpackage.nig
    public final nic a(nid nidVar) {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nhz)) {
            return false;
        }
        return this.a.equals(((nhz) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        String obj = this.a.toString();
        return "FixedResultPicker(" + obj + ")";
    }
}
