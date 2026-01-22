package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    String f2735a;

    /* renamed from: b  reason: collision with root package name */
    private EnumC0025b f2736b;

    /* renamed from: c  reason: collision with root package name */
    private int f2737c;

    /* renamed from: d  reason: collision with root package name */
    private float f2738d;

    /* renamed from: e  reason: collision with root package name */
    private String f2739e;

    /* renamed from: f  reason: collision with root package name */
    boolean f2740f;

    /* renamed from: g  reason: collision with root package name */
    private int f2741g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2742a;

        static {
            int[] iArr = new int[EnumC0025b.values().length];
            f2742a = iArr;
            try {
                iArr[EnumC0025b.COLOR_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2742a[EnumC0025b.COLOR_DRAWABLE_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2742a[EnumC0025b.INT_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2742a[EnumC0025b.FLOAT_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2742a[EnumC0025b.STRING_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2742a[EnumC0025b.BOOLEAN_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2742a[EnumC0025b.DIMENSION_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: androidx.constraintlayout.widget.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public enum EnumC0025b {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE
    }

    public b(b bVar, Object obj) {
        this.f2735a = bVar.f2735a;
        this.f2736b = bVar.f2736b;
        d(obj);
    }

    public b(String str, EnumC0025b enumC0025b, Object obj) {
        this.f2735a = str;
        this.f2736b = enumC0025b;
        d(obj);
    }

    public static HashMap<String, b> a(HashMap<String, b> hashMap, View view) {
        HashMap<String, b> hashMap2 = new HashMap<>();
        Class<?> cls = view.getClass();
        for (String str : hashMap.keySet()) {
            b bVar = hashMap.get(str);
            try {
                hashMap2.put(str, str.equals("BackgroundColor") ? new b(bVar, Integer.valueOf(((ColorDrawable) view.getBackground()).getColor())) : new b(bVar, cls.getMethod("getMap" + str, new Class[0]).invoke(view, new Object[0])));
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                e10.printStackTrace();
            }
        }
        return hashMap2;
    }

    public static void b(Context context, XmlPullParser xmlPullParser, HashMap<String, b> hashMap) {
        EnumC0025b enumC0025b;
        Object string;
        int integer;
        float f10;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), k.f2860a3);
        int indexCount = obtainStyledAttributes.getIndexCount();
        String str = null;
        Object obj = null;
        EnumC0025b enumC0025b2 = null;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = obtainStyledAttributes.getIndex(i10);
            if (index == k.f2867b3) {
                str = obtainStyledAttributes.getString(index);
                if (str != null && str.length() > 0) {
                    str = Character.toUpperCase(str.charAt(0)) + str.substring(1);
                }
            } else if (index == k.f2874c3) {
                obj = Boolean.valueOf(obtainStyledAttributes.getBoolean(index, false));
                enumC0025b2 = EnumC0025b.BOOLEAN_TYPE;
            } else {
                if (index == k.f2888e3) {
                    enumC0025b = EnumC0025b.COLOR_TYPE;
                } else if (index == k.f2881d3) {
                    enumC0025b = EnumC0025b.COLOR_DRAWABLE_TYPE;
                } else {
                    if (index == k.f2916i3) {
                        enumC0025b = EnumC0025b.DIMENSION_TYPE;
                        f10 = TypedValue.applyDimension(1, obtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics());
                    } else if (index == k.f2895f3) {
                        enumC0025b = EnumC0025b.DIMENSION_TYPE;
                        f10 = obtainStyledAttributes.getDimension(index, 0.0f);
                    } else if (index == k.f2902g3) {
                        enumC0025b = EnumC0025b.FLOAT_TYPE;
                        f10 = obtainStyledAttributes.getFloat(index, Float.NaN);
                    } else if (index == k.f2909h3) {
                        enumC0025b = EnumC0025b.INT_TYPE;
                        integer = obtainStyledAttributes.getInteger(index, -1);
                        string = Integer.valueOf(integer);
                        Object obj2 = string;
                        enumC0025b2 = enumC0025b;
                        obj = obj2;
                    } else if (index == k.f2923j3) {
                        enumC0025b = EnumC0025b.STRING_TYPE;
                        string = obtainStyledAttributes.getString(index);
                        Object obj22 = string;
                        enumC0025b2 = enumC0025b;
                        obj = obj22;
                    }
                    string = Float.valueOf(f10);
                    Object obj222 = string;
                    enumC0025b2 = enumC0025b;
                    obj = obj222;
                }
                integer = obtainStyledAttributes.getColor(index, 0);
                string = Integer.valueOf(integer);
                Object obj2222 = string;
                enumC0025b2 = enumC0025b;
                obj = obj2222;
            }
        }
        if (str != null && obj != null) {
            hashMap.put(str, new b(str, enumC0025b2, obj));
        }
        obtainStyledAttributes.recycle();
    }

    public static void c(View view, HashMap<String, b> hashMap) {
        StringBuilder sb;
        Class<?> cls = view.getClass();
        for (String str : hashMap.keySet()) {
            b bVar = hashMap.get(str);
            String str2 = "set" + str;
            try {
            } catch (IllegalAccessException e10) {
                e = e10;
                sb = new StringBuilder();
                sb.append(" Custom Attribute \"");
                sb.append(str);
                sb.append("\" not found on ");
                sb.append(cls.getName());
                Log.e("TransitionLayout", sb.toString());
                e.printStackTrace();
            } catch (NoSuchMethodException e11) {
                Log.e("TransitionLayout", e11.getMessage());
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                StringBuilder sb2 = new StringBuilder();
                sb2.append(cls.getName());
                sb2.append(" must have a method ");
                sb2.append(str2);
                Log.e("TransitionLayout", sb2.toString());
            } catch (InvocationTargetException e12) {
                e = e12;
                sb = new StringBuilder();
                sb.append(" Custom Attribute \"");
                sb.append(str);
                sb.append("\" not found on ");
                sb.append(cls.getName());
                Log.e("TransitionLayout", sb.toString());
                e.printStackTrace();
            }
            switch (a.f2742a[bVar.f2736b.ordinal()]) {
                case 1:
                    cls.getMethod(str2, Integer.TYPE).invoke(view, Integer.valueOf(bVar.f2741g));
                    continue;
                case 2:
                    Method method = cls.getMethod(str2, Drawable.class);
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(bVar.f2741g);
                    method.invoke(view, colorDrawable);
                    continue;
                case 3:
                    cls.getMethod(str2, Integer.TYPE).invoke(view, Integer.valueOf(bVar.f2737c));
                    continue;
                case 4:
                    cls.getMethod(str2, Float.TYPE).invoke(view, Float.valueOf(bVar.f2738d));
                    continue;
                case 5:
                    cls.getMethod(str2, CharSequence.class).invoke(view, bVar.f2739e);
                    continue;
                case 6:
                    cls.getMethod(str2, Boolean.TYPE).invoke(view, Boolean.valueOf(bVar.f2740f));
                    continue;
                case 7:
                    cls.getMethod(str2, Float.TYPE).invoke(view, Float.valueOf(bVar.f2738d));
                    continue;
                default:
                    continue;
            }
            Log.e("TransitionLayout", e11.getMessage());
            Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
            StringBuilder sb22 = new StringBuilder();
            sb22.append(cls.getName());
            sb22.append(" must have a method ");
            sb22.append(str2);
            Log.e("TransitionLayout", sb22.toString());
        }
    }

    public void d(Object obj) {
        switch (a.f2742a[this.f2736b.ordinal()]) {
            case 1:
            case 2:
                this.f2741g = ((Integer) obj).intValue();
                return;
            case 3:
                this.f2737c = ((Integer) obj).intValue();
                return;
            case 4:
            case 7:
                this.f2738d = ((Float) obj).floatValue();
                return;
            case 5:
                this.f2739e = (String) obj;
                return;
            case 6:
                this.f2740f = ((Boolean) obj).booleanValue();
                return;
            default:
                return;
        }
    }
}
