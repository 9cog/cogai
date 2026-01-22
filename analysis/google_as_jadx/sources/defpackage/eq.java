package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: eq  reason: default package */
/* loaded from: classes.dex */
public final class eq {
    wz b;
    public boolean c;
    private Interpolator e;
    private long d = -1;
    private final xa f = new ep(this);
    public final ArrayList a = new ArrayList();

    public final void a() {
        if (!this.c) {
            return;
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((bdx) arrayList.get(i)).v();
        }
        this.c = false;
    }

    public final void b() {
        View view;
        if (this.c) {
            return;
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            bdx bdxVar = (bdx) arrayList.get(i);
            long j = this.d;
            if (j >= 0) {
                bdxVar.x(j);
            }
            Interpolator interpolator = this.e;
            if (interpolator != null && (view = (View) ((WeakReference) bdxVar.a).get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.b != null) {
                bdxVar.y(this.f);
            }
            View view2 = (View) ((WeakReference) bdxVar.a).get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.c = true;
    }

    public final void c() {
        if (!this.c) {
            this.d = 250L;
        }
    }

    public final void d(Interpolator interpolator) {
        if (!this.c) {
            this.e = interpolator;
        }
    }

    public final void e(wz wzVar) {
        if (!this.c) {
            this.b = wzVar;
        }
    }

    public final void f(bdx bdxVar) {
        if (!this.c) {
            this.a.add(bdxVar);
        }
    }
}
