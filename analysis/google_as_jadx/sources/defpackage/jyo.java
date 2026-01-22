package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import j$.nio.channels.DesugarChannels;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Semaphore;
/* compiled from: PG */
/* renamed from: jyo  reason: default package */
/* loaded from: classes.dex */
public final class jyo implements jxh {
    public boolean a;
    private final boolean b;

    public jyo(boolean z) {
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v15, types: [jyx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v5, types: [jyx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14, types: [jyx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v18, types: [jyx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [jyx, java.lang.Object] */
    @Override // defpackage.jxh
    public final /* bridge */ /* synthetic */ Object a(mby mbyVar) {
        jxt jxtVar;
        Closeable h;
        FileChannel convertMaybeLegacyFileChannelFromLibrary;
        kzi a;
        jxt jxtVar2;
        FileLock tryLock;
        Uri build = ((Uri) mbyVar.b).buildUpon().path(String.valueOf(((Uri) mbyVar.f).getPath()).concat(".lock")).fragment("").build();
        Closeable closeable = null;
        if (this.a) {
            Semaphore b = mbyVar.e.r().b(build.toString());
            if (true != b.tryAcquire()) {
                b = null;
            }
            jxu jxuVar = new jxu(b);
            try {
                if (jxuVar.a != null) {
                    jxtVar = new jxt(jxuVar.a(), 0);
                    jxuVar.close();
                } else {
                    jxuVar.close();
                    jxtVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            Semaphore b2 = mbyVar.e.r().b(build.toString());
            try {
                b2.acquire();
                jxu jxuVar2 = new jxu(b2);
                try {
                    jxtVar = new jxt(jxuVar2.a(), 0);
                    jxuVar2.close();
                } finally {
                    try {
                        jxuVar2.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            } catch (InterruptedException e) {
                throw new InterruptedIOException("semaphore not acquired: ".concat(e.toString()));
            }
        }
        jxx jxxVar = new jxx(jxtVar);
        try {
            if (jxxVar.a != null) {
                if (this.b) {
                    h = (Closeable) ((nzn) mbyVar.c).j(build, new jyp());
                } else {
                    h = mbyVar.e.h(build);
                }
                jxx jxxVar2 = new jxx(h);
                Closeable closeable2 = jxxVar2.a;
                if (closeable2 instanceof jxp) {
                    convertMaybeLegacyFileChannelFromLibrary = ((jxp) closeable2).a();
                } else if (closeable2 instanceof RandomAccessFile) {
                    convertMaybeLegacyFileChannelFromLibrary = DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(((RandomAccessFile) closeable2).getChannel());
                } else {
                    throw new IOException("Lock stream not convertible to FileChannel");
                }
                FileChannel fileChannel = convertMaybeLegacyFileChannelFromLibrary;
                if (this.a) {
                    mbyVar.e.r();
                    try {
                        tryLock = fileChannel.tryLock(0L, Long.MAX_VALUE, this.b);
                    } catch (IOException unused) {
                    }
                    if (tryLock != null) {
                        jxtVar2 = new jxt(tryLock, 1);
                    } else {
                        jxtVar2 = 0;
                    }
                } else {
                    mbyVar.e.r();
                    boolean z = this.b;
                    kzi a2 = jxv.a(fileChannel, z);
                    if (a2.e()) {
                        jxtVar2 = a2.b();
                    } else {
                        jxv.a.longValue();
                        jxv.b.longValue();
                        hgz.aa(true);
                        hgz.aa(true);
                        jyc jycVar = new jyc();
                        do {
                            SystemClock.sleep(jycVar.next().longValue());
                            a = jxv.a(fileChannel, z);
                        } while (!a.e());
                        jxtVar2 = a.b();
                    }
                }
                jxx jxxVar3 = new jxx(jxtVar2);
                if (jxxVar3.a == null) {
                    jxxVar3.close();
                } else {
                    final Closeable a3 = jxxVar.a();
                    final Closeable a4 = jxxVar2.a();
                    final Closeable a5 = jxxVar3.a();
                    closeable = new Closeable() { // from class: jyn
                        @Override // java.io.Closeable, java.lang.AutoCloseable
                        public final void close() {
                            Closeable closeable3 = a3;
                            Closeable closeable4 = a4;
                            Closeable closeable5 = a5;
                            if (closeable5 != null) {
                                try {
                                    closeable5.close();
                                }
                            }
                            if (closeable4 != null) {
                                closeable4.close();
                            }
                            if (closeable3 != null) {
                                closeable3.close();
                            }
                        }
                    };
                    jxxVar3.close();
                }
                jxxVar2.close();
            }
            jxxVar.close();
            return closeable;
        } catch (Throwable th3) {
            try {
                jxxVar.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }
}
