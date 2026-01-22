package l2;

import java.util.Arrays;
import l2.f;
/* loaded from: classes.dex */
final class a extends f {

    /* renamed from: a  reason: collision with root package name */
    private final Iterable<k2.i> f11551a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f11552b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class b extends f.a {

        /* renamed from: a  reason: collision with root package name */
        private Iterable<k2.i> f11553a;

        /* renamed from: b  reason: collision with root package name */
        private byte[] f11554b;

        @Override // l2.f.a
        public f a() {
            String str = "";
            if (this.f11553a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new a(this.f11553a, this.f11554b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // l2.f.a
        public f.a b(Iterable<k2.i> iterable) {
            if (iterable != null) {
                this.f11553a = iterable;
                return this;
            }
            throw new NullPointerException("Null events");
        }

        @Override // l2.f.a
        public f.a c(byte[] bArr) {
            this.f11554b = bArr;
            return this;
        }
    }

    private a(Iterable<k2.i> iterable, byte[] bArr) {
        this.f11551a = iterable;
        this.f11552b = bArr;
    }

    @Override // l2.f
    public Iterable<k2.i> b() {
        return this.f11551a;
    }

    @Override // l2.f
    public byte[] c() {
        return this.f11552b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f11551a.equals(fVar.b())) {
                if (Arrays.equals(this.f11552b, fVar instanceof a ? ((a) fVar).f11552b : fVar.c())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f11551a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f11552b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f11551a + ", extras=" + Arrays.toString(this.f11552b) + "}";
    }
}
