package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: bbh  reason: default package */
/* loaded from: classes.dex */
public abstract class bbh {
    public bga d;
    private final bbe e;
    final List a = new ArrayList(1);
    public boolean b = false;
    public float c = 0.0f;
    private Object f = null;
    private float g = -1.0f;
    private float h = -1.0f;

    public bbh(List list) {
        bbe bbfVar;
        bbe bbeVar;
        if (list.isEmpty()) {
            bbeVar = new bbd();
        } else {
            if (list.size() == 1) {
                bbfVar = new bbg(list);
            } else {
                bbfVar = new bbf(list);
            }
            bbeVar = bbfVar;
        }
        this.e = bbeVar;
    }

    private final float k() {
        float f = this.g;
        if (f == -1.0f) {
            float b = this.e.b();
            this.g = b;
            return b;
        }
        return f;
    }

    public float a() {
        float f = this.h;
        if (f == -1.0f) {
            float a = this.e.a();
            this.h = a;
            return a;
        }
        return f;
    }

    public final float b() {
        bfy d = d();
        if (d != null && !d.e()) {
            return d.d.getInterpolation(c());
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final float c() {
        if (!this.b) {
            bfy d = d();
            if (!d.e()) {
                return (this.c - d.c()) / (d.b() - d.c());
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final bfy d() {
        bfy c = this.e.c();
        ayz.a();
        return c;
    }

    public Object e() {
        Object f;
        float c = c();
        if (this.d == null && this.e.d(c)) {
            return this.f;
        }
        bfy d = d();
        Interpolator interpolator = d.e;
        if (interpolator != null && d.f != null) {
            f = g(d, c, interpolator.getInterpolation(c), d.f.getInterpolation(c));
        } else {
            f = f(d, b());
        }
        this.f = f;
        return f;
    }

    public abstract Object f(bfy bfyVar, float f);

    protected Object g(bfy bfyVar, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public final void h(bbc bbcVar) {
        this.a.add(bbcVar);
    }

    public void i() {
        for (int i = 0; i < this.a.size(); i++) {
            ((bbc) this.a.get(i)).d();
        }
    }

    public void j(float f) {
        if (!this.e.e()) {
            if (f < k()) {
                f = k();
            } else if (f > a()) {
                f = a();
            }
            if (f != this.c) {
                this.c = f;
                if (this.e.f(f)) {
                    i();
                }
            }
        }
    }
}
