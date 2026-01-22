package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.xmlpull.v1.XmlPullParserException;
/* compiled from: PG */
/* renamed from: uj  reason: default package */
/* loaded from: classes.dex */
public final class uj {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    public static Typeface a(Context context, int i, TypedValue typedValue, int i2, ui uiVar, boolean z, boolean z2) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        Typeface b2 = b(context, resources, typedValue, i, i2, uiVar, z, z2);
        if (b2 == null && uiVar == null && !z2) {
            throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
        }
        return b2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x0216, code lost:
        if (r7.equals(r10) == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0229, code lost:
        if (r33 == null) goto L69;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01e3 A[Catch: IOException -> 0x040e, XmlPullParserException -> 0x041f, TryCatch #8 {IOException -> 0x040e, XmlPullParserException -> 0x041f, blocks: (B:16:0x003f, B:18:0x004b, B:19:0x004f, B:23:0x005a, B:24:0x0061, B:25:0x0062, B:27:0x0074, B:31:0x00ae, B:33:0x00b5, B:35:0x00bb, B:54:0x010a, B:56:0x0114, B:102:0x01e3, B:104:0x01ec, B:107:0x01f2, B:109:0x01f8, B:111:0x01fe, B:114:0x0205, B:116:0x0212, B:121:0x021d, B:123:0x0224, B:131:0x0231, B:133:0x0235, B:135:0x0243, B:137:0x0258, B:139:0x0264, B:141:0x026b, B:143:0x028a, B:196:0x03bb, B:145:0x0297, B:147:0x02ab, B:148:0x02b0, B:150:0x02be, B:151:0x02c9, B:152:0x02d0, B:153:0x02d1, B:155:0x02df, B:156:0x02ea, B:157:0x02f2, B:165:0x0312, B:167:0x0325, B:169:0x0334, B:168:0x032f, B:173:0x033f, B:136:0x024e, B:174:0x0340, B:192:0x03b0, B:193:0x03b4, B:188:0x03a4, B:36:0x00c0, B:40:0x00ce, B:58:0x0125, B:59:0x0128, B:60:0x0129, B:61:0x012e, B:63:0x0135, B:65:0x013c, B:67:0x0148, B:70:0x015c, B:74:0x016c, B:78:0x0178, B:81:0x0181, B:85:0x018a, B:89:0x019d, B:90:0x01a7, B:92:0x01ae, B:93:0x01b2, B:94:0x01be, B:95:0x01c5, B:98:0x01cc, B:99:0x01dd, B:199:0x03c7, B:205:0x03f8, B:208:0x0405, B:209:0x0409, B:203:0x03ee), top: B:234:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01f2 A[Catch: IOException -> 0x040e, XmlPullParserException -> 0x041f, TryCatch #8 {IOException -> 0x040e, XmlPullParserException -> 0x041f, blocks: (B:16:0x003f, B:18:0x004b, B:19:0x004f, B:23:0x005a, B:24:0x0061, B:25:0x0062, B:27:0x0074, B:31:0x00ae, B:33:0x00b5, B:35:0x00bb, B:54:0x010a, B:56:0x0114, B:102:0x01e3, B:104:0x01ec, B:107:0x01f2, B:109:0x01f8, B:111:0x01fe, B:114:0x0205, B:116:0x0212, B:121:0x021d, B:123:0x0224, B:131:0x0231, B:133:0x0235, B:135:0x0243, B:137:0x0258, B:139:0x0264, B:141:0x026b, B:143:0x028a, B:196:0x03bb, B:145:0x0297, B:147:0x02ab, B:148:0x02b0, B:150:0x02be, B:151:0x02c9, B:152:0x02d0, B:153:0x02d1, B:155:0x02df, B:156:0x02ea, B:157:0x02f2, B:165:0x0312, B:167:0x0325, B:169:0x0334, B:168:0x032f, B:173:0x033f, B:136:0x024e, B:174:0x0340, B:192:0x03b0, B:193:0x03b4, B:188:0x03a4, B:36:0x00c0, B:40:0x00ce, B:58:0x0125, B:59:0x0128, B:60:0x0129, B:61:0x012e, B:63:0x0135, B:65:0x013c, B:67:0x0148, B:70:0x015c, B:74:0x016c, B:78:0x0178, B:81:0x0181, B:85:0x018a, B:89:0x019d, B:90:0x01a7, B:92:0x01ae, B:93:0x01b2, B:94:0x01be, B:95:0x01c5, B:98:0x01cc, B:99:0x01dd, B:199:0x03c7, B:205:0x03f8, B:208:0x0405, B:209:0x0409, B:203:0x03ee), top: B:234:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:254:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Typeface b(Context context, Resources resources, TypedValue typedValue, int i, int i2, ui uiVar, boolean z, boolean z2) {
        Typeface typeface;
        Object obj;
        Typeface typeface2;
        FontFamily.Builder builder;
        Typeface typeface3;
        boolean z3;
        List L;
        Handler handler;
        Typeface typeface4;
        List arrayList;
        List list;
        if (typedValue.string != null) {
            String charSequence = typedValue.string.toString();
            if (!charSequence.startsWith("res/")) {
                if (uiVar != null) {
                    uiVar.c(-3);
                }
                return null;
            }
            Typeface typeface5 = (Typeface) uo.a.a(uo.a(resources, i, charSequence, typedValue.assetCookie, i2));
            if (typeface5 != null) {
                if (uiVar != null) {
                    uiVar.d(typeface5);
                }
                return typeface5;
            } else if (z2) {
                return null;
            } else {
                try {
                    if (charSequence.toLowerCase().endsWith(".xml")) {
                        XmlResourceParser xml = resources.getXml(i);
                        while (true) {
                            int next = xml.next();
                            if (next == 2) {
                                xml.require(2, null, "font-family");
                                if (xml.getName().equals("font-family")) {
                                    TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xml), tj.b);
                                    String string = obtainAttributes.getString(0);
                                    String string2 = obtainAttributes.getString(5);
                                    String string3 = obtainAttributes.getString(6);
                                    String string4 = obtainAttributes.getString(2);
                                    int resourceId = obtainAttributes.getResourceId(1, 0);
                                    int integer = obtainAttributes.getInteger(3, 1);
                                    int integer2 = obtainAttributes.getInteger(4, 500);
                                    String string5 = obtainAttributes.getString(7);
                                    obtainAttributes.recycle();
                                    if (string != null && string2 != null && string3 != null) {
                                        while (xml.next() != 3) {
                                            ta.A(xml);
                                        }
                                        if (resourceId == 0) {
                                            list = Collections.emptyList();
                                        } else {
                                            TypedArray obtainTypedArray = resources.obtainTypedArray(resourceId);
                                            try {
                                                if (obtainTypedArray.length() == 0) {
                                                    arrayList = Collections.emptyList();
                                                } else {
                                                    arrayList = new ArrayList();
                                                    if (obtainTypedArray.getType(0) == 1) {
                                                        for (int i3 = 0; i3 < obtainTypedArray.length(); i3++) {
                                                            int resourceId2 = obtainTypedArray.getResourceId(i3, 0);
                                                            if (resourceId2 != 0) {
                                                                arrayList.add(ta.z(resources.getStringArray(resourceId2)));
                                                            }
                                                        }
                                                    } else {
                                                        arrayList.add(ta.z(resources.getStringArray(resourceId)));
                                                    }
                                                }
                                                list = arrayList;
                                            } finally {
                                                obtainTypedArray.recycle();
                                            }
                                        }
                                        obj = new ue(new vc(string, string2, string3, list), string4 != null ? new vc(string, string2, string4, list) : null, integer, integer2, string5);
                                    } else {
                                        ArrayList arrayList2 = new ArrayList();
                                        while (xml.next() != 3) {
                                            if (xml.getEventType() == 2) {
                                                if (xml.getName().equals("font")) {
                                                    TypedArray obtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xml), tj.c);
                                                    int i4 = obtainAttributes2.getInt(true != obtainAttributes2.hasValue(8) ? 1 : 8, 400);
                                                    boolean z4 = obtainAttributes2.getInt(true != obtainAttributes2.hasValue(6) ? 2 : 6, 0) == 1;
                                                    int i5 = true != obtainAttributes2.hasValue(9) ? 3 : 9;
                                                    String string6 = obtainAttributes2.getString(true != obtainAttributes2.hasValue(7) ? 4 : 7);
                                                    int i6 = obtainAttributes2.getInt(i5, 0);
                                                    int i7 = true != obtainAttributes2.hasValue(5) ? 0 : 5;
                                                    int resourceId3 = obtainAttributes2.getResourceId(i7, 0);
                                                    obtainAttributes2.getString(i7);
                                                    obtainAttributes2.recycle();
                                                    while (xml.next() != 3) {
                                                        ta.A(xml);
                                                    }
                                                    arrayList2.add(new vh(i4, z4, string6, i6, resourceId3));
                                                } else {
                                                    ta.A(xml);
                                                }
                                            }
                                        }
                                        if (!arrayList2.isEmpty()) {
                                            obj = new bdx((vh[]) arrayList2.toArray(new vh[0]), (byte[]) null);
                                        }
                                    }
                                    if (obj != null) {
                                        Log.e("ResourcesCompat", "Failed to find font-family tag");
                                        if (uiVar != null) {
                                            uiVar.c(-3);
                                            return null;
                                        }
                                        return null;
                                    }
                                    int i8 = typedValue.assetCookie;
                                    if (obj instanceof ue) {
                                        ue ueVar = (ue) obj;
                                        String str = ueVar.e;
                                        if (str != null && !str.isEmpty()) {
                                            typeface3 = Typeface.create(str, 0);
                                            Typeface create = Typeface.create(Typeface.DEFAULT, 0);
                                            if (typeface3 != null) {
                                            }
                                        }
                                        typeface3 = null;
                                        if (typeface3 == null) {
                                            if (z) {
                                                z3 = ueVar.d == 0;
                                            }
                                            int i9 = z ? ueVar.c : -1;
                                            Handler e = ui.e();
                                            bdx bdxVar = new bdx(uiVar, (byte[]) null);
                                            vc vcVar = ueVar.b;
                                            if (vcVar != null) {
                                                L = ta.L(new Object[]{ueVar.a, vcVar});
                                            } else {
                                                L = ta.L(new Object[]{ueVar.a});
                                            }
                                            abs absVar = new abs(bdxVar, (Executor) new vk(e));
                                            if (z3) {
                                                if (L.size() <= 1) {
                                                    vc vcVar2 = (vc) L.get(0);
                                                    pz pzVar = vg.a;
                                                    String a2 = vg.a(wl.x(new Object[]{vcVar2}), i2);
                                                    Typeface typeface6 = (Typeface) vg.a.a(a2);
                                                    if (typeface6 != null) {
                                                        absVar.f(new kpr(typeface6));
                                                        typeface2 = typeface6;
                                                    } else {
                                                        if (i9 == -1) {
                                                            kpr b2 = vg.b(a2, context, wl.x(new Object[]{vcVar2}), i2);
                                                            absVar.f(b2);
                                                            typeface4 = b2.b;
                                                        } else {
                                                            try {
                                                                kpr kprVar = (kpr) wl.v(vg.b, new vd(a2, context, vcVar2, i2), i9);
                                                                absVar.f(kprVar);
                                                                typeface4 = kprVar.b;
                                                            } catch (InterruptedException unused) {
                                                                absVar.f(new kpr(-3, (byte[]) null));
                                                            }
                                                        }
                                                        typeface2 = typeface4;
                                                    }
                                                } else {
                                                    throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
                                                }
                                            } else {
                                                String a3 = vg.a(L, i2);
                                                Typeface typeface7 = (Typeface) vg.a.a(a3);
                                                if (typeface7 != null) {
                                                    absVar.f(new kpr(typeface7));
                                                    typeface2 = typeface7;
                                                } else {
                                                    vf vfVar = new vf(absVar, 1);
                                                    synchronized (vg.c) {
                                                        ArrayList arrayList3 = (ArrayList) vg.d.get(a3);
                                                        if (arrayList3 != null) {
                                                            arrayList3.add(vfVar);
                                                        } else {
                                                            ArrayList arrayList4 = new ArrayList();
                                                            arrayList4.add(vfVar);
                                                            vg.d.put(a3, arrayList4);
                                                            ve veVar = new ve(a3, context, L, i2);
                                                            ExecutorService executorService = vg.b;
                                                            vf vfVar2 = new vf(a3, 0);
                                                            if (Looper.myLooper() == null) {
                                                                handler = new Handler(Looper.getMainLooper());
                                                            } else {
                                                                handler = new Handler();
                                                            }
                                                            executorService.execute(new vm(handler, veVar, vfVar2));
                                                        }
                                                    }
                                                    typeface2 = null;
                                                }
                                            }
                                        } else {
                                            if (uiVar != null) {
                                                uiVar.d(typeface3);
                                            }
                                            return typeface3;
                                        }
                                    } else {
                                        try {
                                            Object obj2 = ((bdx) obj).a;
                                            int length = ((vh[]) obj2).length;
                                            builder = null;
                                            for (int i10 = 0; i10 < length; i10++) {
                                                vh vhVar = ((vh[]) obj2)[i10];
                                                try {
                                                    Font build = new Font.Builder(resources, vhVar.d).setWeight(vhVar.b).setSlant(vhVar.c ? 1 : 0).setTtcIndex(vhVar.a).setFontVariationSettings((String) vhVar.e).build();
                                                    if (builder == null) {
                                                        builder = new FontFamily.Builder(build);
                                                    } else {
                                                        builder.addFont(build);
                                                    }
                                                } catch (IOException unused2) {
                                                }
                                            }
                                        } catch (Exception e2) {
                                            Log.w("TypefaceCompatApi29Impl", "Font load failed", e2);
                                        }
                                        if (builder != null) {
                                            FontFamily build2 = builder.build();
                                            typeface2 = new Typeface.CustomFallbackBuilder(build2).setStyle(ta.J(build2, i2).getStyle()).build();
                                            if (uiVar != null) {
                                                if (typeface2 != null) {
                                                    uiVar.d(typeface2);
                                                } else {
                                                    uiVar.c(-3);
                                                }
                                            }
                                        }
                                        typeface2 = null;
                                        if (uiVar != null) {
                                        }
                                    }
                                    typeface3 = typeface2;
                                    if (typeface3 != null) {
                                        uo.a.b(uo.a(resources, i, charSequence, i8, i2), typeface3);
                                    }
                                    return typeface3;
                                }
                                ta.A(xml);
                                obj = null;
                                if (obj != null) {
                                }
                            } else if (next == 1) {
                                throw new XmlPullParserException("No start tag found");
                            }
                        }
                    } else {
                        int i11 = typedValue.assetCookie;
                        try {
                            Font build3 = new Font.Builder(resources, i).build();
                            typeface = new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build3).build()).setStyle(build3.getStyle()).build();
                        } catch (Exception e3) {
                            Log.w("TypefaceCompatApi29Impl", "Font load failed", e3);
                            typeface = null;
                        }
                        if (typeface != null) {
                            uo.a.b(uo.a(resources, i, charSequence, i11, i2), typeface);
                        }
                        if (uiVar != null) {
                            if (typeface != null) {
                                uiVar.d(typeface);
                            } else {
                                uiVar.c(-3);
                            }
                        }
                        return typeface;
                    }
                } catch (IOException e4) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(String.valueOf(charSequence)), e4);
                    if (uiVar == null) {
                        uiVar.c(-3);
                        return null;
                    }
                    return null;
                } catch (XmlPullParserException e5) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(String.valueOf(charSequence)), e5);
                    if (uiVar == null) {
                    }
                }
            }
        } else {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
    }
}
