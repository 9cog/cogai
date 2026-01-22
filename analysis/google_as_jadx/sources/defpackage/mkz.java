package defpackage;

import android.os.ParcelFileDescriptor;
import java.io.Closeable;
/* compiled from: PG */
/* renamed from: mkz  reason: default package */
/* loaded from: classes.dex */
public abstract class mkz implements Closeable {
    public abstract ParcelFileDescriptor a();

    public abstract ParcelFileDescriptor b();

    public abstract ParcelFileDescriptor c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        lub lubVar = new lub();
        try {
            lubVar.c(c());
            lubVar.c(a());
            lubVar.c(b());
            lubVar.c(d());
            lubVar.close();
        } catch (Throwable th) {
            try {
                lubVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public abstract ParcelFileDescriptor d();

    public abstract String e();
}
