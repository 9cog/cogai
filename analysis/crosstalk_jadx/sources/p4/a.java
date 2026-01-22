package p4;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.j;
import r4.g;
import r4.k;
import r4.n;
/* loaded from: classes.dex */
public class a extends Drawable implements n, j {

    /* renamed from: e  reason: collision with root package name */
    private b f12595e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class b extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        g f12596a;

        /* renamed from: b  reason: collision with root package name */
        boolean f12597b;

        public b(b bVar) {
            this.f12596a = (g) bVar.f12596a.getConstantState().newDrawable();
            this.f12597b = bVar.f12597b;
        }

        public b(g gVar) {
            this.f12596a = gVar;
            this.f12597b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        /* renamed from: a */
        public a newDrawable() {
            return new a(new b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }
    }

    private a(b bVar) {
        this.f12595e = bVar;
    }

    public a(k kVar) {
        this(new b(new g(kVar)));
    }

    @Override // android.graphics.drawable.Drawable
    /* renamed from: a */
    public a mutate() {
        this.f12595e = new b(this.f12595e);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b bVar = this.f12595e;
        if (bVar.f12597b) {
            bVar.f12596a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f12595e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f12595e.f12596a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f12595e.f12596a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        if (this.f12595e.f12596a.setState(iArr)) {
            onStateChange = true;
        }
        boolean c10 = p4.b.c(iArr);
        b bVar = this.f12595e;
        if (bVar.f12597b != c10) {
            bVar.f12597b = c10;
            return true;
        }
        return onStateChange;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f12595e.f12596a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f12595e.f12596a.setColorFilter(colorFilter);
    }

    @Override // r4.n
    public void setShapeAppearanceModel(k kVar) {
        this.f12595e.f12596a.setShapeAppearanceModel(kVar);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        this.f12595e.f12596a.setTint(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f12595e.f12596a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f12595e.f12596a.setTintMode(mode);
    }
}
