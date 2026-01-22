package defpackage;

import android.os.ParcelFileDescriptor;
import java.io.Closeable;
/* compiled from: PG */
/* renamed from: mip  reason: default package */
/* loaded from: classes.dex */
public abstract class mip implements Closeable {
    public abstract ParcelFileDescriptor a();

    public abstract ParcelFileDescriptor b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        lub lubVar = new lub();
        try {
            lubVar.c(b());
            lubVar.c(a());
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
}
