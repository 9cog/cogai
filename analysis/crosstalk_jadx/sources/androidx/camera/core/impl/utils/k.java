package androidx.camera.core.impl.utils;

import androidx.camera.core.impl.utils.j;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Map;
/* loaded from: classes.dex */
public final class k extends FilterOutputStream {

    /* renamed from: k  reason: collision with root package name */
    private static final byte[] f2465k = "Exif\u0000\u0000".getBytes(i.f2434e);

    /* renamed from: e  reason: collision with root package name */
    private final j f2466e;

    /* renamed from: f  reason: collision with root package name */
    private final byte[] f2467f;

    /* renamed from: g  reason: collision with root package name */
    private final ByteBuffer f2468g;

    /* renamed from: h  reason: collision with root package name */
    private int f2469h;

    /* renamed from: i  reason: collision with root package name */
    private int f2470i;

    /* renamed from: j  reason: collision with root package name */
    private int f2471j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class a {
        public static boolean a(short s9) {
            return (s9 < -64 || s9 > -49 || s9 == -60 || s9 == -56 || s9 == -52) ? false : true;
        }
    }

    public k(OutputStream outputStream, j jVar) {
        super(new BufferedOutputStream(outputStream, 65536));
        this.f2467f = new byte[1];
        this.f2468g = ByteBuffer.allocate(4);
        this.f2469h = 0;
        this.f2466e = jVar;
    }

    private int a(int i10, byte[] bArr, int i11, int i12) {
        int min = Math.min(i12, i10 - this.f2468g.position());
        this.f2468g.put(bArr, i11, min);
        return min;
    }

