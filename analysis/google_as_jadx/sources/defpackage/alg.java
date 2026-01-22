package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* compiled from: PG */
/* renamed from: alg  reason: default package */
/* loaded from: classes.dex */
public final class alg extends aky {
    static final PorterDuff.Mode a = PorterDuff.Mode.SRC_IN;
    public ale b;
    public boolean d;
    private PorterDuffColorFilter e;
    private ColorFilter f;
    private boolean g;
    private final float[] h;
    private final Matrix i;
    private final Rect j;

    public alg() {
        this.d = true;
        this.h = new float[9];
        this.i = new Matrix();
        this.j = new Rect();
        this.b = new ale();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i, float f) {
        return (i & 16777215) | (((int) (Color.alpha(i) * f)) << 24);
    }

    public static alg b(Resources resources, int i, Resources.Theme theme) {
        alg algVar = new alg();
        ThreadLocal threadLocal = uj.a;
        algVar.c = resources.getDrawable(i, theme);
        return algVar;
    }

    final PorterDuffColorFilter c(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList != null && mode != null) {
            return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.canApplyTheme();
            return false;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.j);
        if (this.j.width() > 0 && this.j.height() > 0) {
            ColorFilter colorFilter = this.f;
            if (colorFilter == null) {
                colorFilter = this.e;
            }
            canvas.getMatrix(this.i);
            this.i.getValues(this.h);
            float abs = Math.abs(this.h[0]);
            float abs2 = Math.abs(this.h[4]);
            float abs3 = Math.abs(this.h[1]);
            float abs4 = Math.abs(this.h[3]);
            if (abs3 != 0.0f || abs4 != 0.0f) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (this.j.width() * abs));
            int min2 = Math.min(2048, (int) (this.j.height() * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                canvas.translate(this.j.left, this.j.top);
                if (isAutoMirrored() && getLayoutDirection() == 1) {
                    canvas.translate(this.j.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                this.j.offsetTo(0, 0);
                ale aleVar = this.b;
                Bitmap bitmap = aleVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != aleVar.f.getHeight()) {
                    aleVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    aleVar.k = true;
                }
                if (!this.d) {
                    this.b.a(min, min2);
                } else {
                    ale aleVar2 = this.b;
                    if (aleVar2.k || aleVar2.g != aleVar2.c || aleVar2.h != aleVar2.d || aleVar2.j != aleVar2.e || aleVar2.i != aleVar2.b.getRootAlpha()) {
                        this.b.a(min, min2);
                        ale aleVar3 = this.b;
                        aleVar3.g = aleVar3.c;
                        aleVar3.h = aleVar3.d;
                        aleVar3.i = aleVar3.b.getRootAlpha();
                        aleVar3.j = aleVar3.e;
                        aleVar3.k = false;
                    }
                }
                ale aleVar4 = this.b;
                Rect rect = this.j;
                if (aleVar4.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (aleVar4.l == null) {
                        aleVar4.l = new Paint();
                        aleVar4.l.setFilterBitmap(true);
                    }
                    aleVar4.l.setAlpha(aleVar4.b.getRootAlpha());
                    aleVar4.l.setColorFilter(colorFilter);
                    paint = aleVar4.l;
                }
                canvas.drawBitmap(aleVar4.f, (Rect) null, rect, paint);
                canvas.restoreToCount(save);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.getAlpha();
        }
        return this.b.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.b.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.getColorFilter();
        }
        return this.f;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        Drawable drawable = this.c;
        if (drawable != null) {
            return new alf(drawable.getConstantState());
        }
        this.b.a = getChangingConfigurations();
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return (int) this.b.b.f;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return (int) this.b.b.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.isAutoMirrored();
        }
        return this.b.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        ale aleVar = this.b;
        if (aleVar != null) {
            if (aleVar.b()) {
                return true;
            }
            ColorStateList colorStateList = this.b.c;
            if (colorStateList != null) {
                if (colorStateList.isStateful()) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.g && super.mutate() == this) {
            this.b = new ale(this.b);
            this.g = true;
        }
        return this;
    }

