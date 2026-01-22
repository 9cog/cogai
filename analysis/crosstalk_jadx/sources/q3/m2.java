package q3;
/* loaded from: classes.dex */
final class m2 implements r2 {

    /* renamed from: a  reason: collision with root package name */
    private final int f13295a;

    /* renamed from: b  reason: collision with root package name */
    private final q2 f13296b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m2(int i10, q2 q2Var) {
        this.f13295a = i10;
        this.f13296b = q2Var;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return r2.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r2) {
            r2 r2Var = (r2) obj;
            return this.f13295a == r2Var.zza() && this.f13296b.equals(r2Var.zzb());
        }
        return false;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f13295a ^ 14552422) + (this.f13296b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f13295a + "intEncoding=" + this.f13296b + ')';
    }

    @Override // q3.r2
    public final int zza() {
        return this.f13295a;
    }

    @Override // q3.r2
    public final q2 zzb() {
        return this.f13296b;
    }
}
