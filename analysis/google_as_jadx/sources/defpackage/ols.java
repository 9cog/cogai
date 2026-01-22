package defpackage;

import java.util.ArrayList;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: ols  reason: default package */
/* loaded from: classes.dex */
public final class ols implements olh {
    public final oly a;
    private final ojc c;
    public final oiz b = new oiz(false, ojd.a);
    private final ojc d = new ojc(null, ojd.a);

    public ols(oly olyVar, Throwable th) {
        this.a = olyVar;
        this.c = new ojc(th, ojd.a);
    }

    @Override // defpackage.olh
    public final oly bB() {
        return this.a;
    }

    @Override // defpackage.olh
    public final boolean bD() {
        if (d() == null) {
            return true;
        }
        return false;
    }

    public final Object c() {
        return this.d.a;
    }

    public final Throwable d() {
        return (Throwable) this.c.a;
    }

    public final void e(Throwable th) {
        Throwable d = d();
        if (d == null) {
            this.c.c(th);
        } else if (th != d) {
            Object c = c();
            if (c == null) {
                f(th);
            } else if (c instanceof Throwable) {
                if (th != c) {
                    ArrayList arrayList = new ArrayList(4);
                    arrayList.add(c);
                    arrayList.add(th);
                    f(arrayList);
                }
            } else if (c instanceof ArrayList) {
                ((ArrayList) c).add(th);
            } else {
                Objects.toString(c);
                throw new IllegalStateException("State is ".concat(c.toString()));
            }
        }
    }

    public final void f(Object obj) {
        this.d.c(obj);
    }

    public final boolean g() {
        if (d() != null) {
            return true;
        }
        return false;
    }

    public final boolean h() {
        return this.b.b();
    }

    public final String toString() {
        boolean g = g();
        boolean h = h();
        Throwable d = d();
        Object c = c();
        return "Finishing[cancelling=" + g + ", completing=" + h + ", rootCause=" + d + ", exceptions=" + c + ", list=" + this.a + "]";
    }
}
