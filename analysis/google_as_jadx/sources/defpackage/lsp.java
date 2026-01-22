package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* compiled from: PG */
/* renamed from: lsp  reason: default package */
/* loaded from: classes.dex */
public abstract class lsp extends lsr {
    public final ByteBuffer a = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);

    protected abstract void a(byte b);

    @Override // defpackage.ltb
    public final void b(byte b) {
        a(b);
    }

    @Override // defpackage.lsr
    public final void c(char c) {
        this.a.putChar(c);
        d(2);
    }

    public final void d(int i) {
        try {
            e(this.a.array(), i);
        } finally {
            this.a.clear();
        }
    }

    protected void e(byte[] bArr, int i) {
        throw null;
    }

    @Override // defpackage.lsr
    public final void f(byte[] bArr, int i) {
        hgz.al(0, i, bArr.length);
        e(bArr, i);
    }

    @Override // defpackage.lsr
    public final void g(byte[] bArr) {
        hgz.at(bArr);
        e(bArr, bArr.length);
    }
}
