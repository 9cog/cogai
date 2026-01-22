package defpackage;
/* compiled from: PG */
/* renamed from: kyi  reason: default package */
/* loaded from: classes.dex */
public final class kyi extends kzi {
    public static final kyi a = new kyi();
    private static final long serialVersionUID = 0;

    private kyi() {
    }

    private Object readResolve() {
        return a;
    }

    @Override // defpackage.kzi
    public final kzi a(kza kzaVar) {
        return a;
    }

    @Override // defpackage.kzi
    public final Object b() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // defpackage.kzi
    public final Object c(Object obj) {
        a.x(obj, "use Optional.orNull() instead of Optional.or(null)");
        return obj;
    }

    @Override // defpackage.kzi
    public final Object d() {
        return null;
    }

    @Override // defpackage.kzi
    public final boolean e() {
        return false;
    }

    @Override // defpackage.kzi
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return false;
    }

    @Override // defpackage.kzi
    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }
}
