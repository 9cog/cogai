package x;

import x.a1;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class f extends a1.a {

    /* renamed from: a  reason: collision with root package name */
    private final int f15937a;

    /* renamed from: b  reason: collision with root package name */
    private final a1 f15938b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(int i10, a1 a1Var) {
        this.f15937a = i10;
        if (a1Var == null) {
            throw new NullPointerException("Null surfaceOutput");
        }
        this.f15938b = a1Var;
    }

    @Override // x.a1.a
    public int a() {
        return this.f15937a;
    }

    @Override // x.a1.a
    public a1 b() {
        return this.f15938b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a1.a) {
            a1.a aVar = (a1.a) obj;
            return this.f15937a == aVar.a() && this.f15938b.equals(aVar.b());
        }
        return false;
    }

    public int hashCode() {
        return ((this.f15937a ^ 1000003) * 1000003) ^ this.f15938b.hashCode();
    }

    public String toString() {
        return "Event{eventCode=" + this.f15937a + ", surfaceOutput=" + this.f15938b + "}";
    }
}
