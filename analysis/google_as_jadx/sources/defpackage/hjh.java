package defpackage;

import java.lang.ref.WeakReference;
/* compiled from: PG */
/* renamed from: hjh  reason: default package */
/* loaded from: classes.dex */
abstract class hjh extends hmi {
    private static final WeakReference a = new WeakReference(null);
    private WeakReference b;

    public hjh(byte[] bArr) {
        super(bArr);
        this.b = a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract byte[] b();

    @Override // defpackage.hmi
    public final byte[] w() {
        byte[] bArr;
        synchronized (this) {
            bArr = (byte[]) this.b.get();
            if (bArr == null) {
                bArr = b();
                this.b = new WeakReference(bArr);
            }
        }
        return bArr;
    }
}
