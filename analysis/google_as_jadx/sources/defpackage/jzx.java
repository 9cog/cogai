package defpackage;

import android.net.Uri;
import android.util.Pair;
import com.google.android.libraries.storage.protostore.MappedCounterCacheVersion;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: jzx  reason: default package */
/* loaded from: classes.dex */
public final class jzx implements kat {
    public final man a;
    public final Executor b;
    public final kzi c;
    public final kvd e;
    public final String f;
    public final nzn i;
    private final kax m;
    public final lzt d = new lzt();
    private final lzt j = new lzt();
    public final jzw g = new jzw(this);
    private final AtomicBoolean k = new AtomicBoolean(false);
    public final AtomicReference h = new AtomicReference(null);
    private final AtomicReference l = new AtomicReference(null);

    public jzx(String str, man manVar, kax kaxVar, Executor executor, nzn nznVar, kzi kziVar, hfc hfcVar) {
        this.f = str;
        this.a = mgb.J(manVar);
        this.m = kaxVar;
        this.b = executor;
        this.i = nznVar;
        this.c = kziVar;
        this.e = new kvd(new jzs(this, 0), executor);
    }

    public static man b(final man manVar, final Closeable closeable, Executor executor) {
        return mgb.T(manVar).a(new Callable() { // from class: jzp
            @Override // java.util.concurrent.Callable
            public final Object call() {
                closeable.close();
                return mgb.P(manVar);
            }
        }, executor);
    }

    public static boolean g(IOException iOException) {
        if (!(iOException instanceof jxr) && !(iOException.getCause() instanceof jxr)) {
            return false;
        }
        return true;
    }

    private final void j(Uri uri, IOException iOException) {
        if (this.i.o(uri)) {
            try {
                this.i.m(uri);
            } catch (IOException e) {
                iOException.addSuppressed(e);
            }
        }
        throw iOException;
    }

    @Override // defpackage.kat
    public final lzb a() {
        return new jzs(this, 1);
    }

    public final Object c(Uri uri) {
        try {
            try {
                String str = this.f;
                kwc p = kjt.p("Read " + str, kxa.a);
                try {
                    InputStream inputStream = (InputStream) this.i.j(uri, new jyr());
                    mpk a = this.m.a(inputStream);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    p.close();
                    return a;
                } catch (Throwable th) {
                    try {
                        p.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused) {
                if (this.i.o(uri)) {
                    InputStream inputStream2 = (InputStream) this.i.j(uri, new jyr());
                    mpk a2 = this.m.a(inputStream2);
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    return a2;
                }
                return this.m.a;
            }
        } catch (IOException e) {
            throw hfc.G(this.i, uri, e, this.f);
        }
    }

    public final Object d(Uri uri, MappedCounterCacheVersion mappedCounterCacheVersion) {
        Pair pair = (Pair) this.h.get();
        long a = mappedCounterCacheVersion.a();
        if (pair != null && ((Long) pair.second).longValue() == a) {
            return pair.first;
        }
        nzn nznVar = this.i;
        jyo jyoVar = new jyo(true);
        jyoVar.a = true;
        Closeable closeable = (Closeable) nznVar.j(uri, jyoVar);
        try {
            Object c = c(uri);
            if (this.k.get()) {
                this.l.set(c);
            }
            if (closeable != null) {
                this.h.set(Pair.create(c, Long.valueOf(a)));
            }
            if (closeable != null) {
                closeable.close();
            }
            return c;
        } catch (Throwable th) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // defpackage.kat
    public final String e() {
        return this.f;
    }

    public final void f(Uri uri, Object obj, MappedCounterCacheVersion mappedCounterCacheVersion) {
        Uri y = hfc.y(uri, ".tmp");
        try {
            nfq nfqVar = new nfq(null, null);
            try {
                nzn nznVar = this.i;
                jyw jywVar = new jyw();
                jywVar.a = new nfq[]{nfqVar};
                OutputStream outputStream = (OutputStream) nznVar.j(y, jywVar);
                ((mpk) obj).writeTo(outputStream);
                nfqVar.j();
                if (outputStream != null) {
                    outputStream.close();
                }
            } catch (IOException e) {
                throw hfc.G(this.i, uri, e, this.f);
            }
        } catch (IOException e2) {
            j(y, e2);
        }
        long nativeIncrementCounter = MappedCounterCacheVersion.nativeIncrementCounter(mappedCounterCacheVersion.a);
        Uri y2 = hfc.y(uri, ".tmp");
        try {
            this.i.n(y2, uri);
        } catch (IOException e3) {
            j(y2, e3);
        }
        if (this.k.get()) {
            this.l.set(obj);
        }
        this.h.set(Pair.create(obj, Long.valueOf(nativeIncrementCounter)));
    }

    @Override // defpackage.kat
    public final man h() {
        try {
            final MappedCounterCacheVersion mappedCounterCacheVersion = (MappedCounterCacheVersion) mgb.P(this.e.c());
            Pair pair = (Pair) this.h.get();
            if (pair != null && ((Long) pair.second).longValue() == mappedCounterCacheVersion.a()) {
                return mgb.I(pair.first);
            }
            return this.j.a(kwy.b(new lzb() { // from class: jzo
                @Override // defpackage.lzb
                public final man a() {
                    final jzx jzxVar = jzx.this;
                    final Uri uri = (Uri) mgb.P(jzxVar.a);
                    final MappedCounterCacheVersion mappedCounterCacheVersion2 = mappedCounterCacheVersion;
                    try {
                        return mgb.I(jzxVar.d(uri, mappedCounterCacheVersion2));
                    } catch (IOException e) {
                        if (!jzxVar.c.e()) {
                            return mgb.H(e);
                        }
                        if (jzx.g(e)) {
                            return mgb.H(e);
                        }
                        return lys.h(jzxVar.d.a(kwy.b(new jzr(jzxVar, uri, (bdy) jzxVar.c.b(), 0)), jzxVar.b), kwy.c(new lzc() { // from class: jzn
                            @Override // defpackage.lzc
                            public final man a(Object obj) {
                                Void r2 = (Void) obj;
                                return mgb.I(jzx.this.d(uri, mappedCounterCacheVersion2));
                            }
                        }), jzxVar.b);
                    }
                }
            }), this.b);
        } catch (ExecutionException e) {
            return mgb.H(e);
        }
    }

    @Override // defpackage.kat
    public final man i(lzc lzcVar, Executor executor) {
        return this.d.a(kwy.b(new jzr(this, lzcVar, executor, 1)), this.b);
    }
}
