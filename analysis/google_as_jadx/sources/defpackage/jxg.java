package defpackage;

import java.io.OutputStream;
import java.util.List;
/* compiled from: PG */
/* renamed from: jxg  reason: default package */
/* loaded from: classes.dex */
public final class jxg extends jye {
    public static final /* synthetic */ int a = 0;
    private final List b;

    public jxg(OutputStream outputStream, List list) {
        super(outputStream);
        this.b = list;
        hfc.B(true, "Output was null", new Object[0]);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        for (jza jzaVar : this.b) {
            try {
                jzaVar.close();
            } catch (Throwable unused) {
            }
        }
        super.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) {
        this.out.write(i);
        for (jza jzaVar : this.b) {
            jzaVar.a(1);
        }
    }

    @Override // defpackage.jye, java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) {
        this.out.write(bArr);
        for (jza jzaVar : this.b) {
            jzaVar.a(bArr.length);
        }
    }

    @Override // defpackage.jye, java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        this.out.write(bArr, i, i2);
        for (jza jzaVar : this.b) {
            jzaVar.a(i2);
        }
    }
}
