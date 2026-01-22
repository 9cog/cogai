package defpackage;

import java.io.OutputStream;
/* compiled from: PG */
/* renamed from: ntz  reason: default package */
/* loaded from: classes.dex */
final class ntz extends OutputStream {
    final /* synthetic */ nub a;

    public ntz(nub nubVar) {
        this.a = nubVar;
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        write(new byte[]{(byte) i}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        this.a.d(bArr, i, i2);
    }
}
