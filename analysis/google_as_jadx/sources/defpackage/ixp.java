package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: ixp  reason: default package */
/* loaded from: classes.dex */
final class ixp implements Callable {
    private final byte[] a;
    private final File b;
    private final ixt c;
    private final ixj d;
    private final int e;
    private final nzn f;

    public ixp(ixt ixtVar, File file, byte[] bArr, nzn nznVar, ixj ixjVar, int i) {
        this.b = file;
        this.a = bArr;
        this.c = ixtVar;
        this.f = nznVar;
        this.d = ixjVar;
        this.e = i;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        File file = this.b;
        if (file != null) {
            ixt ixtVar = this.c;
            nzn nznVar = this.f;
            ixj ixjVar = this.d;
            int i = this.e;
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                return Boolean.valueOf(ixtVar.a(bArr, nznVar, ixjVar, i));
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] bArr2 = this.a;
        if (bArr2 != null) {
            return Boolean.valueOf(this.c.a(bArr2, this.f, this.d, this.e));
        }
        throw new IllegalStateException("audioFile and audioData are both null");
    }
}
