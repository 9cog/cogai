package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.core.content.res.n;
import androidx.core.graphics.e;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes.dex */
public class j extends androidx.vectordrawable.graphics.drawable.i {

    /* renamed from: o  reason: collision with root package name */
    static final PorterDuff.Mode f5258o = PorterDuff.Mode.SRC_IN;

    /* renamed from: f  reason: collision with root package name */
    private h f5259f;

    /* renamed from: g  reason: collision with root package name */
    private PorterDuffColorFilter f5260g;

    /* renamed from: h  reason: collision with root package name */
    private ColorFilter f5261h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f5262i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f5263j;

    /* renamed from: k  reason: collision with root package name */
    private Drawable.ConstantState f5264k;

    /* renamed from: l  reason: collision with root package name */
    private final float[] f5265l;

    /* renamed from: m  reason: collision with root package name */
    private final Matrix f5266m;

    /* renamed from: n  reason: collision with root package name */
    private final Rect f5267n;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b extends f {
        b() {
        }

        b(b bVar) {
            super(bVar);
        }

        private void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f5294b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f5293a = androidx.core.graphics.e.d(string2);
            }
            this.f5295c = n.g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.f
        public boolean c() {
            return true;
        }

        public void e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (n.j(xmlPullParser, "pathData")) {
                TypedArray k10 = n.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f5229d);
                f(k10, xmlPullParser);
                k10.recycle();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c extends f {

        /* renamed from: e  reason: collision with root package name */
        private int[] f5268e;

        /* renamed from: f  reason: collision with root package name */
        androidx.core.content.res.d f5269f;

        /* renamed from: g  reason: collision with root package name */
        float f5270g;

        /* renamed from: h  reason: collision with root package name */
        androidx.core.content.res.d f5271h;

        /* renamed from: i  reason: collision with root package name */
        float f5272i;

        /* renamed from: j  reason: collision with root package name */
        float f5273j;

        /* renamed from: k  reason: collision with root package name */
        float f5274k;

        /* renamed from: l  reason: collision with root package name */
        float f5275l;

        /* renamed from: m  reason: collision with root package name */
        float f5276m;

        /* renamed from: n  reason: collision with root package name */
        Paint.Cap f5277n;

        /* renamed from: o  reason: collision with root package name */
        Paint.Join f5278o;

        /* renamed from: p  reason: collision with root package name */
        float f5279p;

        c() {
            this.f5270g = 0.0f;
            this.f5272i = 1.0f;
            this.f5273j = 1.0f;
            this.f5274k = 0.0f;
            this.f5275l = 1.0f;
            this.f5276m = 0.0f;
            this.f5277n = Paint.Cap.BUTT;
            this.f5278o = Paint.Join.MITER;
            this.f5279p = 4.0f;
        }

        c(c cVar) {
            super(cVar);
            this.f5270g = 0.0f;
            this.f5272i = 1.0f;
            this.f5273j = 1.0f;
            this.f5274k = 0.0f;
            this.f5275l = 1.0f;
            this.f5276m = 0.0f;
            this.f5277n = Paint.Cap.BUTT;
            this.f5278o = Paint.Join.MITER;
            this.f5279p = 4.0f;
            this.f5268e = cVar.f5268e;
            this.f5269f = cVar.f5269f;
            this.f5270g = cVar.f5270g;
            this.f5272i = cVar.f5272i;
            this.f5271h = cVar.f5271h;
            this.f5295c = cVar.f5295c;
            this.f5273j = cVar.f5273j;
            this.f5274k = cVar.f5274k;
            this.f5275l = cVar.f5275l;
            this.f5276m = cVar.f5276m;
            this.f5277n = cVar.f5277n;
            this.f5278o = cVar.f5278o;
            this.f5279p = cVar.f5279p;
        }

        private Paint.Cap e(int i10, Paint.Cap cap) {
            return i10 != 0 ? i10 != 1 ? i10 != 2 ? cap : Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }

        private Paint.Join f(int i10, Paint.Join join) {
            return i10 != 0 ? i10 != 1 ? i10 != 2 ? join : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER;
        }

        private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f5268e = null;
            if (n.j(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f5294b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f5293a = androidx.core.graphics.e.d(string2);
                }
                this.f5271h = n.e(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f5273j = n.f(typedArray, xmlPullParser, "fillAlpha", 12, this.f5273j);
                this.f5277n = e(n.g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f5277n);
                this.f5278o = f(n.g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f5278o);
                this.f5279p = n.f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f5279p);
                this.f5269f = n.e(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f5272i = n.f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f5272i);
                this.f5270g = n.f(typedArray, xmlPullParser, "strokeWidth", 4, this.f5270g);
                this.f5275l = n.f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f5275l);
                this.f5276m = n.f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f5276m);
                this.f5274k = n.f(typedArray, xmlPullParser, "trimPathStart", 5, this.f5274k);
                this.f5295c = n.g(typedArray, xmlPullParser, "fillType", 13, this.f5295c);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.e
        public boolean a() {
            return this.f5271h.i() || this.f5269f.i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.e
        public boolean b(int[] iArr) {
            return this.f5269f.j(iArr) | this.f5271h.j(iArr);
        }

        public void g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray k10 = n.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f5228c);
            h(k10, xmlPullParser, theme);
            k10.recycle();
        }

        float getFillAlpha() {
            return this.f5273j;
        }

        int getFillColor() {
            return this.f5271h.e();
        }

        float getStrokeAlpha() {
            return this.f5272i;
        }

        int getStrokeColor() {
            return this.f5269f.e();
        }

        float getStrokeWidth() {
            return this.f5270g;
        }

        float getTrimPathEnd() {
            return this.f5275l;
        }

        float getTrimPathOffset() {
            return this.f5276m;
        }

        float getTrimPathStart() {
            return this.f5274k;
        }

        void setFillAlpha(float f10) {
            this.f5273j = f10;
        }

        void setFillColor(int i10) {
            this.f5271h.k(i10);
        }

        void setStrokeAlpha(float f10) {
            this.f5272i = f10;
        }

        void setStrokeColor(int i10) {
            this.f5269f.k(i10);
        }

        void setStrokeWidth(float f10) {
            this.f5270g = f10;
        }

        void setTrimPathEnd(float f10) {
            this.f5275l = f10;
        }

        void setTrimPathOffset(float f10) {
            this.f5276m = f10;
        }

        void setTrimPathStart(float f10) {
            this.f5274k = f10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        final Matrix f5280a;

        /* renamed from: b  reason: collision with root package name */
        final ArrayList<e> f5281b;

        /* renamed from: c  reason: collision with root package name */
        float f5282c;

        /* renamed from: d  reason: collision with root package name */
        private float f5283d;

        /* renamed from: e  reason: collision with root package name */
        private float f5284e;

        /* renamed from: f  reason: collision with root package name */
        private float f5285f;

        /* renamed from: g  reason: collision with root package name */
        private float f5286g;

        /* renamed from: h  reason: collision with root package name */
        private float f5287h;

        /* renamed from: i  reason: collision with root package name */
        private float f5288i;

        /* renamed from: j  reason: collision with root package name */
        final Matrix f5289j;

        /* renamed from: k  reason: collision with root package name */
        int f5290k;

        /* renamed from: l  reason: collision with root package name */
        private int[] f5291l;

        /* renamed from: m  reason: collision with root package name */
        private String f5292m;

        public d() {
            super();
            this.f5280a = new Matrix();
            this.f5281b = new ArrayList<>();
            this.f5282c = 0.0f;
            this.f5283d = 0.0f;
            this.f5284e = 0.0f;
            this.f5285f = 1.0f;
            this.f5286g = 1.0f;
            this.f5287h = 0.0f;
            this.f5288i = 0.0f;
            this.f5289j = new Matrix();
            this.f5292m = null;
        }

        public d(d dVar, l0.a<String, Object> aVar) {
            super();
            f bVar;
            this.f5280a = new Matrix();
            this.f5281b = new ArrayList<>();
            this.f5282c = 0.0f;
            this.f5283d = 0.0f;
            this.f5284e = 0.0f;
            this.f5285f = 1.0f;
            this.f5286g = 1.0f;
            this.f5287h = 0.0f;
            this.f5288i = 0.0f;
            Matrix matrix = new Matrix();
            this.f5289j = matrix;
            this.f5292m = null;
            this.f5282c = dVar.f5282c;
            this.f5283d = dVar.f5283d;
            this.f5284e = dVar.f5284e;
            this.f5285f = dVar.f5285f;
            this.f5286g = dVar.f5286g;
            this.f5287h = dVar.f5287h;
            this.f5288i = dVar.f5288i;
            this.f5291l = dVar.f5291l;
            String str = dVar.f5292m;
            this.f5292m = str;
            this.f5290k = dVar.f5290k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f5289j);
            ArrayList<e> arrayList = dVar.f5281b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                e eVar = arrayList.get(i10);
                if (eVar instanceof d) {
                    this.f5281b.add(new d((d) eVar, aVar));
                } else {
                    if (eVar instanceof c) {
                        bVar = new c((c) eVar);
                    } else if (!(eVar instanceof b)) {
                        throw new IllegalStateException("Unknown object in the tree!");
                    } else {
                        bVar = new b((b) eVar);
                    }
                    this.f5281b.add(bVar);
                    String str2 = bVar.f5294b;
                    if (str2 != null) {
                        aVar.put(str2, bVar);
                    }
                }
            }
        }

        private void d() {
            this.f5289j.reset();
            this.f5289j.postTranslate(-this.f5283d, -this.f5284e);
            this.f5289j.postScale(this.f5285f, this.f5286g);
            this.f5289j.postRotate(this.f5282c, 0.0f, 0.0f);
            this.f5289j.postTranslate(this.f5287h + this.f5283d, this.f5288i + this.f5284e);
        }

        private void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f5291l = null;
            this.f5282c = n.f(typedArray, xmlPullParser, "rotation", 5, this.f5282c);
            this.f5283d = typedArray.getFloat(1, this.f5283d);
            this.f5284e = typedArray.getFloat(2, this.f5284e);
            this.f5285f = n.f(typedArray, xmlPullParser, "scaleX", 3, this.f5285f);
            this.f5286g = n.f(typedArray, xmlPullParser, "scaleY", 4, this.f5286g);
            this.f5287h = n.f(typedArray, xmlPullParser, "translateX", 6, this.f5287h);
            this.f5288i = n.f(typedArray, xmlPullParser, "translateY", 7, this.f5288i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f5292m = string;
            }
            d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.e
        public boolean a() {
            for (int i10 = 0; i10 < this.f5281b.size(); i10++) {
                if (this.f5281b.get(i10).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.e
        public boolean b(int[] iArr) {
            boolean z9 = false;
            for (int i10 = 0; i10 < this.f5281b.size(); i10++) {
                z9 |= this.f5281b.get(i10).b(iArr);
            }
            return z9;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray k10 = n.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f5227b);
            e(k10, xmlPullParser);
            k10.recycle();
        }

        public String getGroupName() {
            return this.f5292m;
        }

        public Matrix getLocalMatrix() {
            return this.f5289j;
        }

        public float getPivotX() {
            return this.f5283d;
        }

        public float getPivotY() {
            return this.f5284e;
        }

        public float getRotation() {
            return this.f5282c;
        }

        public float getScaleX() {
            return this.f5285f;
        }

        public float getScaleY() {
            return this.f5286g;
        }

        public float getTranslateX() {
            return this.f5287h;
        }

        public float getTranslateY() {
            return this.f5288i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f5283d) {
                this.f5283d = f10;
                d();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f5284e) {
                this.f5284e = f10;
                d();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f5282c) {
                this.f5282c = f10;
                d();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f5285f) {
                this.f5285f = f10;
                d();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f5286g) {
                this.f5286g = f10;
                d();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f5287h) {
                this.f5287h = f10;
                d();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f5288i) {
                this.f5288i = f10;
                d();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class f extends e {

        /* renamed from: a  reason: collision with root package name */
        protected e.b[] f5293a;

        /* renamed from: b  reason: collision with root package name */
        String f5294b;

        /* renamed from: c  reason: collision with root package name */
        int f5295c;

        /* renamed from: d  reason: collision with root package name */
        int f5296d;

        public f() {
            super();
            this.f5293a = null;
            this.f5295c = 0;
        }

        public f(f fVar) {
            super();
            this.f5293a = null;
            this.f5295c = 0;
            this.f5294b = fVar.f5294b;
            this.f5296d = fVar.f5296d;
            this.f5293a = androidx.core.graphics.e.f(fVar.f5293a);
        }

        public boolean c() {
            return false;
        }

        public void d(Path path) {
            path.reset();
            e.b[] bVarArr = this.f5293a;
            if (bVarArr != null) {
                e.b.i(bVarArr, path);
            }
        }

        public e.b[] getPathData() {
            return this.f5293a;
        }

        public String getPathName() {
            return this.f5294b;
        }

        public void setPathData(e.b[] bVarArr) {
            if (androidx.core.graphics.e.b(this.f5293a, bVarArr)) {
                androidx.core.graphics.e.k(this.f5293a, bVarArr);
            } else {
                this.f5293a = androidx.core.graphics.e.f(bVarArr);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class g {

        /* renamed from: q  reason: collision with root package name */
        private static final Matrix f5297q = new Matrix();

        /* renamed from: a  reason: collision with root package name */
        private final Path f5298a;

        /* renamed from: b  reason: collision with root package name */
        private final Path f5299b;

        /* renamed from: c  reason: collision with root package name */
        private final Matrix f5300c;

        /* renamed from: d  reason: collision with root package name */
        Paint f5301d;

        /* renamed from: e  reason: collision with root package name */
        Paint f5302e;

        /* renamed from: f  reason: collision with root package name */
        private PathMeasure f5303f;

        /* renamed from: g  reason: collision with root package name */
        private int f5304g;

        /* renamed from: h  reason: collision with root package name */
        final d f5305h;

        /* renamed from: i  reason: collision with root package name */
        float f5306i;

        /* renamed from: j  reason: collision with root package name */
        float f5307j;

        /* renamed from: k  reason: collision with root package name */
        float f5308k;

        /* renamed from: l  reason: collision with root package name */
        float f5309l;

        /* renamed from: m  reason: collision with root package name */
        int f5310m;

        /* renamed from: n  reason: collision with root package name */
        String f5311n;

        /* renamed from: o  reason: collision with root package name */
        Boolean f5312o;

        /* renamed from: p  reason: collision with root package name */
        final l0.a<String, Object> f5313p;

        public g() {
            this.f5300c = new Matrix();
            this.f5306i = 0.0f;
            this.f5307j = 0.0f;
            this.f5308k = 0.0f;
            this.f5309l = 0.0f;
            this.f5310m = 255;
            this.f5311n = null;
            this.f5312o = null;
            this.f5313p = new l0.a<>();
            this.f5305h = new d();
            this.f5298a = new Path();
            this.f5299b = new Path();
        }

        public g(g gVar) {
            this.f5300c = new Matrix();
            this.f5306i = 0.0f;
            this.f5307j = 0.0f;
            this.f5308k = 0.0f;
            this.f5309l = 0.0f;
            this.f5310m = 255;
            this.f5311n = null;
            this.f5312o = null;
            l0.a<String, Object> aVar = new l0.a<>();
            this.f5313p = aVar;
            this.f5305h = new d(gVar.f5305h, aVar);
            this.f5298a = new Path(gVar.f5298a);
            this.f5299b = new Path(gVar.f5299b);
            this.f5306i = gVar.f5306i;
            this.f5307j = gVar.f5307j;
            this.f5308k = gVar.f5308k;
            this.f5309l = gVar.f5309l;
            this.f5304g = gVar.f5304g;
            this.f5310m = gVar.f5310m;
            this.f5311n = gVar.f5311n;
            String str = gVar.f5311n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f5312o = gVar.f5312o;
        }

        private static float a(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        private void c(d dVar, Matrix matrix, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            dVar.f5280a.set(matrix);
            dVar.f5280a.preConcat(dVar.f5289j);
            canvas.save();
            for (int i12 = 0; i12 < dVar.f5281b.size(); i12++) {
                e eVar = dVar.f5281b.get(i12);
                if (eVar instanceof d) {
                    c((d) eVar, dVar.f5280a, canvas, i10, i11, colorFilter);
                } else if (eVar instanceof f) {
                    d(dVar, (f) eVar, canvas, i10, i11, colorFilter);
                }
            }
            canvas.restore();
        }

        private void d(d dVar, f fVar, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            float f10 = i10 / this.f5308k;
            float f11 = i11 / this.f5309l;
            float min = Math.min(f10, f11);
            Matrix matrix = dVar.f5280a;
            this.f5300c.set(matrix);
            this.f5300c.postScale(f10, f11);
            float e10 = e(matrix);
            if (e10 == 0.0f) {
                return;
            }
            fVar.d(this.f5298a);
            Path path = this.f5298a;
            this.f5299b.reset();
            if (fVar.c()) {
                this.f5299b.setFillType(fVar.f5295c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f5299b.addPath(path, this.f5300c);
                canvas.clipPath(this.f5299b);
                return;
            }
            c cVar = (c) fVar;
            float f12 = cVar.f5274k;
            if (f12 != 0.0f || cVar.f5275l != 1.0f) {
                float f13 = cVar.f5276m;
                float f14 = (f12 + f13) % 1.0f;
                float f15 = (cVar.f5275l + f13) % 1.0f;
                if (this.f5303f == null) {
                    this.f5303f = new PathMeasure();
                }
                this.f5303f.setPath(this.f5298a, false);
                float length = this.f5303f.getLength();
                float f16 = f14 * length;
                float f17 = f15 * length;
                path.reset();
                if (f16 > f17) {
                    this.f5303f.getSegment(f16, length, path, true);
                    this.f5303f.getSegment(0.0f, f17, path, true);
                } else {
                    this.f5303f.getSegment(f16, f17, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f5299b.addPath(path, this.f5300c);
            if (cVar.f5271h.l()) {
                androidx.core.content.res.d dVar2 = cVar.f5271h;
                if (this.f5302e == null) {
                    Paint paint = new Paint(1);
                    this.f5302e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f5302e;
                if (dVar2.h()) {
                    Shader f18 = dVar2.f();
                    f18.setLocalMatrix(this.f5300c);
                    paint2.setShader(f18);
                    paint2.setAlpha(Math.round(cVar.f5273j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(j.a(dVar2.e(), cVar.f5273j));
                }
                paint2.setColorFilter(colorFilter);
                this.f5299b.setFillType(cVar.f5295c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f5299b, paint2);
            }
            if (cVar.f5269f.l()) {
                androidx.core.content.res.d dVar3 = cVar.f5269f;
                if (this.f5301d == null) {
                    Paint paint3 = new Paint(1);
                    this.f5301d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f5301d;
                Paint.Join join = cVar.f5278o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f5277n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f5279p);
                if (dVar3.h()) {
                    Shader f19 = dVar3.f();
                    f19.setLocalMatrix(this.f5300c);
                    paint4.setShader(f19);
                    paint4.setAlpha(Math.round(cVar.f5272i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(j.a(dVar3.e(), cVar.f5272i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f5270g * min * e10);
                canvas.drawPath(this.f5299b, paint4);
            }
        }

        private float e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float a10 = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max((float) Math.hypot(fArr[0], fArr[1]), (float) Math.hypot(fArr[2], fArr[3]));
            if (max > 0.0f) {
                return Math.abs(a10) / max;
            }
            return 0.0f;
        }

        public void b(Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            c(this.f5305h, f5297q, canvas, i10, i11, colorFilter);
        }

        public boolean f() {
            if (this.f5312o == null) {
                this.f5312o = Boolean.valueOf(this.f5305h.a());
            }
            return this.f5312o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f5305h.b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f5310m;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f5310m = i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class h extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        int f5314a;

        /* renamed from: b  reason: collision with root package name */
        g f5315b;

        /* renamed from: c  reason: collision with root package name */
        ColorStateList f5316c;

        /* renamed from: d  reason: collision with root package name */
        PorterDuff.Mode f5317d;

        /* renamed from: e  reason: collision with root package name */
        boolean f5318e;

        /* renamed from: f  reason: collision with root package name */
        Bitmap f5319f;

        /* renamed from: g  reason: collision with root package name */
        ColorStateList f5320g;

        /* renamed from: h  reason: collision with root package name */
        PorterDuff.Mode f5321h;

        /* renamed from: i  reason: collision with root package name */
        int f5322i;

        /* renamed from: j  reason: collision with root package name */
        boolean f5323j;

        /* renamed from: k  reason: collision with root package name */
        boolean f5324k;

        /* renamed from: l  reason: collision with root package name */
        Paint f5325l;

        public h() {
            this.f5316c = null;
            this.f5317d = j.f5258o;
            this.f5315b = new g();
        }

        public h(h hVar) {
            this.f5316c = null;
            this.f5317d = j.f5258o;
            if (hVar != null) {
                this.f5314a = hVar.f5314a;
                g gVar = new g(hVar.f5315b);
                this.f5315b = gVar;
                if (hVar.f5315b.f5302e != null) {
                    gVar.f5302e = new Paint(hVar.f5315b.f5302e);
                }
                if (hVar.f5315b.f5301d != null) {
                    this.f5315b.f5301d = new Paint(hVar.f5315b.f5301d);
                }
                this.f5316c = hVar.f5316c;
                this.f5317d = hVar.f5317d;
                this.f5318e = hVar.f5318e;
            }
        }

        public boolean a(int i10, int i11) {
            return i10 == this.f5319f.getWidth() && i11 == this.f5319f.getHeight();
        }

        public boolean b() {
            return !this.f5324k && this.f5320g == this.f5316c && this.f5321h == this.f5317d && this.f5323j == this.f5318e && this.f5322i == this.f5315b.getRootAlpha();
        }

        public void c(int i10, int i11) {
            if (this.f5319f == null || !a(i10, i11)) {
                this.f5319f = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                this.f5324k = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f5319f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (f() || colorFilter != null) {
                if (this.f5325l == null) {
                    Paint paint = new Paint();
                    this.f5325l = paint;
                    paint.setFilterBitmap(true);
                }
                this.f5325l.setAlpha(this.f5315b.getRootAlpha());
                this.f5325l.setColorFilter(colorFilter);
                return this.f5325l;
            }
            return null;
        }

        public boolean f() {
            return this.f5315b.getRootAlpha() < 255;
        }

        public boolean g() {
            return this.f5315b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f5314a;
        }

        public boolean h(int[] iArr) {
            boolean g10 = this.f5315b.g(iArr);
            this.f5324k |= g10;
            return g10;
        }

        public void i() {
            this.f5320g = this.f5316c;
            this.f5321h = this.f5317d;
            this.f5322i = this.f5315b.getRootAlpha();
            this.f5323j = this.f5318e;
            this.f5324k = false;
        }

        public void j(int i10, int i11) {
            this.f5319f.eraseColor(0);
            this.f5315b.b(new Canvas(this.f5319f), i10, i11, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new j(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new j(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class i extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        private final Drawable.ConstantState f5326a;

        public i(Drawable.ConstantState constantState) {
            this.f5326a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f5326a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f5326a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            j jVar = new j();
            jVar.f5257e = (VectorDrawable) this.f5326a.newDrawable();
            return jVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            j jVar = new j();
            jVar.f5257e = (VectorDrawable) this.f5326a.newDrawable(resources);
            return jVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            j jVar = new j();
            jVar.f5257e = (VectorDrawable) this.f5326a.newDrawable(resources, theme);
            return jVar;
        }
    }

    j() {
        this.f5263j = true;
        this.f5265l = new float[9];
        this.f5266m = new Matrix();
        this.f5267n = new Rect();
        this.f5259f = new h();
    }

    j(h hVar) {
        this.f5263j = true;
        this.f5265l = new float[9];
        this.f5266m = new Matrix();
        this.f5267n = new Rect();
        this.f5259f = hVar;
        this.f5260g = j(this.f5260g, hVar.f5316c, hVar.f5317d);
    }

    static int a(int i10, float f10) {
        return (i10 & 16777215) | (((int) (Color.alpha(i10) * f10)) << 24);
    }

    public static j b(Resources resources, int i10, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            j jVar = new j();
            jVar.f5257e = androidx.core.content.res.h.e(resources, i10, theme);
            jVar.f5264k = new i(jVar.f5257e.getConstantState());
            return jVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i10);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            while (true) {
                next = xml.next();
                if (next == 2 || next == 1) {
                    break;
                }
            }
            if (next == 2) {
                return c(resources, xml, asAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException | XmlPullParserException e10) {
            Log.e("VectorDrawableCompat", "parser error", e10);
            return null;
        }
    }

    public static j c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        j jVar = new j();
        jVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int i10;
        int i11;
        b bVar;
        h hVar = this.f5259f;
        g gVar = hVar.f5315b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f5305h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z9 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f5281b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f5313p.put(cVar.getPathName(), cVar);
                    }
                    z9 = false;
                    bVar = cVar;
                } else if ("clip-path".equals(name)) {
                    b bVar2 = new b();
                    bVar2.e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f5281b.add(bVar2);
                    String pathName = bVar2.getPathName();
                    bVar = bVar2;
                    if (pathName != null) {
                        gVar.f5313p.put(bVar2.getPathName(), bVar2);
                        bVar = bVar2;
                    }
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f5281b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.f5313p.put(dVar2.getGroupName(), dVar2);
                    }
                    i10 = hVar.f5314a;
                    i11 = dVar2.f5290k;
                    hVar.f5314a = i11 | i10;
                }
                i10 = hVar.f5314a;
                i11 = bVar.f5296d;
                hVar.f5314a = i11 | i10;
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z9) {
            throw new XmlPullParserException("no path defined");
        }
    }

    private boolean f() {
        return isAutoMirrored() && androidx.core.graphics.drawable.a.f(this) == 1;
    }

    private static PorterDuff.Mode g(int i10, PorterDuff.Mode mode) {
        if (i10 != 3) {
            if (i10 != 5) {
                if (i10 != 9) {
                    switch (i10) {
                        case 14:
                            return PorterDuff.Mode.MULTIPLY;
                        case 15:
                            return PorterDuff.Mode.SCREEN;
                        case 16:
                            return PorterDuff.Mode.ADD;
                        default:
                            return mode;
                    }
                }
                return PorterDuff.Mode.SRC_ATOP;
            }
            return PorterDuff.Mode.SRC_IN;
        }
        return PorterDuff.Mode.SRC_OVER;
    }

    private void i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
        h hVar = this.f5259f;
        g gVar = hVar.f5315b;
        hVar.f5317d = g(n.g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList c10 = n.c(typedArray, xmlPullParser, theme, "tint", 1);
        if (c10 != null) {
            hVar.f5316c = c10;
        }
        hVar.f5318e = n.a(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f5318e);
        gVar.f5308k = n.f(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f5308k);
        float f10 = n.f(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f5309l);
        gVar.f5309l = f10;
        if (gVar.f5308k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        } else if (f10 <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        } else {
            gVar.f5306i = typedArray.getDimension(3, gVar.f5306i);
            float dimension = typedArray.getDimension(2, gVar.f5307j);
            gVar.f5307j = dimension;
            if (gVar.f5306i <= 0.0f) {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
            } else if (dimension <= 0.0f) {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
            } else {
                gVar.setAlpha(n.f(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
                String string = typedArray.getString(0);
                if (string != null) {
                    gVar.f5311n = string;
                    gVar.f5313p.put(string, gVar);
                }
            }
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f5257e;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.b(drawable);
            return false;
        }
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object d(String str) {
        return this.f5259f.f5315b.f5313p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f5257e;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f5267n);
        if (this.f5267n.width() <= 0 || this.f5267n.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f5261h;
        if (colorFilter == null) {
            colorFilter = this.f5260g;
        }
        canvas.getMatrix(this.f5266m);
        this.f5266m.getValues(this.f5265l);
        float abs = Math.abs(this.f5265l[0]);
        float abs2 = Math.abs(this.f5265l[4]);
        float abs3 = Math.abs(this.f5265l[1]);
        float abs4 = Math.abs(this.f5265l[3]);
        if (abs3 != 0.0f || abs4 != 0.0f) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int min = Math.min((int) RecognitionOptions.PDF417, (int) (this.f5267n.width() * abs));
        int min2 = Math.min((int) RecognitionOptions.PDF417, (int) (this.f5267n.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        Rect rect = this.f5267n;
        canvas.translate(rect.left, rect.top);
        if (f()) {
            canvas.translate(this.f5267n.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f5267n.offsetTo(0, 0);
        this.f5259f.c(min, min2);
        if (!this.f5263j) {
            this.f5259f.j(min, min2);
        } else if (!this.f5259f.b()) {
            this.f5259f.j(min, min2);
            this.f5259f.i();
        }
        this.f5259f.d(canvas, colorFilter, this.f5267n);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f5257e;
        return drawable != null ? androidx.core.graphics.drawable.a.d(drawable) : this.f5259f.f5315b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f5257e;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f5259f.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f5257e;
        return drawable != null ? androidx.core.graphics.drawable.a.e(drawable) : this.f5261h;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f5257e == null || Build.VERSION.SDK_INT < 24) {
            this.f5259f.f5314a = getChangingConfigurations();
            return this.f5259f;
        }
        return new i(this.f5257e.getConstantState());
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f5257e;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f5259f.f5315b.f5307j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f5257e;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f5259f.f5315b.f5306i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f5257e;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(boolean z9) {
        this.f5263j = z9;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f5257e;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Drawable drawable = this.f5257e;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f5259f;
        hVar.f5315b = new g();
        TypedArray k10 = n.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f5226a);
        i(k10, xmlPullParser, theme);
        k10.recycle();
        hVar.f5314a = getChangingConfigurations();
        hVar.f5324k = true;
        e(resources, xmlPullParser, attributeSet, theme);
        this.f5260g = j(this.f5260g, hVar.f5316c, hVar.f5317d);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f5257e;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f5257e;
        return drawable != null ? androidx.core.graphics.drawable.a.h(drawable) : this.f5259f.f5318e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        h hVar;
        ColorStateList colorStateList;
        Drawable drawable = this.f5257e;
        return drawable != null ? drawable.isStateful() : super.isStateful() || ((hVar = this.f5259f) != null && (hVar.g() || ((colorStateList = this.f5259f.f5316c) != null && colorStateList.isStateful())));
    }

    PorterDuffColorFilter j(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f5257e;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f5262i && super.mutate() == this) {
            this.f5259f = new h(this.f5259f);
            this.f5262i = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f5257e;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        Drawable drawable = this.f5257e;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        boolean z9 = false;
        h hVar = this.f5259f;
        ColorStateList colorStateList = hVar.f5316c;
        if (colorStateList != null && (mode = hVar.f5317d) != null) {
            this.f5260g = j(this.f5260g, colorStateList, mode);
            invalidateSelf();
            z9 = true;
        }
        if (hVar.g() && hVar.h(iArr)) {
            invalidateSelf();
            return true;
        }
        return z9;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f5257e;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f5257e;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f5259f.f5315b.getRootAlpha() != i10) {
            this.f5259f.f5315b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z9) {
        Drawable drawable = this.f5257e;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.j(drawable, z9);
        } else {
            this.f5259f.f5318e = z9;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f5257e;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.f5261h = colorFilter;
        invalidateSelf();
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z9) {
        super.setFilterBitmap(z9);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.f5257e;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.n(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f5257e;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.o(drawable, colorStateList);
            return;
        }
        h hVar = this.f5259f;
        if (hVar.f5316c != colorStateList) {
            hVar.f5316c = colorStateList;
            this.f5260g = j(this.f5260g, colorStateList, hVar.f5317d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f5257e;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.p(drawable, mode);
            return;
        }
        h hVar = this.f5259f;
        if (hVar.f5317d != mode) {
            hVar.f5317d = mode;
            this.f5260g = j(this.f5260g, hVar.f5316c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z9, boolean z10) {
        Drawable drawable = this.f5257e;
        return drawable != null ? drawable.setVisible(z9, z10) : super.setVisible(z9, z10);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f5257e;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }
}
