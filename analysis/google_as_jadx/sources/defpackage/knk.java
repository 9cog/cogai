package defpackage;

import android.content.res.ColorStateList;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
/* compiled from: PG */
/* renamed from: knk  reason: default package */
/* loaded from: classes.dex */
public final class knk extends Drawable.ConstantState {
    public knr a;
    public kju b;
    ColorFilter c;
    public ColorStateList d;
    ColorStateList e;
    ColorStateList f;
    ColorStateList g;
    PorterDuff.Mode h;
    Rect i;
    float j;
    public float k;
    float l;
    int m;
    public float n;
    float o;
    float p;
    int q;
    int r;
    int s;
    int t;
    boolean u;
    Paint.Style v;
    nls w;

    public knk(knk knkVar) {
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = PorterDuff.Mode.SRC_IN;
        this.i = null;
        this.j = 1.0f;
        this.k = 1.0f;
        this.m = 255;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0.0f;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = false;
        this.v = Paint.Style.FILL_AND_STROKE;
        this.a = knkVar.a;
        this.w = knkVar.w;
        this.b = knkVar.b;
        this.l = knkVar.l;
        this.c = knkVar.c;
        this.d = knkVar.d;
        this.e = knkVar.e;
        this.h = knkVar.h;
        this.g = knkVar.g;
        this.m = knkVar.m;
        this.j = knkVar.j;
        this.s = knkVar.s;
        int i = knkVar.q;
        this.q = 0;
        boolean z = knkVar.u;
        this.u = false;
        this.k = knkVar.k;
        this.n = knkVar.n;
        this.o = knkVar.o;
        float f = knkVar.p;
        this.p = 0.0f;
        this.r = knkVar.r;
        int i2 = knkVar.t;
        this.t = 0;
        ColorStateList colorStateList = knkVar.f;
        this.f = null;
        this.v = knkVar.v;
        Rect rect = knkVar.i;
        if (rect != null) {
            this.i = new Rect(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        knm knmVar = new knm(this);
        knmVar.e = true;
        knmVar.f = true;
        return knmVar;
    }

    public knk(knr knrVar) {
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = PorterDuff.Mode.SRC_IN;
        this.i = null;
        this.j = 1.0f;
        this.k = 1.0f;
        this.m = 255;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0.0f;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = false;
        this.v = Paint.Style.FILL_AND_STROKE;
        this.a = knrVar;
        this.b = null;
    }
}
