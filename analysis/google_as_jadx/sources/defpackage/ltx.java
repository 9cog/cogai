package defpackage;

import java.io.OutputStream;
/* compiled from: PG */
/* renamed from: ltx  reason: default package */
/* loaded from: classes.dex */
final class ltx extends OutputStream {
    public final String toString() {
        return "ByteStreams.nullOutputStream()";
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        hgz.at(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        hgz.at(bArr);
        hgz.al(i, i2 + i, bArr.length);
    }
}
