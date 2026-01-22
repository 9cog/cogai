package k2;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private final i2.b f11152a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f11153b;

    public h(i2.b bVar, byte[] bArr) {
        if (bVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f11152a = bVar;
        this.f11153b = bArr;
    }

    public byte[] a() {
        return this.f11153b;
    }

    public i2.b b() {
        return this.f11152a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f11152a.equals(hVar.f11152a)) {
                return Arrays.equals(this.f11153b, hVar.f11153b);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f11152a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f11153b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f11152a + ", bytes=[...]}";
    }
}
