package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.util.Xml;
/* compiled from: PG */
/* renamed from: kna  reason: default package */
/* loaded from: classes.dex */
public final class kna {
    public final ColorStateList a;
    public final String b;
    public final int c;
    public final int d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final ColorStateList i;
    public final float j;
    public Typeface k;
    private final int l;
    private boolean m = false;
    private boolean n = false;

    public kna(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, kmy.b);
        this.j = obtainStyledAttributes.getDimension(0, 0.0f);
        this.i = knj.l(context, obtainStyledAttributes, 3);
        knj.l(context, obtainStyledAttributes, 4);
        knj.l(context, obtainStyledAttributes, 5);
        this.c = obtainStyledAttributes.getInt(2, 0);
        this.d = obtainStyledAttributes.getInt(1, 1);
        int k = knj.k(obtainStyledAttributes, 12, 10);
        this.l = obtainStyledAttributes.getResourceId(k, 0);
        this.b = obtainStyledAttributes.getString(k);
        obtainStyledAttributes.getBoolean(14, false);
        this.a = knj.l(context, obtainStyledAttributes, 6);
        this.e = obtainStyledAttributes.getFloat(7, 0.0f);
        this.f = obtainStyledAttributes.getFloat(8, 0.0f);
        this.g = obtainStyledAttributes.getFloat(9, 0.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i, kmy.a);
        obtainStyledAttributes2.hasValue(0);
        this.h = obtainStyledAttributes2.getFloat(0, 0.0f);
        obtainStyledAttributes2.getString(knj.k(obtainStyledAttributes2, 3, 1));
        obtainStyledAttributes2.recycle();
    }

    private final void d() {
        Typeface typeface;
        String str;
        if (this.k == null && (str = this.b) != null) {
            this.k = Typeface.create(str, this.c);
        }
        if (this.k == null) {
            int i = this.d;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        this.k = Typeface.DEFAULT;
                        this.k = Typeface.create(this.k, this.c);
                    }
                    typeface = Typeface.MONOSPACE;
                } else {
                    typeface = Typeface.SERIF;
                }
            } else {
                typeface = Typeface.SANS_SERIF;
            }
            this.k = typeface;
            this.k = Typeface.create(this.k, this.c);
        }
    }

    public final Typeface a() {
        d();
        return this.k;
    }

    public final void b(Context context, knb knbVar) {
        int i;
        Typeface a;
        String str;
        Typeface create;
        if (!this.m) {
            int i2 = this.l;
            if (i2 != 0) {
                ThreadLocal threadLocal = uj.a;
                Typeface typeface = null;
                if (context.isRestricted()) {
                    a = null;
                } else {
                    a = uj.a(context, i2, new TypedValue(), 0, null, false, true);
                }
                if (a != null) {
                    this.k = a;
                } else {
                    if (!this.n) {
                        this.n = true;
                        int i3 = this.l;
                        Resources resources = context.getResources();
                        if (i3 != 0 && resources.getResourceTypeName(i3).equals("font")) {
                            try {
                                XmlResourceParser xml = resources.getXml(i3);
                                while (xml.getEventType() != 1) {
                                    if (xml.getEventType() == 2 && xml.getName().equals("font-family")) {
                                        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xml), tj.b);
                                        str = obtainAttributes.getString(7);
                                        obtainAttributes.recycle();
                                        break;
                                    }
                                    xml.next();
                                }
                            } catch (Throwable unused) {
                            }
                        }
                        str = null;
                        if (str != null && (create = Typeface.create(str, 0)) != Typeface.DEFAULT) {
                            typeface = Typeface.create(create, this.c);
                        }
                    }
                    if (typeface != null) {
                        this.k = typeface;
                    }
                }
                this.m = true;
            }
            d();
        }
        int i4 = this.l;
        if (i4 == 0) {
            this.m = true;
            i = 0;
        } else {
            i = i4;
        }
        if (!this.m) {
            try {
                kmz kmzVar = new kmz(this, knbVar);
                ThreadLocal threadLocal2 = uj.a;
                if (context.isRestricted()) {
                    kmzVar.c(-4);
                    return;
                } else {
                    uj.a(context, i, new TypedValue(), 0, kmzVar, false, false);
                    return;
                }
            } catch (Resources.NotFoundException unused2) {
                this.m = true;
                knbVar.c();
                return;
            } catch (Exception unused3) {
                this.m = true;
                knbVar.c();
                return;
            }
        }
        knbVar.b(this.k);
    }
}
