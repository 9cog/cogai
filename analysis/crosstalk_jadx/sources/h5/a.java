package h5;

import h5.d;
import java.lang.annotation.Annotation;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private int f9587a;

    /* renamed from: b  reason: collision with root package name */
    private d.a f9588b = d.a.DEFAULT;

    /* renamed from: h5.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0134a implements d {

        /* renamed from: a  reason: collision with root package name */
        private final int f9589a;

        /* renamed from: b  reason: collision with root package name */
        private final d.a f9590b;

        C0134a(int i10, d.a aVar) {
            this.f9589a = i10;
            this.f9590b = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public Class<? extends Annotation> annotationType() {
            return d.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof d) {
                d dVar = (d) obj;
                return this.f9589a == dVar.tag() && this.f9590b.equals(dVar.intEncoding());
            }
            return false;
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (this.f9589a ^ 14552422) + (this.f9590b.hashCode() ^ 2041407134);
        }

        @Override // h5.d
        public d.a intEncoding() {
            return this.f9590b;
        }

        @Override // h5.d
        public int tag() {
            return this.f9589a;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f9589a + "intEncoding=" + this.f9590b + ')';
        }
    }

    public static a b() {
        return new a();
    }

    public d a() {
        return new C0134a(this.f9587a, this.f9588b);
    }

    public a c(int i10) {
        this.f9587a = i10;
        return this;
    }
}
