package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: ipt  reason: default package */
/* loaded from: classes.dex */
public final class ipt implements ima {
    final /* synthetic */ ipv a;
    private final ipu b;
    private final AtomicBoolean c = new AtomicBoolean(false);

    public ipt(ipv ipvVar, ipu ipuVar) {
        this.a = ipvVar;
        this.b = ipuVar;
        synchronized (ipuVar.b) {
            ipuVar.c++;
        }
    }

    public final File b() {
        return this.b.a;
    }

    @Override // defpackage.ima
    /* renamed from: c */
    public final ipt a() {
        if (!this.c.get()) {
            return new ipt(this.a, this.b);
        }
        throw new IllegalStateException("Can't copy a closed reference.");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.c.getAndSet(true)) {
            return;
        }
        synchronized (this.a.a) {
            synchronized (this.b.b) {
                ipu ipuVar = this.b;
                int i = ipuVar.c - 1;
                ipuVar.c = i;
                if (i < 0) {
                    ((lpe) ((lpe) ilj.a.h()).j("com/google/android/libraries/micore/superpacks/gc/FileRefTable$FileRefImpl", "close", 110, "FileRefTable.java")).v("File %s was closed more times than it was referenced!", this.b);
                } else if (i == 0) {
                    this.a.a.remove(ipuVar.a);
                    this.a.a(b(), 2);
                }
            }
        }
    }

    public final void finalize() {
        super.finalize();
        if (!this.c.get()) {
            ((lpe) ((lpe) ilj.a.h()).j("com/google/android/libraries/micore/superpacks/gc/FileRefTable$FileRefImpl", "finalize", 126, "FileRefTable.java")).v("File ref is being finalized but wasn't closed, file: %s", this.b);
        }
    }

    public final String toString() {
        String str;
        String str2;
        synchronized (this.b.b) {
            String name = this.b.a.getName();
            int i = this.b.c;
            if (this.c.get()) {
                str = "x)";
            } else {
                str = ")";
            }
            str2 = name + "(" + i + str;
        }
        return str2;
    }
}
