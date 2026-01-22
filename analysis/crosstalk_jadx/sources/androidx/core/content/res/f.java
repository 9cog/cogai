package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class f {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final int[] f3330a;

        /* renamed from: b  reason: collision with root package name */
        final float[] f3331b;

        a(int i10, int i11) {
            this.f3330a = new int[]{i10, i11};
            this.f3331b = new float[]{0.0f, 1.0f};
        }

        a(int i10, int i11, int i12) {
            this.f3330a = new int[]{i10, i11, i12};
            this.f3331b = new float[]{0.0f, 0.5f, 1.0f};
        }

        a(List<Integer> list, List<Float> list2) {
            int size = list.size();
            this.f3330a = new int[size];
            this.f3331b = new float[size];
            for (int i10 = 0; i10 < size; i10++) {
                this.f3330a[i10] = list.get(i10).intValue();
                this.f3331b[i10] = list2.get(i10).floatValue();
            }
        }
    }

    private static a a(a aVar, int i10, int i11, boolean z9, int i12) {
        return aVar != null ? aVar : z9 ? new a(i10, i12, i11) : new a(i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Shader b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray k10 = n.k(resources, theme, attributeSet, s0.g.A);
        float f10 = n.f(k10, xmlPullParser, "startX", s0.g.J, 0.0f);
        float f11 = n.f(k10, xmlPullParser, "startY", s0.g.K, 0.0f);
        float f12 = n.f(k10, xmlPullParser, "endX", s0.g.L, 0.0f);
        float f13 = n.f(k10, xmlPullParser, "endY", s0.g.M, 0.0f);
        float f14 = n.f(k10, xmlPullParser, "centerX", s0.g.E, 0.0f);
        float f15 = n.f(k10, xmlPullParser, "centerY", s0.g.F, 0.0f);
        int g10 = n.g(k10, xmlPullParser, "type", s0.g.D, 0);
        int b10 = n.b(k10, xmlPullParser, "startColor", s0.g.B, 0);
        boolean j10 = n.j(xmlPullParser, "centerColor");
        int b11 = n.b(k10, xmlPullParser, "centerColor", s0.g.I, 0);
        int b12 = n.b(k10, xmlPullParser, "endColor", s0.g.C, 0);
        int g11 = n.g(k10, xmlPullParser, "tileMode", s0.g.H, 0);
        float f16 = n.f(k10, xmlPullParser, "gradientRadius", s0.g.G, 0.0f);
        k10.recycle();
        a a10 = a(c(resources, xmlPullParser, attributeSet, theme), b10, b12, j10, b11);
        if (g10 != 1) {
            return g10 != 2 ? new LinearGradient(f10, f11, f12, f13, a10.f3330a, a10.f3331b, d(g11)) : new SweepGradient(f14, f15, a10.f3330a, a10.f3331b);
        } else if (f16 > 0.0f) {
            return new RadialGradient(f14, f15, f16, a10.f3330a, a10.f3331b, d(g11));
        } else {
            throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0080, code lost:
        throw new org.xmlpull.v1.XmlPullParserException(r10.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static a c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            } else if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray k10 = n.k(resources, theme, attributeSet, s0.g.N);
                int i10 = s0.g.O;
                boolean hasValue = k10.hasValue(i10);
                int i11 = s0.g.P;
                boolean hasValue2 = k10.hasValue(i11);
                if (!hasValue || !hasValue2) {
                    break;
                }
                int color = k10.getColor(i10, 0);
                float f10 = k10.getFloat(i11, 0.0f);
                k10.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f10));
            }
        }
        if (arrayList2.size() > 0) {
            return new a(arrayList2, arrayList);
        }
        return null;
    }

    private static Shader.TileMode d(int i10) {
        return i10 != 1 ? i10 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT;
    }
}
