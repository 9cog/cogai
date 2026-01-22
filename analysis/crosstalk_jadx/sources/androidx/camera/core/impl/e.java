package androidx.camera.core.impl;
/* loaded from: classes.dex */
final class e extends h1 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f2280a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null value");
        }
        this.f2280a = obj;
    }

    @Override // androidx.camera.core.impl.h1
    public Object b() {
        return this.f2280a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h1) {
            return this.f2280a.equals(((h1) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f2280a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Identifier{value=" + this.f2280a + "}";
    }
}
