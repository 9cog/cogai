package defpackage;

import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: kal  reason: default package */
/* loaded from: classes.dex */
public final class kal implements kat {
    public final man a;
    public final Executor b;
    public final kzi c;
    public final nzn f;
    private final String g;
    private final kax i;
    public final Object d = new Object();
    private final lzt h = new lzt();
    public man e = null;

    public kal(String str, man manVar, kax kaxVar, Executor executor, nzn nznVar, kzi kziVar) {
        this.g = str;
        this.a = mgb.J(manVar);
        this.i = kaxVar;
        this.b = new mbb(executor);
        this.f = nznVar;
        this.c = kziVar;
    }

    private final man d() {
        man manVar;
        synchronized (this.d) {
            man manVar2 = this.e;
            if (manVar2 != null && manVar2.isDone()) {
                try {
                    mgb.P(this.e);
                } catch (ExecutionException unused) {
                    this.e = null;
                }
            }
            if (this.e == null) {
                this.e = mgb.J(this.h.a(kwy.b(new kag(this, 0)), this.b));
            }
            manVar = this.e;
        }
        return manVar;
    }

    @Override // defpackage.kat
    public final lzb a() {
        return new kag(this, 1);
    }

    public final Object b(Uri uri) {
        try {
            try {
                String str = this.g;
                kwc p = kjt.p("Read " + str, kxa.a);
                try {
                    InputStream inputStream = (InputStream) this.f.j(uri, new jyr());
                    mpk a = this.i.a(inputStream);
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
            } catch (IOException e) {
                throw hfc.G(this.f, uri, e, this.g);
            }
        } catch (FileNotFoundException e2) {
            if (!this.f.o(uri)) {
                return this.i.a;
            }
            throw e2;
        }
    }

    public final void c(Uri uri, Object obj) {
        Uri y = hfc.y(uri, ".tmp");
        try {
            String str = this.g;
            kwc p = kjt.p("Write " + str, kxa.a);
            nfq nfqVar = new nfq(null, null);
            try {
                nzn nznVar = this.f;
                jyw jywVar = new jyw();
                jywVar.a = new nfq[]{nfqVar};
                OutputStream outputStream = (OutputStream) nznVar.j(y, jywVar);
                try {
                    ((mpk) obj).writeTo(outputStream);
                    nfqVar.j();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    p.close();
                    this.f.n(y, uri);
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
            } catch (IOException e) {
                throw hfc.G(this.f, uri, e, this.g);
            }
        } catch (IOException e2) {
            if (this.f.o(y)) {
                try {
                    this.f.m(y);
                } catch (IOException e3) {
                    e2.addSuppressed(e3);
                }
            }
            throw e2;
        }
    }

    @Override // defpackage.kat
    public final String e() {
        return this.g;
    }

    @Override // defpackage.kat
    public final man h() {
        return d();
    }

    @Override // defpackage.kat
    public final man i(final lzc lzcVar, final Executor executor) {
        final man d = d();
        return this.h.a(kwy.b(new lzb() { // from class: kah
            @Override // defpackage.lzb
            public final man a() {
                final kal kalVar = kal.this;
                final man h = lys.h(d, new kae(kalVar, 3), lzj.a);
                final man h2 = lys.h(h, lzcVar, executor);
                return lys.h(h2, kwy.c(new lzc() { // from class: kai
                    @Override // defpackage.lzc
                    public final man a(Object obj) {
                        final man manVar = h2;
                        if (mgb.P(h).equals(mgb.P(manVar))) {
                            return mgb.I(obj);
                        }
                        final kal kalVar2 = kal.this;
                        man h3 = lys.h(manVar, kwy.c(new lzc() { // from class: kaf
                            @Override // defpackage.lzc
                            public final man a(Object obj2) {
                                kal kalVar3 = kal.this;
                                kalVar3.c((Uri) mgb.P(kalVar3.a), obj2);
                                man manVar2 = manVar;
                                synchronized (kalVar3.d) {
                                    kalVar3.e = manVar2;
                                }
                                return mgb.I(obj2);
                            }
                        }), kalVar2.b);
                        synchronized (kalVar2.d) {
                        }
                        return h3;
                    }
                }), lzj.a);
            }
        }), lzj.a);
    }
}
