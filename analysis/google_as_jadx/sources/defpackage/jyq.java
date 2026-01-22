package defpackage;

import android.net.Uri;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: jyq  reason: default package */
/* loaded from: classes.dex */
public final class jyq implements jxh {
    private boolean a = false;

    static {
        new AtomicInteger();
    }

    public final void b() {
        this.a = true;
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [jyx, java.lang.Object] */
    @Override // defpackage.jxh
    /* renamed from: c */
    public final File a(mby mbyVar) {
        if (this.a) {
            if (!mbyVar.b()) {
                return mbyVar.e.d((Uri) mbyVar.f);
            }
            throw new jxy("Short circuit would skip transforms.");
        }
        jxx jxxVar = new jxx(new jyr().a(mbyVar));
        try {
            Closeable closeable = jxxVar.a;
            if (closeable instanceof jxq) {
                File b = ((jxq) closeable).b();
                jxxVar.close();
                return b;
            }
            throw new IOException("Not convertible and fallback to pipe is disabled.");
        } catch (Throwable th) {
            try {
                jxxVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
