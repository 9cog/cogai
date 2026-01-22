package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import com.google.android.material.button.MaterialButton;
/* compiled from: PG */
/* renamed from: kjd  reason: default package */
/* loaded from: classes.dex */
public final class kjd {
    public final MaterialButton a;
    public knr b;
    public zk c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public PorterDuff.Mode j;
    public ColorStateList k;
    public ColorStateList l;
    public ColorStateList m;
    public Drawable n;
    public boolean q;
    public LayerDrawable s;
    public int t;
    public nls u;
    public boolean o = false;
    public boolean p = false;
    public boolean r = true;

    public kjd(MaterialButton materialButton, knr knrVar) {
        this.a = materialButton;
        this.b = knrVar;
    }

    private final knm e(boolean z) {
        LayerDrawable layerDrawable = this.s;
        if (layerDrawable != null && layerDrawable.getNumberOfLayers() > 0) {
            return (knm) ((LayerDrawable) ((InsetDrawable) this.s.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
        }
        return null;
    }

    public final knm a() {
        return e(false);
    }

    public final void b() {
        this.o = true;
        this.a.d(this.k);
        this.a.e(this.j);
    }

    public final void c(knr knrVar) {
        this.b = knrVar;
        this.u = null;
        d();
    }

    public final void d() {
        knm a = a();
        if (a != null) {
            nls nlsVar = this.u;
            if (nlsVar != null) {
                a.u(nlsVar);
            } else {
                a.c(this.b);
            }
            zk zkVar = this.c;
            if (zkVar != null) {
                a.k(zkVar);
            }
        }
        knm e = e(true);
        if (e != null) {
            nls nlsVar2 = this.u;
            if (nlsVar2 != null) {
                e.u(nlsVar2);
            } else {
                e.c(this.b);
            }
            zk zkVar2 = this.c;
            if (zkVar2 != null) {
                e.k(zkVar2);
            }
        }
        LayerDrawable layerDrawable = this.s;
        koa koaVar = null;
        if (layerDrawable != null && layerDrawable.getNumberOfLayers() > 1) {
            koaVar = this.s.getNumberOfLayers() > 2 ? (koa) this.s.getDrawable(2) : (koa) this.s.getDrawable(1);
        }
        if (koaVar != null) {
            koaVar.c(this.b);
            if (koaVar instanceof knm) {
                knm knmVar = (knm) koaVar;
                nls nlsVar3 = this.u;
                if (nlsVar3 != null) {
                    knmVar.u(nlsVar3);
                }
                zk zkVar3 = this.c;
                if (zkVar3 != null) {
                    knmVar.k(zkVar3);
                }
            }
        }
    }
}
