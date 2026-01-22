package defpackage;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: nub  reason: default package */
/* loaded from: classes.dex */
public final class nub {
    public final nxr e;
    public boolean f;
    public int g;
    public long i;
    public nza j;
    private final nua k;
    public int a = -1;
    public ngf b = ngd.a;
    public final ntz c = new ntz(this);
    public final ByteBuffer d = ByteBuffer.allocate(5);
    public int h = -1;

    public nub(nua nuaVar, nxr nxrVar) {
        this.k = nuaVar;
        this.e = nxrVar;
    }

    public static int a(InputStream inputStream, OutputStream outputStream) {
        oak oakVar = (oak) inputStream;
        mpk mpkVar = oakVar.a;
        if (mpkVar != null) {
            int serializedSize = mpkVar.getSerializedSize();
            oakVar.a.writeTo(outputStream);
            oakVar.a = null;
            return serializedSize;
        }
        ByteArrayInputStream byteArrayInputStream = oakVar.c;
        if (byteArrayInputStream == null) {
            return 0;
        }
        mnl mnlVar = oam.a;
        a.x(outputStream, "outputStream cannot be null!");
        byte[] bArr = new byte[8192];
        long j = 0;
        while (true) {
            int read = byteArrayInputStream.read(bArr);
            if (read == -1) {
                int i = (int) j;
                oakVar.c = null;
                return i;
            }
            outputStream.write(bArr, 0, read);
            j += read;
        }
    }

    public final void b(boolean z, boolean z2) {
        nza nzaVar = this.j;
        this.j = null;
        this.k.q(nzaVar, z, z2, this.g);
        this.g = 0;
    }

    public final void c(nty ntyVar, boolean z) {
        int i = 0;
        for (nza nzaVar : ntyVar.a) {
            i += nzaVar.c;
        }
        int i2 = this.a;
        if (i2 >= 0 && i > i2) {
            throw new nki(nkf.g.f(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(i), Integer.valueOf(this.a))));
        }
        this.d.clear();
        this.d.put(z ? (byte) 1 : (byte) 0).putInt(i);
        ByteBuffer byteBuffer = this.d;
        nza e = obr.e(5);
        e.a(byteBuffer.array(), 0, byteBuffer.position());
        if (i == 0) {
            this.j = e;
            return;
        }
        this.k.q(e, false, false, this.g - 1);
        this.g = 1;
        List list = ntyVar.a;
        for (int i3 = 0; i3 < list.size() - 1; i3++) {
            this.k.q((nza) list.get(i3), false, false, 0);
        }
        this.j = (nza) list.get(list.size() - 1);
        this.i = i;
    }

    public final void d(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            nza nzaVar = this.j;
            if (nzaVar != null && nzaVar.b == 0) {
                b(false, false);
            }
            if (this.j == null) {
                this.j = obr.e(i2);
            }
            int min = Math.min(i2, this.j.b);
            this.j.a(bArr, i, min);
            i += min;
            i2 -= min;
        }
    }
}
