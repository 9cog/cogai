package y2;

import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
abstract class t extends r {

    /* renamed from: h  reason: collision with root package name */
    private static final WeakReference f16465h = new WeakReference(null);

    /* renamed from: g  reason: collision with root package name */
    private WeakReference f16466g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(byte[] bArr) {
        super(bArr);
        this.f16466g = f16465h;
    }

    protected abstract byte[] G1();

    @Override // y2.r
    final byte[] l() {
        byte[] bArr;
        synchronized (this) {
            bArr = (byte[]) this.f16466g.get();
            if (bArr == null) {
                bArr = G1();
                this.f16466g = new WeakReference(bArr);
            }
        }
        return bArr;
    }
}
