package defpackage;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: nty  reason: default package */
/* loaded from: classes.dex */
final class nty extends OutputStream {
    public final List a = new ArrayList();
    private nza b;

    @Override // java.io.OutputStream
    public final void write(int i) {
        byte b = (byte) i;
        nza nzaVar = this.b;
        if (nzaVar == null || nzaVar.b <= 0) {
            write(new byte[]{b}, 0, 1);
            return;
        }
        nzaVar.a.I(b);
        nzaVar.b--;
        nzaVar.c++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        if (this.b == null) {
            nza e = obr.e(i2);
            this.b = e;
            this.a.add(e);
        }
        while (i2 > 0) {
            int min = Math.min(i2, this.b.b);
            if (min == 0) {
                int i3 = this.b.c;
                nza e2 = obr.e(Math.max(i2, i3 + i3));
                this.b = e2;
                this.a.add(e2);
            } else {
                this.b.a(bArr, i, min);
                i += min;
                i2 -= min;
            }
        }
    }
}
