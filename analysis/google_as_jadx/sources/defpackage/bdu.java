package defpackage;

import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: bdu  reason: default package */
/* loaded from: classes.dex */
public final class bdu extends bdl {
    private bbh A;
    private bbh B;
    private bbh C;
    private bbh D;
    private final StringBuilder j;
    private final RectF k;
    private final Matrix l;
    private final Paint m;
    private final Paint n;
    private final Map o;
    private final px p;
    private final List q;
    private final bbw r;
    private final azw s;
    private final azj t;
    private bbh u;
    private bbh v;
    private bbh w;
    private bbh x;
    private bbh y;
    private bbh z;

    public bdu(azw azwVar, bdo bdoVar) {
        super(azwVar, bdoVar);
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        this.j = new StringBuilder(2);
        this.k = new RectF();
        this.l = new Matrix();
        this.m = new bds(null);
        this.n = new bds();
        this.o = new HashMap();
        this.p = new px();
        this.q = new ArrayList();
        this.s = azwVar;
        this.t = bdoVar.b;
        bbw a = bdoVar.p.a();
        this.r = a;
        a.h(this);
        i(a);
        anm anmVar = bdoVar.w;
        if (anmVar != null && (obj4 = anmVar.b) != null) {
            bbh a2 = ((bci) obj4).a();
            this.u = a2;
            a2.h(this);
            i(this.u);
        }
        if (anmVar != null && (obj3 = anmVar.d) != null) {
            bbh a3 = ((bci) obj3).a();
            this.w = a3;
            a3.h(this);
            i(this.w);
        }
        if (anmVar != null && (obj2 = anmVar.a) != null) {
            bbh a4 = ((bcj) obj2).a();
            this.y = a4;
            a4.h(this);
            i(this.y);
        }
        if (anmVar != null && (obj = anmVar.c) != null) {
            bbh a5 = ((bcj) obj).a();
            this.A = a5;
            a5.h(this);
            i(this.A);
        }
    }

    private final bdt s(int i) {
        for (int size = this.q.size(); size < i; size++) {
            this.q.add(new bdt());
        }
        return (bdt) this.q.get(i - 1);
    }

    private final List t(String str, float f, bcc bccVar, float f2, float f3, boolean z) {
        int i;
        float measureText;
        int i2 = 0;
        float f4 = 0.0f;
        int i3 = 0;
        int i4 = 0;
        boolean z2 = false;
        float f5 = 0.0f;
        int i5 = 0;
        float f6 = 0.0f;
        while (i2 < str.length()) {
            int i6 = i2 + 1;
            char charAt = str.charAt(i2);
            if (z) {
                bcd bcdVar = (bcd) qc.a(this.t.d, bcd.a(charAt, (String) bccVar.a, (String) bccVar.c));
                if (bcdVar != null) {
                    measureText = (((float) bcdVar.b) * f2 * bfx.a()) + f3;
                    i = i2;
                } else {
                    i2 = i6;
                }
            } else {
                i = i2;
                measureText = this.m.measureText(str.substring(i, i6)) + f3;
            }
            if (charAt == ' ') {
                z2 = true;
                f6 = measureText;
            } else {
                if (z2) {
                    f5 = measureText;
                    i5 = i;
                } else {
                    f5 += measureText;
                }
                z2 = false;
            }
            f4 += measureText;
            if (f > 0.0f && f4 >= f && charAt != ' ') {
                i3++;
                bdt s = s(i3);
                if (i5 == i4) {
                    String substring = str.substring(i4, i);
                    String trim = substring.trim();
                    s.a(trim, (f4 - measureText) - ((trim.length() - substring.length()) * f6));
                    f4 = measureText;
                    f5 = f4;
                    i4 = i;
                    i5 = i4;
                } else {
                    String substring2 = str.substring(i4, i5 - 1);
                    String trim2 = substring2.trim();
                    s.a(trim2, ((f4 - f5) - ((substring2.length() - trim2.length()) * f6)) - f6);
                    f4 = f5;
                    i4 = i5;
                }
            }
            i2 = i6;
        }
        if (f4 > 0.0f) {
            i3++;
            s(i3).a(str.substring(i4), f4);
        }
        return this.q.subList(0, i3);
    }

