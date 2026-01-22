package f0;
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f8599a;

    public c() {
        this.f8599a = e0.b.a(e0.f.class) != null;
    }

    public int a(byte[] bArr) {
        byte b10;
        if (this.f8599a) {
            int i10 = 2;
            while (i10 + 4 <= bArr.length && (b10 = bArr[i10]) == -1) {
                int i11 = i10 + 2;
                int i12 = ((bArr[i11] & 255) << 8) | (bArr[i10 + 3] & 255);
                if (b10 == -1 && bArr[i10 + 1] == -38) {
                    while (true) {
                        int i13 = i11 + 2;
                        if (i13 > bArr.length) {
                            return bArr.length;
                        }
                        if (bArr[i11] == -1 && bArr[i11 + 1] == -39) {
                            return i13;
                        }
                        i11++;
                    }
                } else {
                    i10 += i12 + 2;
                }
            }
            return bArr.length;
        }
        return bArr.length;
    }
}
