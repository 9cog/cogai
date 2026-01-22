package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lsu  reason: default package */
/* loaded from: classes.dex */
public abstract class lsu extends lsr {
    private final ByteBuffer a;

    /* JADX INFO: Access modifiers changed from: protected */
    public lsu() {
        hgz.aa(true);
        this.a = ByteBuffer.allocate(23).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void k() {
        this.a.flip();
        while (this.a.remaining() >= 16) {
            e(this.a);
        }
        this.a.compact();
    }

    private final void l() {
        if (this.a.remaining() < 8) {
            k();
        }
    }

    @Override // defpackage.ltb
    public final void b(byte b) {
        this.a.put(b);
        l();
    }

    @Override // defpackage.lsr
    public final void c(char c) {
        this.a.putChar(c);
        l();
    }

    protected abstract lsz d();

    protected abstract void e(ByteBuffer byteBuffer);

    @Override // defpackage.lsr
    public final void f(byte[] bArr, int i) {
        ByteBuffer order = ByteBuffer.wrap(bArr, 0, i).order(ByteOrder.LITTLE_ENDIAN);
        if (order.remaining() <= this.a.remaining()) {
            this.a.put(order);
            l();
            return;
        }
        int position = 16 - this.a.position();
        for (int i2 = 0; i2 < position; i2++) {
            this.a.put(order.get());
        }
        k();
        while (order.remaining() >= 16) {
            e(order);
        }
        this.a.put(order);
    }

    protected void j(ByteBuffer byteBuffer) {
        throw null;
    }

    @Override // defpackage.ltb
    public final lsz n() {
        k();
        this.a.flip();
        if (this.a.remaining() > 0) {
            j(this.a);
            ByteBuffer byteBuffer = this.a;
            byteBuffer.position(byteBuffer.limit());
        }
        return d();
    }
}
