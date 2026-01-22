package y4;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e<T> extends c<T> {

    /* renamed from: e  reason: collision with root package name */
    private final T f16501e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(T t9) {
        this.f16501e = t9;
    }

    @Override // y4.c
    public T d(T t9) {
        d.h(t9, "use Optional.orNull() instead of Optional.or(null)");
        return this.f16501e;
    }

    @Override // y4.c
    public T e() {
        return this.f16501e;
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f16501e.equals(((e) obj).f16501e);
        }
        return false;
    }

    public int hashCode() {
        return this.f16501e.hashCode() + 1502476572;
    }

    public String toString() {
        return "Optional.of(" + this.f16501e + ")";
    }
}
