package defpackage;

import android.database.Observable;
/* compiled from: PG */
/* renamed from: kq  reason: default package */
/* loaded from: classes.dex */
public final class kq extends Observable {
    public final void a() {
        int size = this.mObservers.size();
        while (true) {
            size--;
            if (size >= 0) {
                ((kr) this.mObservers.get(size)).F();
            } else {
                return;
            }
        }
    }

    public final void b(int i, int i2) {
        int size = this.mObservers.size();
        while (true) {
            size--;
            if (size >= 0) {
                ((kr) this.mObservers.get(size)).G(i, i2);
            } else {
                return;
            }
        }
    }

    public final void c(int i, int i2) {
        int size = this.mObservers.size();
        while (true) {
            size--;
            if (size >= 0) {
                ((kr) this.mObservers.get(size)).H(i, i2);
            } else {
                return;
            }
        }
    }

    public final void d() {
        int size = this.mObservers.size();
        while (true) {
            size--;
            if (size >= 0) {
                ((kr) this.mObservers.get(size)).I();
            } else {
                return;
            }
        }
    }

    public final boolean e() {
        if (!this.mObservers.isEmpty()) {
            return true;
        }
        return false;
    }

    public final void f(int i) {
        g(i, null);
    }

    public final void g(int i, Object obj) {
        int size = this.mObservers.size();
        while (true) {
            size--;
            if (size >= 0) {
                ((kr) this.mObservers.get(size)).K(i, obj);
            } else {
                return;
            }
        }
    }
}
