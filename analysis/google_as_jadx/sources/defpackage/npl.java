package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.util.ArrayDeque;
import java.util.Deque;
/* compiled from: PG */
/* renamed from: npl  reason: default package */
/* loaded from: classes.dex */
public final class npl extends nny {
    private static final npj b = new nph(1);
    private static final npj c = new nph(0);
    private static final npj d = new nph(2);
    private static final npj e = new nph(3);
    private static final npk f = new npi();
    public int a;
    private final Deque g;
    private Deque h;
    private boolean i;

    public npl() {
        new ArrayDeque(2);
        this.g = new ArrayDeque();
    }

    private final int m(npk npkVar, int i, Object obj, int i2) {
        a(i);
        if (!this.g.isEmpty()) {
            p();
        }
        while (i > 0 && !this.g.isEmpty()) {
            nux nuxVar = (nux) this.g.peek();
            int min = Math.min(i, nuxVar.f());
            i2 = npkVar.a(nuxVar, min, obj, i2);
            i -= min;
            this.a -= min;
            p();
        }
        if (i <= 0) {
            return i2;
        }
        throw new AssertionError("Failed executing read operation");
    }

    private final int n(npj npjVar, int i, Object obj, int i2) {
        try {
            return m(npjVar, i, obj, i2);
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    private final void o() {
        if (this.i) {
            this.h.add((nux) this.g.remove());
            nux nuxVar = (nux) this.g.peek();
            if (nuxVar != null) {
                nuxVar.b();
                return;
            }
            return;
        }
        ((nux) this.g.remove()).close();
    }

    private final void p() {
        if (((nux) this.g.peek()).f() == 0) {
            o();
        }
    }

    @Override // defpackage.nny, defpackage.nux
    public final void b() {
        if (this.h == null) {
            this.h = new ArrayDeque(Math.min(this.g.size(), 16));
        }
        while (!this.h.isEmpty()) {
            ((nux) this.h.remove()).close();
        }
        this.i = true;
        nux nuxVar = (nux) this.g.peek();
        if (nuxVar != null) {
            nuxVar.b();
        }
    }

    @Override // defpackage.nny, defpackage.nux
    public final void c() {
        if (this.i) {
            nux nuxVar = (nux) this.g.peek();
            if (nuxVar != null) {
                int f2 = nuxVar.f();
                nuxVar.c();
                this.a += nuxVar.f() - f2;
            }
            while (true) {
                nux nuxVar2 = (nux) this.h.pollLast();
                if (nuxVar2 != null) {
                    nuxVar2.c();
                    this.g.addFirst(nuxVar2);
                    this.a += nuxVar2.f();
                } else {
                    return;
                }
            }
        } else {
            throw new InvalidMarkException();
        }
    }

    @Override // defpackage.nny, defpackage.nux, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        while (!this.g.isEmpty()) {
            ((nux) this.g.remove()).close();
        }
        if (this.h != null) {
            while (!this.h.isEmpty()) {
                ((nux) this.h.remove()).close();
            }
        }
    }

    @Override // defpackage.nny, defpackage.nux
    public final boolean d() {
        for (nux nuxVar : this.g) {
            if (!nuxVar.d()) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.nux
    public final int e() {
        return n(b, 1, null, 0);
    }

    @Override // defpackage.nux
    public final int f() {
        return this.a;
    }

    @Override // defpackage.nux
    public final nux g(int i) {
        nux nuxVar;
        int i2;
        nux nuxVar2;
        if (i <= 0) {
            return nva.a;
        }
        a(i);
        this.a -= i;
        npl nplVar = null;
        npl nplVar2 = null;
        while (true) {
            nux nuxVar3 = (nux) this.g.peek();
            int f2 = nuxVar3.f();
            if (f2 > i) {
                nuxVar2 = nuxVar3.g(i);
                i2 = 0;
            } else {
                if (this.i) {
                    nuxVar = nuxVar3.g(f2);
                    o();
                } else {
                    nuxVar = (nux) this.g.poll();
                }
                nux nuxVar4 = nuxVar;
                i2 = i - f2;
                nuxVar2 = nuxVar4;
            }
            if (nplVar == null) {
                nplVar = nuxVar2;
            } else {
                if (nplVar2 == null) {
                    int i3 = 2;
                    if (i2 != 0) {
                        i3 = Math.min(this.g.size() + 2, 16);
                    }
                    nplVar2 = new npl(i3);
                    nplVar2.h(nplVar);
                    nplVar = nplVar2;
                }
                nplVar2.h(nuxVar2);
            }
            if (i2 <= 0) {
                return nplVar;
            }
            i = i2;
        }
    }

    public final void h(nux nuxVar) {
        boolean z;
        if (this.i && this.g.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!(nuxVar instanceof npl)) {
            this.g.add(nuxVar);
            this.a += nuxVar.f();
        } else {
            npl nplVar = (npl) nuxVar;
            while (!nplVar.g.isEmpty()) {
                this.g.add((nux) nplVar.g.remove());
            }
            this.a += nplVar.a;
            nplVar.a = 0;
            nplVar.close();
        }
        if (z) {
            ((nux) this.g.peek()).b();
        }
    }

    @Override // defpackage.nux
    public final void i(ByteBuffer byteBuffer) {
        n(e, byteBuffer.remaining(), byteBuffer, 0);
    }

    @Override // defpackage.nux
    public final void j(OutputStream outputStream, int i) {
        m(f, i, outputStream, 0);
    }

    @Override // defpackage.nux
    public final void k(byte[] bArr, int i, int i2) {
        n(d, i2, bArr, i);
    }

    @Override // defpackage.nux
    public final void l(int i) {
        n(c, i, null, 0);
    }

    public npl(int i) {
        new ArrayDeque(2);
        this.g = new ArrayDeque(i);
    }
}
