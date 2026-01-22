package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
/* compiled from: PG */
/* renamed from: knr  reason: default package */
/* loaded from: classes.dex */
public final class knr {
    public static final knh a = new kno(0.5f);
    public final knh b;
    final knh c;
    public final knh d;
    public final knh e;
    final knj f;
    final knj g;
    final knj h;
    final knj i;
    public final knj j;
    public final knj k;
    public final knj l;
    public final knj m;

    public knr() {
        this.j = new knp();
        this.k = new knp();
        this.l = new knp();
        this.m = new knp();
        this.b = new kne(0.0f);
        this.c = new kne(0.0f);
        this.d = new kne(0.0f);
        this.e = new kne(0.0f);
        this.f = new knj();
        this.g = new knj();
        this.h = new knj();
        this.i = new knj();
    }

    public static knh a(TypedArray typedArray, int i, knh knhVar) {
        TypedValue peekValue = typedArray.peekValue(i);
        if (peekValue != null) {
            if (peekValue.type == 5) {
                return new kne(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (peekValue.type == 6) {
                return new kno(peekValue.getFraction(1.0f, 1.0f));
            }
        }
        return knhVar;
    }

    public static knq b(Context context, int i, int i2, knh knhVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i2);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(knn.b);
        try {
            int i3 = obtainStyledAttributes.getInt(0, 0);
            int i4 = obtainStyledAttributes.getInt(3, i3);
            int i5 = obtainStyledAttributes.getInt(4, i3);
            int i6 = obtainStyledAttributes.getInt(2, i3);
            int i7 = obtainStyledAttributes.getInt(1, i3);
            knh a2 = a(obtainStyledAttributes, 5, knhVar);
            knh a3 = a(obtainStyledAttributes, 8, a2);
            knh a4 = a(obtainStyledAttributes, 9, a2);
            knh a5 = a(obtainStyledAttributes, 7, a2);
            knh a6 = a(obtainStyledAttributes, 6, a2);
            knq knqVar = new knq();
            knqVar.d(knj.h(i4));
            knqVar.a = a3;
            knqVar.e(knj.h(i5));
            knqVar.b = a4;
            knqVar.c(knj.h(i6));
            knqVar.c = a5;
            knqVar.b(knj.h(i7));
            knqVar.d = a6;
            return knqVar;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static knq c(Context context, AttributeSet attributeSet, int i, int i2) {
        return d(context, attributeSet, i, i2, new kne(0.0f));
    }

    public static knq d(Context context, AttributeSet attributeSet, int i, int i2, knh knhVar) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, knn.a, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return b(context, resourceId, resourceId2, knhVar);
    }

    public final knr e(float f) {
        knq knqVar = new knq(this);
        knqVar.a(f);
        return new knr(knqVar);
    }

    public final boolean f() {
        if ((this.k instanceof knp) && (this.j instanceof knp) && (this.l instanceof knp) && (this.m instanceof knp)) {
            return true;
        }
        return false;
    }

    public final boolean g(RectF rectF) {
        boolean z;
        boolean z2;
        if (this.i.getClass().equals(knj.class) && this.g.getClass().equals(knj.class) && this.f.getClass().equals(knj.class) && this.h.getClass().equals(knj.class)) {
            z = true;
        } else {
            z = false;
        }
        float a2 = this.b.a(rectF);
        if (this.c.a(rectF) == a2 && this.e.a(rectF) == a2 && this.d.a(rectF) == a2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2 && f()) {
            return true;
        }
        return false;
    }

    public final String toString() {
        knh knhVar = this.e;
        knh knhVar2 = this.d;
        knh knhVar3 = this.c;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(knhVar3);
        String valueOf3 = String.valueOf(knhVar2);
        String valueOf4 = String.valueOf(knhVar);
        return "[" + valueOf + ", " + valueOf2 + ", " + valueOf3 + ", " + valueOf4 + "]";
    }

    public knr(knq knqVar) {
        this.j = knqVar.i;
        this.k = knqVar.j;
        this.l = knqVar.k;
        this.m = knqVar.l;
        this.b = knqVar.a;
        this.c = knqVar.b;
        this.d = knqVar.c;
        this.e = knqVar.d;
        this.f = knqVar.e;
        this.g = knqVar.f;
        this.h = knqVar.g;
        this.i = knqVar.h;
    }
}
