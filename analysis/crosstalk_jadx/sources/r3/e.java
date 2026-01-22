package r3;
/* loaded from: classes.dex */
final class e implements j {

    /* renamed from: a  reason: collision with root package name */
    private final int f14280a;

    /* renamed from: b  reason: collision with root package name */
    private final i f14281b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(int i10, i iVar) {
        this.f14280a = i10;
        this.f14281b = iVar;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return j.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            return this.f14280a == jVar.zza() && this.f14281b.equals(jVar.zzb());
        }
        return false;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f14280a ^ 14552422) + (this.f14281b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f14280a + "intEncoding=" + this.f14281b + ')';
    }

    @Override // r3.j
    public final int zza() {
        return this.f14280a;
    }

    @Override // r3.j
    public final i zzb() {
        return this.f14281b;
    }
}
