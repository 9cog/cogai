package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: nob  reason: default package */
/* loaded from: classes.dex */
public abstract class nob implements nxs {
    @Override // defpackage.nxs
    public final void d() {
        nub s;
        nza nzaVar;
        if (!s().f && (nzaVar = (s = s()).j) != null && nzaVar.c > 0) {
            s.b(false, true);
        }
    }

    @Override // defpackage.nxs
    public final void f() {
        noa p = p();
        ntx ntxVar = p.c;
        ntxVar.a = p;
        p.p = ntxVar;
    }

    @Override // defpackage.nxs
    public final void g(int i) {
        noa p = p();
        ntx ntxVar = p.p;
        int i2 = obq.a;
        nnz nnzVar = new nnz(p, i);
        synchronized (((nrk) p).v) {
            nnzVar.run();
        }
    }

    @Override // defpackage.nxs
    public final void h(ngf ngfVar) {
        s().b = ngfVar;
    }

    @Override // defpackage.nxs
    public final void n(InputStream inputStream) {
        int a;
        try {
            if (!s().f) {
                nub s = s();
                if (!s.f) {
                    s.g++;
                    s.h++;
                    s.i = 0L;
                    nxr.e(s.e);
                    ngf ngfVar = s.b;
                    nge ngeVar = ngd.a;
                    try {
                        try {
                            int available = inputStream.available();
                            if (available != 0 && ngfVar != ngeVar) {
                                nty ntyVar = new nty();
                                try {
                                    a = nub.a(inputStream, ntyVar);
                                    ntyVar.close();
                                    int i = s.a;
                                    if (i >= 0 && a > i) {
                                        throw new nki(nkf.g.f(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(a), Integer.valueOf(s.a))));
                                    }
                                    s.c(ntyVar, true);
                                } catch (Throwable th) {
                                    ntyVar.close();
                                    throw th;
                                }
                            } else if (available != -1) {
                                s.i = available;
                                int i2 = s.a;
                                if (i2 >= 0 && available > i2) {
                                    throw new nki(nkf.g.f(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(available), Integer.valueOf(s.a))));
                                }
                                s.d.clear();
                                s.d.put((byte) 0).putInt(available);
                                if (s.j == null) {
                                    s.j = obr.e(s.d.position() + available);
                                }
                                s.d(s.d.array(), 0, s.d.position());
                                a = nub.a(inputStream, s.c);
                            } else {
                                nty ntyVar2 = new nty();
                                a = nub.a(inputStream, ntyVar2);
                                s.c(ntyVar2, false);
                            }
                            if (available != -1 && a != available) {
                                throw new nki(nkf.j.f(String.format("Message length inaccurate %s != %s", Integer.valueOf(a), Integer.valueOf(available))));
                            }
                            nxr.e(s.e);
                            s.e.a(s.i);
                            nxr.e(s.e);
                        } catch (nki e) {
                            throw e;
                        }
                    } catch (IOException e2) {
                        throw new nki(nkf.j.f("Failed to frame message").e(e2));
                    } catch (RuntimeException e3) {
                        throw new nki(nkf.j.f("Failed to frame message").e(e3));
                    }
                } else {
                    throw new IllegalStateException("Framer already closed");
                }
            }
        } finally {
            nrh.g(inputStream);
        }
    }

    @Override // defpackage.nxs
    public boolean o() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract noa p();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract nub s();
}
