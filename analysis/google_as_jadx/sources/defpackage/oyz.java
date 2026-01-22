package defpackage;

import java.io.IOException;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
/* compiled from: PG */
/* renamed from: oyz  reason: default package */
/* loaded from: classes.dex */
public final class oyz {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public oyz(oum oumVar, otd otdVar, oui ouiVar, ouz ouzVar) {
        ogo.e(ouiVar, "finder");
        this.c = oumVar;
        this.e = otdVar;
        this.d = ouiVar;
        this.g = ouzVar;
        this.f = ouzVar.c();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ouz, java.lang.Object] */
    public final otr a(boolean z) {
        try {
            otr b = this.g.b(z);
            if (b != null) {
                b.i = this;
            }
            return b;
        } catch (IOException e) {
            d(e);
            throw e;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ouz, java.lang.Object] */
    public final void b() {
        this.g.c().e();
    }

    public final void c() {
        ((oum) this.c).i(this, true, false, null);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [ouz, java.lang.Object] */
    public final void d(IOException iOException) {
        this.a = true;
        ((oui) this.d).b(iOException);
        this.g.c().g((oum) this.c, iOException);
    }

    public final IOException e(boolean z, boolean z2, IOException iOException) {
        if (iOException != null) {
            d(iOException);
        }
        return ((oum) this.c).i(this, z2, z, iOException);
    }

    public oyz() {
        this.c = new oyj();
        ReentrantLock reentrantLock = new ReentrantLock();
        this.d = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        ogo.d(newCondition, "newCondition(...)");
        this.e = newCondition;
        this.f = new oyx(this);
        this.g = new oyy(this);
    }
}
