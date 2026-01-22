package k2;

import java.util.Arrays;
import k2.o;
/* loaded from: classes.dex */
final class d extends o {

    /* renamed from: a  reason: collision with root package name */
    private final String f11132a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f11133b;

    /* renamed from: c  reason: collision with root package name */
    private final i2.d f11134c;

    /* loaded from: classes.dex */
    static final class b extends o.a {

        /* renamed from: a  reason: collision with root package name */
        private String f11135a;

        /* renamed from: b  reason: collision with root package name */
        private byte[] f11136b;

        /* renamed from: c  reason: collision with root package name */
        private i2.d f11137c;

        @Override // k2.o.a
        public o a() {
            String str = "";
            if (this.f11135a == null) {
                str = " backendName";
            }
            if (this.f11137c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new d(this.f11135a, this.f11136b, this.f11137c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // k2.o.a
        public o.a b(String str) {
            if (str != null) {
                this.f11135a = str;
                return this;
            }
            throw new NullPointerException("Null backendName");
        }

        @Override // k2.o.a
        public o.a c(byte[] bArr) {
            this.f11136b = bArr;
            return this;
        }

        @Override // k2.o.a
        public o.a d(i2.d dVar) {
            if (dVar != null) {
                this.f11137c = dVar;
                return this;
            }
            throw new NullPointerException("Null priority");
        }
    }

    private d(String str, byte[] bArr, i2.d dVar) {
        this.f11132a = str;
        this.f11133b = bArr;
        this.f11134c = dVar;
    }

    @Override // k2.o
    public String b() {
        return this.f11132a;
    }

    @Override // k2.o
    public byte[] c() {
        return this.f11133b;
    }

    @Override // k2.o
    public i2.d d() {
        return this.f11134c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f11132a.equals(oVar.b())) {
                if (Arrays.equals(this.f11133b, oVar instanceof d ? ((d) oVar).f11133b : oVar.c()) && this.f11134c.equals(oVar.d())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f11132a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f11133b)) * 1000003) ^ this.f11134c.hashCode();
    }
}
