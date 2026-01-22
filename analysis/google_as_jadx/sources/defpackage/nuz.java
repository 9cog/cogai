package defpackage;

import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
/* compiled from: PG */
/* renamed from: nuz  reason: default package */
/* loaded from: classes.dex */
final class nuz extends nny {
    int a;
    final int b;
    final byte[] c;
    int d = -1;

    public nuz(byte[] bArr, int i, int i2) {
        boolean z;
        boolean z2;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.ab(z, "offset must be >= 0");
        if (i2 >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        hgz.ab(z2, "length must be >= 0");
        int i3 = i2 + i;
        hgz.ab(i3 <= 0, "offset + length exceeds array boundary");
        this.c = bArr;
        this.a = i;
        this.b = i3;
    }

    @Override // defpackage.nny, defpackage.nux
    public final void b() {
        this.d = this.a;
    }

    @Override // defpackage.nny, defpackage.nux
    public final void c() {
        int i = this.d;
        if (i != -1) {
            this.a = i;
            return;
        }
        throw new InvalidMarkException();
    }

    @Override // defpackage.nny, defpackage.nux
    public final boolean d() {
        return true;
    }

    @Override // defpackage.nux
    public final int e() {
        a(1);
        int i = this.a;
        this.a = i + 1;
        return this.c[i] & 255;
    }

    @Override // defpackage.nux
    public final int f() {
        return this.b - this.a;
    }

    @Override // defpackage.nux
    public final /* bridge */ /* synthetic */ nux g(int i) {
        a(i);
        int i2 = this.a;
        this.a = i2 + i;
        return new nuz(this.c, i2, i);
    }

    @Override // defpackage.nux
    public final void i(ByteBuffer byteBuffer) {
        a.x(byteBuffer, "dest");
        int remaining = byteBuffer.remaining();
        a(remaining);
        byteBuffer.put(this.c, this.a, remaining);
        this.a += remaining;
    }

    @Override // defpackage.nux
    public final void j(OutputStream outputStream, int i) {
        a(i);
        outputStream.write(this.c, this.a, i);
        this.a += i;
    }

    @Override // defpackage.nux
    public final void k(byte[] bArr, int i, int i2) {
        System.arraycopy(this.c, this.a, bArr, i, i2);
        this.a += i2;
    }

    @Override // defpackage.nux
    public final void l(int i) {
        a(i);
        this.a += i;
    }
}