    @Override // defpackage.aky, android.graphics.drawable.Drawable
    protected final void onBoundsChange(Rect rect) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        ale aleVar = this.b;
        ColorStateList colorStateList = aleVar.c;
        boolean z = false;
        if (colorStateList != null && (mode = aleVar.d) != null) {
            this.e = c(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        if (aleVar.b()) {
            boolean j = aleVar.b.d.j(iArr);
            aleVar.k |= j;
            if (j) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.b.b.getRootAlpha() != i) {
            this.b.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.b.e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.f = colorFilter;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        ale aleVar = this.b;
        if (aleVar.c != colorStateList) {
            aleVar.c = colorStateList;
            this.e = c(colorStateList, aleVar.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        ale aleVar = this.b;
        if (aleVar.d != mode) {
            aleVar.d = mode;
            this.e = c(aleVar.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c3  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        ColorStateList colorStateList;
        int i;
        boolean z;
        int i2;
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        ale aleVar = this.b;
        aleVar.b = new ald();
        TypedArray U = ta.U(resources, theme, attributeSet, akp.a);
        ale aleVar2 = this.b;
        ald aldVar = aleVar2.b;
        aleVar2.d = a.f(ta.S(U, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        boolean z2 = false;
        int i3 = 2;
        int i4 = 1;
        if (ta.Y(xmlPullParser, "tint")) {
            TypedValue typedValue = new TypedValue();
            U.getValue(1, typedValue);
            if (typedValue.type != 2) {
                if (typedValue.type >= 28 && typedValue.type <= 31) {
                    colorStateList = ColorStateList.valueOf(typedValue.data);
                } else {
                    Resources resources2 = U.getResources();
                    int resourceId = U.getResourceId(1, 0);
                    int i5 = uc.a;
                    try {
                        colorStateList = uc.a(resources2, resources2.getXml(resourceId), theme);
                    } catch (Exception e) {
                        Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                    }
                }
                if (colorStateList != null) {
                    aleVar2.c = colorStateList;
                }
                boolean z3 = aleVar2.e;
                if (ta.Y(xmlPullParser, "autoMirrored")) {
                    z3 = U.getBoolean(5, z3);
                }
                aleVar2.e = z3;
                aldVar.g = ta.Q(U, xmlPullParser, "viewportWidth", 7, aldVar.g);
                float Q = ta.Q(U, xmlPullParser, "viewportHeight", 8, aldVar.h);
                aldVar.h = Q;
                if (aldVar.g > 0.0f) {
                    throw new XmlPullParserException(String.valueOf(U.getPositionDescription()).concat("<vector> tag requires viewportWidth > 0"));
                }
                if (Q > 0.0f) {
                    int i6 = 3;
                    aldVar.e = U.getDimension(3, aldVar.e);
                    float dimension = U.getDimension(2, aldVar.f);
                    aldVar.f = dimension;
                    if (aldVar.e <= 0.0f) {
                        throw new XmlPullParserException(String.valueOf(U.getPositionDescription()).concat("<vector> tag requires width > 0"));
                    }
                    if (dimension > 0.0f) {
                        aldVar.setAlpha(ta.Q(U, xmlPullParser, "alpha", 4, aldVar.getAlpha()));
                        String string = U.getString(0);
                        if (string != null) {
                            aldVar.j = string;
                            aldVar.l.put(string, aldVar);
                        }
                        U.recycle();
                        aleVar.a = getChangingConfigurations();
                        aleVar.k = true;
                        ale aleVar3 = this.b;
                        ald aldVar2 = aleVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        arrayDeque.push(aldVar2.d);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z4 = true;
                        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != i6)) {
                            if (eventType == i3) {
                                String name = xmlPullParser.getName();
                                alb albVar = (alb) arrayDeque.peek();
                                if (albVar == null) {
                                    i = depth;
                                    z = z2;
                                } else if ("path".equals(name)) {
                                    ala alaVar = new ala();
                                    TypedArray U2 = ta.U(resources, theme, attributeSet, akp.c);
                                    alaVar.a = null;
                                    if (ta.Y(xmlPullParser, "pathData")) {
                                        String string2 = U2.getString(0);
                                        if (string2 != null) {
                                            alaVar.n = string2;
                                        }
                                        String string3 = U2.getString(2);
                                        if (string3 != null) {
                                            alaVar.m = ta.N(string3);
                                        }
                                        alaVar.d = ta.ac(U2, xmlPullParser, theme, "fillColor", 1);
                                        i = depth;
                                        alaVar.f = ta.Q(U2, xmlPullParser, "fillAlpha", 12, alaVar.f);
                                        int S = ta.S(U2, xmlPullParser, "strokeLineCap", 8, -1);
                                        Paint.Cap cap = alaVar.j;
                                        if (S == 0) {
                                            cap = Paint.Cap.BUTT;
                                        } else if (S == 1) {
                                            cap = Paint.Cap.ROUND;
                                        } else if (S == 2) {
                                            cap = Paint.Cap.SQUARE;
                                        }
                                        alaVar.j = cap;
                                        int S2 = ta.S(U2, xmlPullParser, "strokeLineJoin", 9, -1);
                                        Paint.Join join = alaVar.k;
                                        if (S2 == 0) {
                                            join = Paint.Join.MITER;
                                        } else if (S2 == 1) {
                                            join = Paint.Join.ROUND;
                                        } else if (S2 == 2) {
                                            join = Paint.Join.BEVEL;
                                        }
                                        alaVar.k = join;
                                        alaVar.l = ta.Q(U2, xmlPullParser, "strokeMiterLimit", 10, alaVar.l);
                                        alaVar.b = ta.ac(U2, xmlPullParser, theme, "strokeColor", 3);
                                        alaVar.e = ta.Q(U2, xmlPullParser, "strokeAlpha", 11, alaVar.e);
                                        alaVar.c = ta.Q(U2, xmlPullParser, "strokeWidth", 4, alaVar.c);
                                        alaVar.h = ta.Q(U2, xmlPullParser, "trimPathEnd", 6, alaVar.h);
                                        alaVar.i = ta.Q(U2, xmlPullParser, "trimPathOffset", 7, alaVar.i);
                                        alaVar.g = ta.Q(U2, xmlPullParser, "trimPathStart", 5, alaVar.g);
                                        alaVar.o = ta.S(U2, xmlPullParser, "fillType", 13, alaVar.o);
                                    } else {
                                        i = depth;
                                    }
                                    U2.recycle();
                                    albVar.b.add(alaVar);
                                    if (alaVar.getPathName() != null) {
                                        aldVar2.l.put(alaVar.getPathName(), alaVar);
                                    }
                                    int i7 = aleVar3.a;
                                    i6 = 3;
                                    i2 = 1;
                                    z = false;
                                    z4 = false;
                                } else {
                                    i = depth;
                                    if ("clip-path".equals(name)) {
                                        akz akzVar = new akz();
                                        if (ta.Y(xmlPullParser, "pathData")) {
                                            TypedArray U3 = ta.U(resources, theme, attributeSet, akp.d);
                                            String string4 = U3.getString(0);
                                            if (string4 != null) {
                                                akzVar.n = string4;
                                            }
                                            String string5 = U3.getString(1);
                                            if (string5 != null) {
                                                akzVar.m = ta.N(string5);
                                            }
                                            akzVar.o = ta.S(U3, xmlPullParser, "fillType", 2, 0);
                                            U3.recycle();
                                        }
                                        albVar.b.add(akzVar);
                                        if (akzVar.getPathName() != null) {
                                            aldVar2.l.put(akzVar.getPathName(), akzVar);
                                        }
                                        int i8 = aleVar3.a;
                                        i6 = 3;
                                        i2 = 1;
                                        z = false;
                                    } else if ("group".equals(name)) {
                                        alb albVar2 = new alb();
                                        TypedArray U4 = ta.U(resources, theme, attributeSet, akp.b);
                                        albVar2.l = null;
                                        albVar2.c = ta.Q(U4, xmlPullParser, "rotation", 5, albVar2.c);
                                        albVar2.d = U4.getFloat(1, albVar2.d);
                                        albVar2.e = U4.getFloat(2, albVar2.e);
                                        albVar2.f = ta.Q(U4, xmlPullParser, "scaleX", 3, albVar2.f);
                                        albVar2.g = ta.Q(U4, xmlPullParser, "scaleY", 4, albVar2.g);
                                        albVar2.h = ta.Q(U4, xmlPullParser, "translateX", 6, albVar2.h);
                                        albVar2.i = ta.Q(U4, xmlPullParser, "translateY", 7, albVar2.i);
                                        z = false;
                                        String string6 = U4.getString(0);
                                        if (string6 != null) {
                                            albVar2.m = string6;
                                        }
                                        albVar2.x();
                                        U4.recycle();
                                        albVar.b.add(albVar2);
                                        arrayDeque.push(albVar2);
                                        if (albVar2.getGroupName() != null) {
                                            aldVar2.l.put(albVar2.getGroupName(), albVar2);
                                        }
                                        int i9 = aleVar3.a;
                                        i2 = 1;
                                        i6 = 3;
                                    } else {
                                        z = false;
                                    }
                                }
                                i6 = 3;
                                i2 = 1;
                            } else {
                                i = depth;
                                z = z2;
                                i2 = 1;
                                if (eventType == i6 && "group".equals(xmlPullParser.getName())) {
                                    arrayDeque.pop();
                                }
                            }
                            eventType = xmlPullParser.next();
                            i4 = i2;
                            z2 = z;
                            depth = i;
                            i3 = 2;
                        }
                        if (!z4) {
                            this.e = c(aleVar.c, aleVar.d);
                            return;
                        }
                        throw new XmlPullParserException("no path defined");
                    }
                    throw new XmlPullParserException(String.valueOf(U.getPositionDescription()).concat("<vector> tag requires height > 0"));
                }
                throw new XmlPullParserException(String.valueOf(U.getPositionDescription()).concat("<vector> tag requires viewportHeight > 0"));
            }
            typedValue.toString();
            throw new UnsupportedOperationException("Failed to resolve attribute at index 1: ".concat(typedValue.toString()));
        }
        colorStateList = null;
        if (colorStateList != null) {
        }
        boolean z32 = aleVar2.e;
        if (ta.Y(xmlPullParser, "autoMirrored")) {
        }
        aleVar2.e = z32;
        aldVar.g = ta.Q(U, xmlPullParser, "viewportWidth", 7, aldVar.g);
        float Q2 = ta.Q(U, xmlPullParser, "viewportHeight", 8, aldVar.h);
        aldVar.h = Q2;
        if (aldVar.g > 0.0f) {
        }
    }

    public alg(ale aleVar) {
        this.d = true;
        this.h = new float[9];
        this.i = new Matrix();
        this.j = new Rect();
        this.b = aleVar;
        this.e = c(aleVar.c, aleVar.d);
    }
}
