package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
/* compiled from: PG */
/* renamed from: jyg  reason: default package */
/* loaded from: classes.dex */
final class jyg implements iyk {
    private final Uri a;
    private final nzn b;

    public jyg(nzn nznVar, Uri uri) {
        this.b = nznVar;
        this.a = uri;
    }

    @Override // defpackage.iyk
    public final long a() {
        return this.b.h(this.a);
    }

    @Override // defpackage.iyk
    public final void b(InputStream inputStream, long j, long j2) {
        jxh jywVar;
        long h = this.b.h(this.a);
        if (j <= h) {
            if (j > 0) {
                jywVar = new jyl();
            } else {
                jywVar = new jyw();
            }
            OutputStream outputStream = (OutputStream) this.b.j(this.a, jywVar);
            try {
                ltz.a(inputStream, outputStream);
                if (outputStream != null) {
                    outputStream.close();
                    return;
                }
                return;
            } catch (Throwable th) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        throw new IOException(String.format("Invalid resumed download; offsetBytes exceeds the existing data size: %d, %d", Long.valueOf(j), Long.valueOf(h)));
    }
}
