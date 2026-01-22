package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: ce  reason: default package */
/* loaded from: classes.dex */
public class ce {
    public cd a;
    public cc b;
    public final ac c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public final List i;
    private final List j;
    private final List k;

    public ce(cd cdVar, cc ccVar, ac acVar) {
        ogo.e(cdVar, "finalState");
        ogo.e(ccVar, "lifecycleImpact");
        ogo.e(acVar, "fragment");
        this.a = cdVar;
        this.b = ccVar;
        this.c = acVar;
        this.j = new ArrayList();
        this.h = true;
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        this.i = arrayList;
    }

    public void a() {
        this.g = false;
        if (!this.e) {
            if (bd.V(2)) {
                toString();
            }
            this.e = true;
            for (Runnable runnable : this.j) {
                runnable.run();
            }
        }
    }

    public void b() {
        this.g = true;
    }

    public final void c(Runnable runnable) {
        this.j.add(runnable);
    }

    public final void d(ca caVar) {
        this.k.add(caVar);
    }

    public final void e(ViewGroup viewGroup) {
        ogo.e(viewGroup, "container");
        this.g = false;
        if (!this.d) {
            this.d = true;
            if (this.k.isEmpty()) {
                a();
                return;
            }
            for (ca caVar : obr.as(this.i)) {
                ogo.e(viewGroup, "container");
                if (!caVar.c) {
                    caVar.a(viewGroup);
                }
                caVar.c = true;
            }
        }
    }

    public final void f(ca caVar) {
        if (this.k.remove(caVar) && this.k.isEmpty()) {
            a();
        }
    }

    public final void g(cd cdVar, cc ccVar) {
        ogo.e(cdVar, "finalState");
        ogo.e(ccVar, "lifecycleImpact");
        int ordinal = ccVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    if (bd.V(2)) {
                        Objects.toString(this.c);
                        Objects.toString(this.a);
                        Objects.toString(this.b);
                    }
                    this.a = cd.REMOVED;
                    this.b = cc.REMOVING;
                    this.h = true;
                }
            } else if (this.a == cd.REMOVED) {
                if (bd.V(2)) {
                    Objects.toString(this.c);
                    Objects.toString(this.b);
                }
                this.a = cd.VISIBLE;
                this.b = cc.ADDING;
                this.h = true;
            }
        } else if (this.a != cd.REMOVED) {
            if (bd.V(2)) {
                Objects.toString(this.c);
                Objects.toString(this.a);
                Objects.toString(cdVar);
            }
            this.a = cdVar;
        }
    }

    public final void h() {
        this.h = false;
    }

    public final String toString() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return "Operation {" + hexString + "} {finalState = " + this.a + " lifecycleImpact = " + this.b + " fragment = " + this.c + '}';
    }
}
