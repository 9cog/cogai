package defpackage;

import android.content.res.AssetFileDescriptor;
import android.util.Log;
import j$.util.Objects;
import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
/* compiled from: PG */
/* renamed from: mju  reason: default package */
/* loaded from: classes.dex */
public final class mju implements Closeable {
    private Closeable a;
    private final Lock c = new ReentrantLock();
    private boolean d = true;
    private boolean b = true;

    public mju(Closeable closeable) {
        this.a = closeable;
    }

    public static mju b(AssetFileDescriptor assetFileDescriptor) {
        return new mju(mig.a(assetFileDescriptor));
    }

    public final mjl a() {
        this.c.lock();
        boolean z = this.b;
        Closeable closeable = this.a;
        final Lock lock = this.c;
        Objects.requireNonNull(lock);
        mjl mjlVar = new mjl(z, closeable, new Runnable() { // from class: mjt
            @Override // java.lang.Runnable
            public final void run() {
                lock.unlock();
            }
        });
        this.b = false;
        return mjlVar;
    }

    public final void c(Closeable closeable) {
        this.c.lock();
        try {
            Closeable closeable2 = this.a;
            boolean z = this.d;
            this.a = closeable;
            this.d = true;
            this.b = true;
            if (z && closeable2 != null) {
                try {
                    closeable2.close();
                } catch (IOException e) {
                    Log.e("StaticModelProvider", "Failed to close the static model: ", e);
                }
            }
        } finally {
            this.c.unlock();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        c(null);
    }
}