    private static final void u(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
                return;
            }
            canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
        }
    }

    private static final void v(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
                return;
            }
            canvas.drawPath(path, paint);
        }
    }

    private static final List w(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private static final void x(Canvas canvas, bcb bcbVar, int i, float f) {
        float f2;
        float f3;
        PointF pointF = bcbVar.k;
        PointF pointF2 = bcbVar.l;
        float a = bfx.a();
        float f4 = 0.0f;
        if (pointF == null) {
            f2 = 0.0f;
        } else {
            f2 = (bcbVar.e * a) + pointF.y;
        }
        float f5 = i * bcbVar.e * a;
        if (pointF == null) {
            f3 = 0.0f;
        } else {
            f3 = pointF.x;
        }
        if (pointF2 != null) {
            f4 = pointF2.x;
        }
        int i2 = bcbVar.m;
        int i3 = i2 - 1;
        if (i2 != 0) {
            float f6 = f5 + f2;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        return;
                    }
                    canvas.translate((f3 + (f4 / 2.0f)) - (f / 2.0f), f6);
                    return;
                }
                canvas.translate((f3 + f4) - f, f6);
                return;
            }
            canvas.translate(f3, f6);
            return;
        }
        throw null;
    }

    @Override // defpackage.bdl, defpackage.bcf
    public final void a(Object obj, bga bgaVar) {
        super.a(obj, bgaVar);
        if (obj == baa.a) {
            bbh bbhVar = this.v;
            if (bbhVar != null) {
                k(bbhVar);
            }
            bby bbyVar = new bby(bgaVar);
            this.v = bbyVar;
            bbyVar.h(this);
            i(this.v);
        } else if (obj == baa.b) {
            bbh bbhVar2 = this.x;
            if (bbhVar2 != null) {
                k(bbhVar2);
            }
            bby bbyVar2 = new bby(bgaVar);
            this.x = bbyVar2;
            bbyVar2.h(this);
            i(this.x);
        } else if (obj == baa.s) {
            bbh bbhVar3 = this.z;
            if (bbhVar3 != null) {
                k(bbhVar3);
            }
            bby bbyVar3 = new bby(bgaVar);
            this.z = bbyVar3;
            bbyVar3.h(this);
            i(this.z);
        } else if (obj == baa.t) {
            bbh bbhVar4 = this.B;
            if (bbhVar4 != null) {
                k(bbhVar4);
            }
            bby bbyVar4 = new bby(bgaVar);
            this.B = bbyVar4;
            bbyVar4.h(this);
            i(this.B);
        } else if (obj == baa.F) {
            bbh bbhVar5 = this.C;
            if (bbhVar5 != null) {
                k(bbhVar5);
            }
            bby bbyVar5 = new bby(bgaVar);
            this.C = bbyVar5;
            bbyVar5.h(this);
            i(this.C);
        } else if (obj == baa.M) {
            bbh bbhVar6 = this.D;
            if (bbhVar6 != null) {
                k(bbhVar6);
            }
            bby bbyVar6 = new bby(bgaVar);
            this.D = bbyVar6;
            bbyVar6.h(this);
            i(this.D);
        } else if (obj == baa.O) {
            this.r.d = new bbv(new bfz(), bgaVar, new bcb());
        }
    }

    @Override // defpackage.bdl, defpackage.bam
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        super.c(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.t.g.width(), this.t.g.height());
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0131  */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.bdl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(Canvas canvas, Matrix matrix, int i) {
        int intValue;
        Object obj;
        int i2;
        Typeface typeface;
        float f;
        float floatValue;
        int size;
        int i3;
        float f2;
        List list;
        int i4;
        bcc bccVar;
        List list2;
        int i5;
        int i6;
        String sb;
        float f3;
        float floatValue2;
        int i7;
        float f4;
        List list3;
        String str;
        int i8;
        List list4;
        bcb bcbVar = (bcb) this.r.e();
        bcc bccVar2 = (bcc) this.t.c.get(bcbVar.b);
        if (bccVar2 == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        bbh bbhVar = this.v;
        if (bbhVar != null) {
            this.m.setColor(((Integer) bbhVar.e()).intValue());
        } else {
            bbh bbhVar2 = this.u;
            if (bbhVar2 != null) {
                this.m.setColor(((Integer) bbhVar2.e()).intValue());
            } else {
                this.m.setColor(bcbVar.g);
            }
        }
        bbh bbhVar3 = this.x;
        if (bbhVar3 != null) {
            this.n.setColor(((Integer) bbhVar3.e()).intValue());
        } else {
            bbh bbhVar4 = this.w;
            if (bbhVar4 != null) {
                this.n.setColor(((Integer) bbhVar4.e()).intValue());
            } else {
                this.n.setColor(bcbVar.h);
            }
        }
        bbh bbhVar5 = this.g.e;
        if (bbhVar5 == null) {
            intValue = 100;
        } else {
            intValue = ((Integer) bbhVar5.e()).intValue();
        }
        int i9 = (intValue * 255) / 100;
        this.m.setAlpha(i9);
        this.n.setAlpha(i9);
        bbh bbhVar6 = this.z;
        if (bbhVar6 != null) {
            this.n.setStrokeWidth(((Float) bbhVar6.e()).floatValue());
        } else {
            bbh bbhVar7 = this.y;
            if (bbhVar7 != null) {
                this.n.setStrokeWidth(((Float) bbhVar7.e()).floatValue());
            } else {
                this.n.setStrokeWidth(bcbVar.i * bfx.a());
            }
        }
        if (this.s.a.d.b() > 0) {
            bbh bbhVar8 = this.C;
            if (bbhVar8 != null) {
                f3 = ((Float) bbhVar8.e()).floatValue();
            } else {
                f3 = bcbVar.c;
            }
            float f5 = f3 / 100.0f;
            bfx.b(matrix);
            List w = w(bcbVar.a);
            int size2 = w.size();
            float f6 = bcbVar.d / 10.0f;
            bbh bbhVar9 = this.B;
            if (bbhVar9 != null) {
                floatValue2 = ((Float) bbhVar9.e()).floatValue();
            } else {
                bbh bbhVar10 = this.A;
                if (bbhVar10 != null) {
                    floatValue2 = ((Float) bbhVar10.e()).floatValue();
                }
                float f7 = f6;
                int i10 = -1;
                i7 = 0;
                while (i7 < size2) {
                    String str2 = (String) w.get(i7);
                    PointF pointF = bcbVar.l;
                    if (pointF == null) {
                        f4 = 0.0f;
                    } else {
                        f4 = pointF.x;
                    }
                    int i11 = i7;
                    List t = t(str2, f4, bccVar2, f5, f7, true);
                    for (int i12 = 0; i12 < t.size(); i12++) {
                        bdt bdtVar = (bdt) t.get(i12);
                        int i13 = i10 + 1;
                        canvas.save();
                        x(canvas, bcbVar, i13, bdtVar.b);
                        String str3 = bdtVar.a;
                        int i14 = 0;
                        while (i14 < str3.length()) {
                            bcd bcdVar = (bcd) qc.a(this.t.d, bcd.a(str3.charAt(i14), (String) bccVar2.a, (String) bccVar2.c));
                            if (bcdVar == null) {
                                list3 = t;
                                str = str3;
                                i8 = i13;
                            } else {
                                if (this.o.containsKey(bcdVar)) {
                                    list4 = (List) this.o.get(bcdVar);
                                    list3 = t;
                                    str = str3;
                                    i8 = i13;
                                } else {
                                    List list5 = bcdVar.a;
                                    int size3 = list5.size();
                                    ArrayList arrayList = new ArrayList(size3);
                                    list3 = t;
                                    int i15 = 0;
                                    while (i15 < size3) {
                                        arrayList.add(new bal(this.s, this, (bdg) list5.get(i15), this.t));
                                        i15++;
                                        i13 = i13;
                                        str3 = str3;
                                        list5 = list5;
                                        size3 = size3;
                                    }
                                    str = str3;
                                    i8 = i13;
                                    this.o.put(bcdVar, arrayList);
                                    list4 = arrayList;
                                }
                                for (int i16 = 0; i16 < list4.size(); i16++) {
                                    Path i17 = ((bal) list4.get(i16)).i();
                                    i17.computeBounds(this.k, false);
                                    this.l.reset();
                                    this.l.preTranslate(0.0f, (-bcbVar.f) * bfx.a());
                                    this.l.preScale(f5, f5);
                                    i17.transform(this.l);
                                    if (bcbVar.j) {
                                        v(i17, this.m, canvas);
                                        v(i17, this.n, canvas);
                                    } else {
                                        v(i17, this.n, canvas);
                                        v(i17, this.m, canvas);
                                    }
                                }
                                canvas.translate((((float) bcdVar.b) * f5 * bfx.a()) + f7, 0.0f);
                            }
                            i14++;
                            t = list3;
                            i13 = i8;
                            str3 = str;
                        }
                        i10 = i13;
                        canvas.restore();
                    }
                    i7 = i11 + 1;
                }
            }
            f6 += floatValue2;
            float f72 = f6;
            int i102 = -1;
            i7 = 0;
            while (i7 < size2) {
            }
        } else {
            bbh bbhVar11 = this.D;
            if (bbhVar11 == null || (obj = (Typeface) bbhVar11.e()) == null) {
                jbg q = this.s.q();
                if (q != null) {
                    Object obj2 = bccVar2.a;
                    Object obj3 = bccVar2.c;
                    Object obj4 = q.a;
                    bch bchVar = (bch) obj4;
                    bchVar.a = obj2;
                    bchVar.b = obj3;
                    Typeface typeface2 = (Typeface) q.e.get(obj4);
                    if (typeface2 == null) {
                        Object obj5 = bccVar2.a;
                        Object obj6 = (Typeface) q.b.get(obj5);
                        if (obj6 == null && (obj6 = bccVar2.d) == null) {
                            Object obj7 = q.d;
                            obj6 = Typeface.createFromAsset((AssetManager) q.c, "fonts/" + ((String) obj5) + ((String) obj7));
                            q.b.put(obj5, obj6);
                        }
                        String str4 = (String) bccVar2.c;
                        boolean contains = str4.contains("Italic");
                        boolean contains2 = str4.contains("Bold");
                        if (contains) {
                            if (contains2) {
                                i2 = 3;
                                typeface = (Typeface) obj6;
                                if (typeface.getStyle() != i2) {
                                    obj6 = Typeface.create(typeface, i2);
                                }
                                q.e.put(q.a, obj6);
                                obj = obj6;
                            } else {
                                contains2 = false;
                            }
                        }
                        if (contains) {
                            i2 = 2;
                        } else if (contains2) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        typeface = (Typeface) obj6;
                        if (typeface.getStyle() != i2) {
                        }
                        q.e.put(q.a, obj6);
                        obj = obj6;
                    } else {
                        obj = typeface2;
                    }
                } else {
                    obj = null;
                }
                if (obj == null) {
                    obj = bccVar2.d;
                }
            }
            if (obj != null) {
                String str5 = bcbVar.a;
                this.m.setTypeface((Typeface) obj);
                bbh bbhVar12 = this.C;
                if (bbhVar12 != null) {
                    f = ((Float) bbhVar12.e()).floatValue();
                } else {
                    f = bcbVar.c;
                }
                this.m.setTextSize(bfx.a() * f);
                this.n.setTypeface(this.m.getTypeface());
                this.n.setTextSize(this.m.getTextSize());
                float f8 = bcbVar.d / 10.0f;
                bbh bbhVar13 = this.B;
                if (bbhVar13 != null) {
                    floatValue = ((Float) bbhVar13.e()).floatValue();
                } else {
                    bbh bbhVar14 = this.A;
                    if (bbhVar14 != null) {
                        floatValue = ((Float) bbhVar14.e()).floatValue();
                    }
                    float a = ((f8 * bfx.a()) * f) / 100.0f;
                    List w2 = w(str5);
                    size = w2.size();
                    int i18 = -1;
                    i3 = 0;
                    while (i3 < size) {
                        String str6 = (String) w2.get(i3);
                        PointF pointF2 = bcbVar.l;
                        if (pointF2 == null) {
                            f2 = 0.0f;
                        } else {
                            f2 = pointF2.x;
                        }
                        int i19 = i3;
                        List t2 = t(str6, f2, bccVar2, 0.0f, a, false);
                        int i20 = 0;
                        while (i20 < t2.size()) {
                            bdt bdtVar2 = (bdt) t2.get(i20);
                            i18++;
                            canvas.save();
                            x(canvas, bcbVar, i18, bdtVar2.b);
                            String str7 = bdtVar2.a;
                            int i21 = 0;
                            while (i21 < str7.length()) {
                                int codePointAt = str7.codePointAt(i21);
                                int charCount = Character.charCount(codePointAt) + i21;
                                while (true) {
                                    if (charCount < str7.length()) {
                                        int codePointAt2 = str7.codePointAt(charCount);
                                        list = t2;
                                        if (Character.getType(codePointAt2) != 16 && Character.getType(codePointAt2) != 27 && Character.getType(codePointAt2) != 6 && Character.getType(codePointAt2) != 28 && Character.getType(codePointAt2) != 8 && Character.getType(codePointAt2) != 19) {
                                            break;
                                        }
                                        charCount += Character.charCount(codePointAt2);
                                        codePointAt = (codePointAt * 31) + codePointAt2;
                                        t2 = list;
                                    } else {
                                        list = t2;
                                        break;
                                    }
                                }
                                px pxVar = this.p;
                                bcc bccVar3 = bccVar2;
                                long j = codePointAt;
                                if (pxVar.a) {
                                    int i22 = pxVar.d;
                                    bccVar = bccVar3;
                                    long[] jArr = pxVar.b;
                                    list2 = w2;
                                    Object[] objArr = pxVar.c;
                                    i5 = size;
                                    i6 = i18;
                                    int i23 = 0;
                                    int i24 = 0;
                                    while (i24 < i22) {
                                        int i25 = i22;
                                        Object obj8 = objArr[i24];
                                        int i26 = i20;
                                        if (obj8 != py.a) {
                                            if (i24 != i23) {
                                                jArr[i23] = jArr[i24];
                                                objArr[i23] = obj8;
                                                objArr[i24] = null;
                                            }
                                            i23++;
                                        }
                                        i24++;
                                        i22 = i25;
                                        i20 = i26;
                                    }
                                    i4 = i20;
                                    pxVar.a = false;
                                    pxVar.d = i23;
                                } else {
                                    i4 = i20;
                                    bccVar = bccVar3;
                                    list2 = w2;
                                    i5 = size;
                                    i6 = i18;
                                }
                                if (qd.b(pxVar.b, pxVar.d, j) >= 0) {
                                    sb = (String) this.p.c(j);
                                } else {
                                    this.j.setLength(0);
                                    int i27 = i21;
                                    while (i27 < charCount) {
                                        int codePointAt3 = str7.codePointAt(i27);
                                        this.j.appendCodePoint(codePointAt3);
                                        i27 += Character.charCount(codePointAt3);
                                    }
                                    StringBuilder sb2 = this.j;
                                    px pxVar2 = this.p;
                                    sb = sb2.toString();
                                    pxVar2.f(j, sb);
                                }
                                i21 += sb.length();
                                if (bcbVar.j) {
                                    u(sb, this.m, canvas);
                                    u(sb, this.n, canvas);
                                } else {
                                    u(sb, this.n, canvas);
                                    u(sb, this.m, canvas);
                                }
                                canvas.translate(this.m.measureText(sb) + a, 0.0f);
                                t2 = list;
                                bccVar2 = bccVar;
                                w2 = list2;
                                size = i5;
                                i18 = i6;
                                i20 = i4;
                            }
                            canvas.restore();
                            i20++;
                            t2 = t2;
                        }
                        i3 = i19 + 1;
                    }
                }
                f8 += floatValue;
                float a2 = ((f8 * bfx.a()) * f) / 100.0f;
                List w22 = w(str5);
                size = w22.size();
                int i182 = -1;
                i3 = 0;
                while (i3 < size) {
                }
            }
        }
        canvas.restore();
    }
}