    private void b(b bVar) {
        l[] lVarArr;
        l[][] lVarArr2 = j.f2448i;
        int[] iArr = new int[lVarArr2.length];
        int[] iArr2 = new int[lVarArr2.length];
        for (l lVar : j.f2446g) {
            for (int i10 = 0; i10 < j.f2448i.length; i10++) {
                this.f2466e.c(i10).remove(lVar.f2473b);
            }
        }
        if (!this.f2466e.c(1).isEmpty()) {
            this.f2466e.c(0).put(j.f2446g[1].f2473b, i.f(0L, this.f2466e.d()));
        }
        if (!this.f2466e.c(2).isEmpty()) {
            this.f2466e.c(0).put(j.f2446g[2].f2473b, i.f(0L, this.f2466e.d()));
        }
        if (!this.f2466e.c(3).isEmpty()) {
            this.f2466e.c(1).put(j.f2446g[3].f2473b, i.f(0L, this.f2466e.d()));
        }
        for (int i11 = 0; i11 < j.f2448i.length; i11++) {
            int i12 = 0;
            for (Map.Entry<String, i> entry : this.f2466e.c(i11).entrySet()) {
                int j10 = entry.getValue().j();
                if (j10 > 4) {
                    i12 += j10;
                }
            }
            iArr2[i11] = iArr2[i11] + i12;
        }
        int i13 = 8;
        for (int i14 = 0; i14 < j.f2448i.length; i14++) {
            if (!this.f2466e.c(i14).isEmpty()) {
                iArr[i14] = i13;
                i13 += (this.f2466e.c(i14).size() * 12) + 2 + 4 + iArr2[i14];
            }
        }
        int i15 = i13 + 8;
        if (!this.f2466e.c(1).isEmpty()) {
            this.f2466e.c(0).put(j.f2446g[1].f2473b, i.f(iArr[1], this.f2466e.d()));
        }
        if (!this.f2466e.c(2).isEmpty()) {
            this.f2466e.c(0).put(j.f2446g[2].f2473b, i.f(iArr[2], this.f2466e.d()));
        }
        if (!this.f2466e.c(3).isEmpty()) {
            this.f2466e.c(1).put(j.f2446g[3].f2473b, i.f(iArr[3], this.f2466e.d()));
        }
        bVar.i(i15);
        bVar.write(f2465k);
        bVar.g(this.f2466e.d() == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        bVar.a(this.f2466e.d());
        bVar.i(42);
        bVar.h(8L);
        for (int i16 = 0; i16 < j.f2448i.length; i16++) {
            if (!this.f2466e.c(i16).isEmpty()) {
                bVar.i(this.f2466e.c(i16).size());
                int size = iArr[i16] + 2 + (this.f2466e.c(i16).size() * 12) + 4;
                for (Map.Entry<String, i> entry2 : this.f2466e.c(i16).entrySet()) {
                    int i17 = ((l) w0.h.l(j.b.f2457f.get(i16).get(entry2.getKey()), "Tag not supported: " + entry2.getKey() + ". Tag needs to be ported from ExifInterface to ExifData.")).f2472a;
                    i value = entry2.getValue();
                    int j11 = value.j();
                    bVar.i(i17);
                    bVar.i(value.f2438a);
                    bVar.c(value.f2439b);
                    if (j11 > 4) {
                        bVar.h(size);
                        size += j11;
                    } else {
                        bVar.write(value.f2441d);
                        if (j11 < 4) {
                            while (j11 < 4) {
                                bVar.b(0);
                                j11++;
                            }
                        }
                    }
                }
                bVar.h(0L);
                for (Map.Entry<String, i> entry3 : this.f2466e.c(i16).entrySet()) {
                    byte[] bArr = entry3.getValue().f2441d;
                    if (bArr.length > 4) {
                        bVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        bVar.a(ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) {
        byte[] bArr = this.f2467f;
        bArr[0] = (byte) (i10 & 255);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0105, code lost:
        if (r9 <= 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0107, code lost:
        ((java.io.FilterOutputStream) r6).out.write(r7, r8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x010c, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:?, code lost:
        return;
     */
    @Override // java.io.FilterOutputStream, java.io.OutputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void write(byte[] bArr, int i10, int i11) {
        while (true) {
            int i12 = this.f2470i;
            if ((i12 > 0 || this.f2471j > 0 || this.f2469h != 2) && i11 > 0) {
                if (i12 > 0) {
                    int min = Math.min(i11, i12);
                    i11 -= min;
                    this.f2470i -= min;
                    i10 += min;
                }
                int i13 = this.f2471j;
                if (i13 > 0) {
                    int min2 = Math.min(i11, i13);
                    ((FilterOutputStream) this).out.write(bArr, i10, min2);
                    i11 -= min2;
                    this.f2471j -= min2;
                    i10 += min2;
                }
                if (i11 == 0) {
                    return;
                }
                int i14 = this.f2469h;
                if (i14 == 0) {
                    int a10 = a(2, bArr, i10, i11);
                    i10 += a10;
                    i11 -= a10;
                    if (this.f2468g.position() < 2) {
                        return;
                    }
                    this.f2468g.rewind();
                    if (this.f2468g.getShort() != -40) {
                        throw new IOException("Not a valid jpeg image, cannot write exif");
                    }
                    ((FilterOutputStream) this).out.write(this.f2468g.array(), 0, 2);
                    this.f2469h = 1;
                    this.f2468g.rewind();
                    b bVar = new b(((FilterOutputStream) this).out, ByteOrder.BIG_ENDIAN);
                    bVar.g((short) -31);
                    b(bVar);
                } else if (i14 != 1) {
                    continue;
                } else {
                    int a11 = a(4, bArr, i10, i11);
                    i10 += a11;
                    i11 -= a11;
                    if (this.f2468g.position() == 2 && this.f2468g.getShort() == -39) {
                        ((FilterOutputStream) this).out.write(this.f2468g.array(), 0, 2);
                        this.f2468g.rewind();
                    }
                    if (this.f2468g.position() < 4) {
                        return;
                    }
                    this.f2468g.rewind();
                    short s9 = this.f2468g.getShort();
                    if (s9 == -31) {
                        this.f2470i = (this.f2468g.getShort() & 65535) - 2;
                    } else if (a.a(s9)) {
                        ((FilterOutputStream) this).out.write(this.f2468g.array(), 0, 4);
                    } else {
                        ((FilterOutputStream) this).out.write(this.f2468g.array(), 0, 4);
                        this.f2471j = (this.f2468g.getShort() & 65535) - 2;
                        this.f2468g.rewind();
                    }
                    this.f2469h = 2;
                    this.f2468g.rewind();
                }
            }
        }
    }
}
