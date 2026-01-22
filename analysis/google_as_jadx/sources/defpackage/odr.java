package defpackage;

import java.util.ConcurrentModificationException;
/* compiled from: PG */
/* renamed from: odr  reason: default package */
/* loaded from: classes.dex */
public class odr {
    public final odt a;
    public int b;
    public int c = -1;
    private int d;

    public odr(odt odtVar) {
        this.a = odtVar;
        this.d = odtVar.f;
        b();
    }

    public final void a() {
        if (this.a.f == this.d) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    public final void b() {
        while (true) {
            int i = this.b;
            odt odtVar = this.a;
            if (i < odtVar.e && odtVar.d[i] < 0) {
                this.b = i + 1;
            } else {
                return;
            }
        }
    }

    public final boolean hasNext() {
        if (this.b < this.a.e) {
            return true;
        }
        return false;
    }

    public final void remove() {
        a();
        if (this.c != -1) {
            this.a.f();
            this.a.g(this.c);
            this.c = -1;
            this.d = this.a.f;
            return;
        }
        throw new IllegalStateException("Call next() before removing element from the iterator.");
    }
}
