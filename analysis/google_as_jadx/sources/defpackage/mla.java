package defpackage;

import android.os.ParcelFileDescriptor;
import java.io.Closeable;
/* compiled from: PG */
/* renamed from: mla  reason: default package */
/* loaded from: classes.dex */
public abstract class mla implements Closeable {
    public abstract ParcelFileDescriptor a();

    public abstract ParcelFileDescriptor b();

    public abstract ParcelFileDescriptor c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        lub lubVar = new lub();
        try {
            lnr listIterator = e().listIterator();
            while (listIterator.hasNext()) {
                lubVar.c((mkz) listIterator.next());
            }
            lubVar.c(a());
            lubVar.c(d());
            lubVar.c(b());
            lubVar.c(c());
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

    public abstract lgq e();
}
