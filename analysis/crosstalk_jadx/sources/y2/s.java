package y2;

import java.util.Arrays;
/* loaded from: classes.dex */
final class s extends r {

    /* renamed from: g  reason: collision with root package name */
    private final byte[] f16464g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f16464g = bArr;
    }

    @Override // y2.r
    final byte[] l() {
        return this.f16464g;
    }
}
