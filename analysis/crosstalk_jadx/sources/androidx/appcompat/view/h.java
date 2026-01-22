package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.a3;
import androidx.core.view.y2;
import androidx.core.view.z2;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public class h {

    /* renamed from: c  reason: collision with root package name */
    private Interpolator f636c;

    /* renamed from: d  reason: collision with root package name */
    z2 f637d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f638e;

    /* renamed from: b  reason: collision with root package name */
    private long f635b = -1;

    /* renamed from: f  reason: collision with root package name */
    private final a3 f639f = new a();

    /* renamed from: a  reason: collision with root package name */
    final ArrayList<y2> f634a = new ArrayList<>();

    /* loaded from: classes.dex */
    class a extends a3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f640a = false;

        /* renamed from: b  reason: collision with root package name */
        private int f641b = 0;

        a() {
        }

        @Override // androidx.core.view.z2
        public void b(View view) {
            int i10 = this.f641b + 1;
            this.f641b = i10;
            if (i10 == h.this.f634a.size()) {
                z2 z2Var = h.this.f637d;
                if (z2Var != null) {
                    z2Var.b(null);
                }
                d();
            }
        }

        @Override // androidx.core.view.a3, androidx.core.view.z2
        public void c(View view) {
            if (this.f640a) {
                return;
            }
            this.f640a = true;
            z2 z2Var = h.this.f637d;
            if (z2Var != null) {
                z2Var.c(null);
            }
        }

        void d() {
            this.f641b = 0;
            this.f640a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f638e) {
            Iterator<y2> it = this.f634a.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
            this.f638e = false;
        }
    }

    void b() {
        this.f638e = false;
    }

    public h c(y2 y2Var) {
        if (!this.f638e) {
            this.f634a.add(y2Var);
        }
        return this;
    }

    public h d(y2 y2Var, y2 y2Var2) {
        this.f634a.add(y2Var);
        y2Var2.j(y2Var.d());
        this.f634a.add(y2Var2);
        return this;
    }

    public h e(long j10) {
        if (!this.f638e) {
            this.f635b = j10;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f638e) {
            this.f636c = interpolator;
        }
        return this;
    }

    public h g(z2 z2Var) {
        if (!this.f638e) {
            this.f637d = z2Var;
        }
        return this;
    }

    public void h() {
        if (this.f638e) {
            return;
        }
        Iterator<y2> it = this.f634a.iterator();
        while (it.hasNext()) {
            y2 next = it.next();
            long j10 = this.f635b;
            if (j10 >= 0) {
                next.f(j10);
            }
            Interpolator interpolator = this.f636c;
            if (interpolator != null) {
                next.g(interpolator);
            }
            if (this.f637d != null) {
                next.h(this.f639f);
            }
            next.l();
        }
        this.f638e = true;
    }
}
