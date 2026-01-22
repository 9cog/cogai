package x;

import android.view.Surface;
import x.l1;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class g extends l1.g {

    /* renamed from: a  reason: collision with root package name */
    private final int f15940a;

    /* renamed from: b  reason: collision with root package name */
    private final Surface f15941b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(int i10, Surface surface) {
        this.f15940a = i10;
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.f15941b = surface;
    }

    @Override // x.l1.g
    public int a() {
        return this.f15940a;
    }

    @Override // x.l1.g
    public Surface b() {
        return this.f15941b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l1.g) {
            l1.g gVar = (l1.g) obj;
            return this.f15940a == gVar.a() && this.f15941b.equals(gVar.b());
        }
        return false;
    }

    public int hashCode() {
        return ((this.f15940a ^ 1000003) * 1000003) ^ this.f15941b.hashCode();
    }

    public String toString() {
        return "Result{resultCode=" + this.f15940a + ", surface=" + this.f15941b + "}";
    }
}
