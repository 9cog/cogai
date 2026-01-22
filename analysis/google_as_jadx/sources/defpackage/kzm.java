package defpackage;
/* compiled from: PG */
/* renamed from: kzm  reason: default package */
/* loaded from: classes.dex */
public final class kzm extends kzi {
    private static final long serialVersionUID = 0;
    public final Object a;

    public kzm(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.kzi
    public final kzi a(kza kzaVar) {
        Object a = kzaVar.a(this.a);
        a.x(a, "the Function passed to Optional.transform() must not return null.");
        return new kzm(a);
    }

    @Override // defpackage.kzi
    public final Object b() {
        return this.a;
    }

    @Override // defpackage.kzi
    public final Object c(Object obj) {
        a.x(obj, "use Optional.orNull() instead of Optional.or(null)");
        return this.a;
    }

    @Override // defpackage.kzi
    public final Object d() {
        return this.a;
    }

    @Override // defpackage.kzi
    public final boolean e() {
        return true;
    }

    @Override // defpackage.kzi
    public final boolean equals(Object obj) {
        if (obj instanceof kzm) {
            return this.a.equals(((kzm) obj).a);
        }
        return false;
    }

    @Override // defpackage.kzi
    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        String obj = this.a.toString();
        return "Optional.of(" + obj + ")";
    }
}
