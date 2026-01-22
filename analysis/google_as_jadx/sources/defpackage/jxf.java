package defpackage;

import java.io.InputStream;
import java.util.List;
/* compiled from: PG */
/* renamed from: jxf  reason: default package */
/* loaded from: classes.dex */
public final class jxf extends jyd {
    public static final /* synthetic */ int a = 0;
    private final List b;

    public jxf(InputStream inputStream, List list) {
        super(inputStream);
        this.b = list;
        hfc.B(true, "Input was null", new Object[0]);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        for (jyz jyzVar : this.b) {
            try {
                jyzVar.close();
            } catch (Throwable unused) {
            }
        }
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        int read = this.in.read();
        if (read != -1) {
            for (jyz jyzVar : this.b) {
                jyzVar.a();
            }
        }
        return read;
    }

    @Override // defpackage.jyd, java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        int read = this.in.read(bArr);
        if (read != -1) {
            for (jyz jyzVar : this.b) {
                jyzVar.a();
            }
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        int read = this.in.read(bArr, i, i2);
        if (read != -1) {
            for (jyz jyzVar : this.b) {
                jyzVar.a();
            }
        }
        return read;
    }
}
