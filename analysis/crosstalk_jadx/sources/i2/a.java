package i2;
/* loaded from: classes.dex */
final class a<T> extends c<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Integer f9683a;

    /* renamed from: b  reason: collision with root package name */
    private final T f9684b;

    /* renamed from: c  reason: collision with root package name */
    private final d f9685c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Integer num, T t9, d dVar) {
        this.f9683a = num;
        if (t9 == null) {
            throw new NullPointerException("Null payload");
        }
        this.f9684b = t9;
        if (dVar == null) {
            throw new NullPointerException("Null priority");
        }
        this.f9685c = dVar;
    }

    @Override // i2.c
    public Integer a() {
        return this.f9683a;
    }

    @Override // i2.c
    public T b() {
        return this.f9684b;
    }

    @Override // i2.c
    public d c() {
        return this.f9685c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            Integer num = this.f9683a;
            if (num != null ? num.equals(cVar.a()) : cVar.a() == null) {
                if (this.f9684b.equals(cVar.b()) && this.f9685c.equals(cVar.c())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f9683a;
        return (((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f9684b.hashCode()) * 1000003) ^ this.f9685c.hashCode();
    }

    public String toString() {
        return "Event{code=" + this.f9683a + ", payload=" + this.f9684b + ", priority=" + this.f9685c + "}";
    }
}
