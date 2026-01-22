package defpackage;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
/* compiled from: PG */
/* renamed from: ip  reason: default package */
/* loaded from: classes.dex */
final class ip {
    public final in a;
    public final mv b;
    public final bdx f;
    private final int h;
    public final List c = new ArrayList();
    public final IdentityHashMap d = new IdentityHashMap();
    public final List e = new ArrayList();
    private io g = new io();

    public ip(in inVar, im imVar) {
        this.a = inVar;
        if (imVar.b) {
            this.b = new mr();
        } else {
            this.b = new mt();
        }
        int i = imVar.c;
        this.h = i;
        if (i == 1) {
            this.f = new bdx(null, null, null);
            return;
        }
        throw new IllegalArgumentException("unknown stable id mode");
    }

    public final io a(int i) {
        io ioVar = this.g;
        if (ioVar.b) {
            ioVar = new io();
        } else {
            ioVar.b = true;
        }
        Iterator it = this.e.iterator();
        int i2 = i;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            jjw jjwVar = (jjw) it.next();
            int i3 = jjwVar.b;
            if (i3 > i2) {
                ioVar.c = jjwVar;
                ioVar.a = i2;
                break;
            }
            i2 -= i3;
        }
        if (ioVar.c != null) {
            return ioVar;
        }
        throw new IllegalArgumentException(a.ak(i, "Cannot find wrapper for "));
    }

    public final void b() {
        int i;
        Iterator it = this.e.iterator();
        while (true) {
            if (it.hasNext()) {
                jjw jjwVar = (jjw) it.next();
                int i2 = ((kp) jjwVar.a).c;
                i = 3;
                if (i2 == 3 || (i2 == 2 && jjwVar.b == 0)) {
                    break;
                }
            } else {
                i = 1;
                break;
            }
        }
        in inVar = this.a;
        if (i != inVar.c) {
            inVar.c = i;
            inVar.a.d();
        }
    }

    public final void c(io ioVar) {
        ioVar.b = false;
        ioVar.c = null;
        ioVar.a = -1;
        this.g = ioVar;
    }

    public final boolean d() {
        if (this.h != 1) {
            return true;
        }
        return false;
    }

    public final int e(jjw jjwVar) {
        jjw jjwVar2;
        Iterator it = this.e.iterator();
        int i = 0;
        while (it.hasNext() && (jjwVar2 = (jjw) it.next()) != jjwVar) {
            i += jjwVar2.b;
        }
        return i;
    }

    public final jjw f(lk lkVar) {
        jjw jjwVar = (jjw) this.d.get(lkVar);
        if (jjwVar != null) {
            return jjwVar;
        }
        throw new IllegalStateException(a.ao(this, lkVar, "Cannot find wrapper for ", ", seems like it is not bound by this adapter: "));
    }

    public final void g(jjw jjwVar, int i, Object obj) {
        this.a.a.g(i + e(jjwVar), obj);
    }
}
