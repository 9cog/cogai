package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.Selection;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: xf  reason: default package */
/* loaded from: classes.dex */
public class xf {
    public xf(xn xnVar) {
    }

    public static boolean d(Editable editable, KeyEvent keyEvent, boolean z) {
        zm[] zmVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (!o(selectionStart, selectionEnd) && (zmVarArr = (zm[]) editable.getSpans(selectionStart, selectionEnd, zm.class)) != null && (r2 = zmVarArr.length) > 0) {
                for (zm zmVar : zmVarArr) {
                    int spanStart = editable.getSpanStart(zmVar);
                    int spanEnd = editable.getSpanEnd(zmVar);
                    if (z) {
                        if (spanStart == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart && selectionStart < spanEnd) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                    } else {
                        if (spanEnd == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart) {
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0041, code lost:
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x006f, code lost:
        if (r11 != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x007c, code lost:
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x009f, code lost:
        if (r10 != (-1)) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean e(InputConnection inputConnection, Editable editable, int i, int i2, boolean z) {
        int min;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (!o(selectionStart, selectionEnd)) {
                if (z) {
                    int max = Math.max(i, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && max >= 0) {
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (max == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart < 0) {
                                    if (!z2) {
                                        selectionStart = 0;
                                    }
                                } else {
                                    char charAt = editable.charAt(selectionStart);
                                    if (z2) {
                                        break;
                                    } else if (!Character.isSurrogate(charAt)) {
                                        max--;
                                    } else if (Character.isHighSurrogate(charAt)) {
                                        break loop0;
                                    } else {
                                        z2 = true;
                                    }
                                }
                            }
                            max--;
                        }
                    }
                    selectionStart = -1;
                    int max2 = Math.max(i2, 0);
                    min = editable.length();
                    if (selectionEnd >= 0 && min >= selectionEnd && max2 >= 0) {
                        loop2: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (max2 != 0) {
                                    if (selectionEnd < min) {
                                        char charAt2 = editable.charAt(selectionEnd);
                                        if (z3) {
                                            break;
                                        } else if (!Character.isSurrogate(charAt2)) {
                                            selectionEnd++;
                                            max2--;
                                        } else if (Character.isLowSurrogate(charAt2)) {
                                            break loop2;
                                        } else {
                                            selectionEnd++;
                                            z3 = true;
                                        }
                                    }
                                } else {
                                    min = selectionEnd;
                                    break loop2;
                                }
                            }
                            selectionEnd++;
                            max2--;
                        }
                    }
                    min = -1;
                    if (selectionStart != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    min = Math.min(selectionEnd + i2, editable.length());
                }
                zm[] zmVarArr = (zm[]) editable.getSpans(selectionStart, min, zm.class);
                if (zmVarArr != null && (r11 = zmVarArr.length) > 0) {
                    for (zm zmVar : zmVarArr) {
                        int spanStart = editable.getSpanStart(zmVar);
                        int spanEnd = editable.getSpanEnd(zmVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    inputConnection.beginBatchEdit();
                    editable.delete(max3, min2);
                    inputConnection.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public static agm f(Context context, Class cls, String str) {
        ogo.e(context, "context");
        if (!ogy.v(str)) {
            if (!ogo.i(str, ":memory:")) {
                return new agm(context, cls, str);
            }
            throw new IllegalArgumentException("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
    }

    public static boolean g(String str, ofi ofiVar) {
        try {
            boolean booleanValue = ((Boolean) ofiVar.a()).booleanValue();
            if (!booleanValue) {
                Log.e("ReflectionGuard", str);
            }
            return booleanValue;
        } catch (ClassNotFoundException unused) {
            Log.e("ReflectionGuard", "ClassNotFound: ".concat(str));
            return false;
        } catch (NoSuchFieldException unused2) {
            Log.e("ReflectionGuard", "NoSuchField: ".concat(str));
            return false;
        } catch (NoSuchMethodException unused3) {
            Log.e("ReflectionGuard", "NoSuchMethod: ".concat(str));
            return false;
        }
    }

    public static boolean h(ofi ofiVar) {
        try {
            ofiVar.a();
            return true;
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
            return false;
        }
    }

    public static boolean i(Method method, Class cls) {
        ogo.e(method, "<this>");
        ogo.e(cls, "clazz");
        return method.getReturnType().equals(cls);
    }

    public static boolean j(Constructor constructor) {
        ogo.e(constructor, "<this>");
        return Modifier.isPublic(constructor.getModifiers());
    }

    public static boolean k(Field field) {
        ogo.e(field, "<this>");
        return Modifier.isPublic(field.getModifiers());
    }

    public static boolean l(Method method) {
        ogo.e(method, "<this>");
        return Modifier.isPublic(method.getModifiers());
    }

    public static aol m(aom aomVar, WindowLayoutInfo windowLayoutInfo) {
        aoj aojVar;
        aoi aoiVar;
        ogo.e(windowLayoutInfo, "info");
        List<FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        ogo.d(displayFeatures, "getDisplayFeatures(...)");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            aok aokVar = null;
            if (foldingFeature instanceof FoldingFeature) {
                ogo.b(foldingFeature);
                FoldingFeature foldingFeature2 = foldingFeature;
                ogo.e(foldingFeature2, "oemFeature");
                int type = foldingFeature2.getType();
                if (type != 1) {
                    if (type == 2) {
                        aojVar = aoj.b;
                    }
                } else {
                    aojVar = aoj.a;
                }
                int state = foldingFeature2.getState();
                if (state != 1) {
                    if (state == 2) {
                        aoiVar = aoi.b;
                    }
                } else {
                    aoiVar = aoi.a;
                }
                Rect bounds = foldingFeature2.getBounds();
                ogo.d(bounds, "getBounds(...)");
                ama amaVar = new ama(bounds);
                Rect a = aomVar.a();
                if ((amaVar.a() != 0 || amaVar.b() != 0) && ((amaVar.b() == a.width() || amaVar.a() == a.height()) && ((amaVar.b() >= a.width() || amaVar.a() >= a.height()) && (amaVar.b() != a.width() || amaVar.a() != a.height())))) {
                    Rect bounds2 = foldingFeature2.getBounds();
                    ogo.d(bounds2, "getBounds(...)");
                    aokVar = new aok(new ama(bounds2), aojVar, aoiVar);
                }
            }
            if (aokVar != null) {
                arrayList.add(aokVar);
            }
        }
        return new aol(arrayList);
    }

    public static aoe n(float f) {
        Float valueOf = Float.valueOf(f);
        String str = aof.a;
        ogo.d(str, "access$getTAG$cp(...)");
        ami amiVar = ami.a;
        alz alzVar = alz.a;
        ogo.e(str, "tag");
        ogo.e(amiVar, "verificationMode");
        amh amhVar = new amh(valueOf, str, amiVar, alzVar);
        boolean booleanValue = ((Boolean) new aod(f).a(amhVar.a)).booleanValue();
        amg amgVar = amhVar;
        if (!booleanValue) {
            amgVar = new amf(amhVar.a, amhVar.b, amhVar.c);
        }
        Object a = amgVar.a();
        ogo.b(a);
        float floatValue = ((Number) a).floatValue();
        return new aoe("ratio:" + floatValue, floatValue);
    }

    private static boolean o(int i, int i2) {
        if (i != -1 && i2 != -1 && i == i2) {
            return false;
        }
        return true;
    }

    public xn a() {
        throw null;
    }

    public xf() {
        this(new xn());
    }

    public void b(um umVar) {
    }

    public void c(um umVar) {
    }
}
