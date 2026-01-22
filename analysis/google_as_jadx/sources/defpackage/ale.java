package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
/* compiled from: PG */
/* renamed from: ale  reason: default package */
/* loaded from: classes.dex */
final class ale extends Drawable.ConstantState {
    int a;
    ald b;
    ColorStateList c;
    PorterDuff.Mode d;
    boolean e;
    Bitmap f;
    ColorStateList g;
    PorterDuff.Mode h;
    int i;
    boolean j;
    boolean k;
    Paint l;

    public ale() {
        this.c = null;
        this.d = alg.a;
        this.b = new ald();
    }

    public final void a(int i, int i2) {
        this.f.eraseColor(0);
        Canvas canvas = new Canvas(this.f);
        ald aldVar = this.b;
        aldVar.a(aldVar.d, ald.a, canvas, i, i2);
    }

    public final boolean b() {
        ald aldVar = this.b;
        if (aldVar.k == null) {
            aldVar.k = Boolean.valueOf(aldVar.d.i());
        }
        return aldVar.k.booleanValue();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new alg(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new alg(this);
    }

    public ale(ale aleVar) {
        this.c = null;
        this.d = alg.a;
        if (aleVar != null) {
            this.a = aleVar.a;
            this.b = new ald(aleVar.b);
            Paint paint = aleVar.b.c;
            if (paint != null) {
                this.b.c = new Paint(paint);
            }
            Paint paint2 = aleVar.b.b;
            if (paint2 != null) {
                this.b.b = new Paint(paint2);
            }
            this.c = aleVar.c;
            this.d = aleVar.d;
            this.e = aleVar.e;
        }
    }
}
