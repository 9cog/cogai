package defpackage;

import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: bp  reason: default package */
/* loaded from: classes.dex */
public abstract class bp {
    int e;
    int f;
    int g;
    int h;
    public int i;
    boolean j;
    String l;
    int m;
    CharSequence n;
    int o;
    CharSequence p;
    ArrayList q;
    ArrayList r;
    ArrayList t;
    final ArrayList d = new ArrayList();
    boolean k = true;
    boolean s = false;

    public abstract void c();

    public abstract void d();

    public void e(int i, ac acVar, String str, int i2) {
        throw null;
    }

    public abstract void i();

    public abstract void j();

    public void l(ac acVar) {
        throw null;
    }

    public final void m(bo boVar) {
        this.d.add(boVar);
        boVar.d = this.e;
        boVar.e = this.f;
        boVar.f = this.g;
        boVar.g = this.h;
    }

    public final void n(int i, ac acVar) {
        e(i, acVar, null, 1);
    }

    public final void o(int i, ac acVar, String str) {
        e(i, acVar, str, 1);
    }

    public final void p(ac acVar, String str) {
        e(0, acVar, str, 1);
    }

    public final void q(String str) {
        if (this.k) {
            this.j = true;
            this.l = str;
            return;
        }
        throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
    }

    public final void r() {
        if (!this.j) {
            this.k = false;
            return;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    public final void s(int i, ac acVar, String str) {
        if (i != 0) {
            e(i, acVar, str, 2);
            return;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    public final void t() {
        this.s = true;
    }

    public final void u(int i, ac acVar) {
        s(i, acVar, null);
    }
}
