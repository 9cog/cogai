package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: oxl  reason: default package */
/* loaded from: classes.dex */
public final class oxl {
    public static final byte[] a = {42};
    public static final List b = obr.N("*");
    public static final oxl c = new oxl();
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final CountDownLatch e = new CountDownLatch(1);
    public byte[] f;
    public byte[] g;

    public final List a(String str) {
        List N = ogy.N(str, new char[]{'.'});
        if (ogo.i(obr.aj(N), "")) {
            ogo.e(N, "<this>");
            return obr.aq(N, ogl.i(N.size() - 1, 0));
        }
        return N;
    }

    public final void b() {
        ogw ogwVar;
        ogw ogwVar2;
        InputStream resourceAsStream;
        CountDownLatch countDownLatch;
        boolean z = false;
        while (true) {
            try {
                try {
                    try {
                        ogwVar = new ogw();
                        ogwVar2 = new ogw();
                        resourceAsStream = oxl.class.getResourceAsStream("publicsuffixes.gz");
                        break;
                    } catch (InterruptedIOException unused) {
                        Thread.interrupted();
                        z = true;
                    } catch (IOException e) {
                        oxc.b.l("Failed to read public suffix list", 5, e);
                    }
                } finally {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Throwable th) {
                this.e.countDown();
                throw th;
            }
        }
        if (resourceAsStream == null) {
            countDownLatch = this.e;
        } else {
            ozc ozcVar = new ozc(new oyq(oyt.c(resourceAsStream)));
            ogwVar.a = ozcVar.C(ozcVar.f());
            ogwVar2.a = ozcVar.C(ozcVar.f());
            ogl.B(ozcVar, null);
            synchronized (this) {
                Object obj = ogwVar.a;
                ogo.b(obj);
                this.f = (byte[]) obj;
                Object obj2 = ogwVar2.a;
                ogo.b(obj2);
                this.g = (byte[]) obj2;
            }
            countDownLatch = this.e;
        }
        countDownLatch.countDown();
    }
}
