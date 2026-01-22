package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.libraries.barhopper.Barcode;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* compiled from: PG */
/* renamed from: sr  reason: default package */
/* loaded from: classes.dex */
public final class sr {
    public static final int[] a = {0, 4, 8};
    private static final SparseIntArray c;
    private static final SparseIntArray d;
    private final HashMap e = new HashMap();
    public final HashMap b = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        c = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        d = sparseIntArray2;
        int[] iArr = sv.a;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    public static int a(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        if (resourceId == -1) {
            return typedArray.getInt(i, -1);
        }
        return resourceId;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e(Object obj, TypedArray typedArray, int i, int i2) {
        int indexOf;
        int dimensionPixelSize;
        int i3 = typedArray.peekValue(i).type;
        boolean z = true;
        int i4 = 0;
        if (i3 != 3) {
            if (i3 != 5) {
                dimensionPixelSize = typedArray.getInt(i, 0);
                if (dimensionPixelSize != -4) {
                    if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                        z = false;
                    }
                } else {
                    i4 = -2;
                }
                if (!(obj instanceof sh)) {
                    sh shVar = (sh) obj;
                    if (i2 == 0) {
                        shVar.width = i4;
                        shVar.aa = z;
                        return;
                    }
                    shVar.height = i4;
                    shVar.ab = z;
                    return;
                } else if (obj instanceof sn) {
                    sn snVar = (sn) obj;
                    if (i2 == 0) {
                        snVar.d = i4;
                        snVar.an = z;
                        return;
                    }
                    snVar.e = i4;
                    snVar.ao = z;
                    return;
                } else if (obj instanceof sl) {
                    sl slVar = (sl) obj;
                    if (i2 == 0) {
                        slVar.b(23, i4);
                        slVar.d(80, z);
                        return;
                    }
                    slVar.b(21, i4);
                    slVar.d(81, z);
                    return;
                } else {
                    return;
                }
            }
            dimensionPixelSize = typedArray.getDimensionPixelSize(i, 0);
            z = false;
            i4 = dimensionPixelSize;
            if (!(obj instanceof sh)) {
            }
        } else {
            String string = typedArray.getString(i);
            if (string != null && (indexOf = string.indexOf(61)) > 0 && indexOf < string.length() - 1) {
                String substring = string.substring(0, indexOf);
                String substring2 = string.substring(indexOf + 1);
                if (substring2.length() > 0) {
                    String trim = substring.trim();
                    String trim2 = substring2.trim();
                    if ("ratio".equalsIgnoreCase(trim)) {
                        if (obj instanceof sh) {
                            sh shVar2 = (sh) obj;
                            if (i2 == 0) {
                                shVar2.width = 0;
                            } else {
                                shVar2.height = 0;
                            }
                            f(shVar2, trim2);
                        } else if (obj instanceof sn) {
                            ((sn) obj).A = trim2;
                        } else if (obj instanceof sl) {
                            ((sl) obj).c(5, trim2);
                        }
                    } else if ("weight".equalsIgnoreCase(trim)) {
                        try {
                            float parseFloat = Float.parseFloat(trim2);
                            if (obj instanceof sh) {
                                sh shVar3 = (sh) obj;
                                if (i2 == 0) {
                                    shVar3.width = 0;
                                    shVar3.L = parseFloat;
                                    return;
                                }
                                shVar3.height = 0;
                                shVar3.M = parseFloat;
                            } else if (obj instanceof sn) {
                                sn snVar2 = (sn) obj;
                                if (i2 == 0) {
                                    snVar2.d = 0;
                                    snVar2.W = parseFloat;
                                    return;
                                }
                                snVar2.e = 0;
                                snVar2.V = parseFloat;
                            } else if (obj instanceof sl) {
                                sl slVar2 = (sl) obj;
                                if (i2 == 0) {
                                    slVar2.b(23, 0);
                                    slVar2.a(39, parseFloat);
                                    return;
                                }
                                slVar2.b(21, 0);
                                slVar2.a(40, parseFloat);
                            }
                        } catch (NumberFormatException unused) {
                        }
                    } else if ("parent".equalsIgnoreCase(trim)) {
                        try {
                            float max = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(trim2)));
                            if (obj instanceof sh) {
                                sh shVar4 = (sh) obj;
                                if (i2 == 0) {
                                    shVar4.width = 0;
                                    shVar4.V = max;
                                    shVar4.P = 2;
                                    return;
                                }
                                shVar4.height = 0;
                                shVar4.W = max;
                                shVar4.Q = 2;
                            } else if (obj instanceof sn) {
                                sn snVar3 = (sn) obj;
                                if (i2 == 0) {
                                    snVar3.d = 0;
                                    snVar3.af = max;
                                    snVar3.Z = 2;
                                    return;
                                }
                                snVar3.e = 0;
                                snVar3.ag = max;
                                snVar3.aa = 2;
                            } else if (obj instanceof sl) {
                                sl slVar3 = (sl) obj;
                                if (i2 == 0) {
                                    slVar3.b(23, 0);
                                    slVar3.b(54, 2);
                                    return;
                                }
                                slVar3.b(21, 0);
                                slVar3.b(55, 2);
                            }
                        } catch (NumberFormatException unused2) {
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void f(sh shVar, String str) {
        int i;
        int i2 = -1;
        float f = Float.NaN;
        if (str != null) {
            int indexOf = str.indexOf(44);
            int length = str.length();
            int i3 = 0;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (!substring.equalsIgnoreCase("W")) {
                    if (substring.equalsIgnoreCase("H")) {
                        i3 = 1;
                    } else {
                        i3 = -1;
                    }
                }
                int i4 = i3;
                i3 = indexOf + 1;
                i = i4;
            } else {
                i = -1;
            }
            int indexOf2 = str.indexOf(58);
            if (indexOf2 >= 0 && indexOf2 < length - 1) {
                String substring2 = str.substring(i3, indexOf2);
                String substring3 = str.substring(indexOf2 + 1);
                if (substring2.length() > 0 && substring3.length() > 0) {
                    float parseFloat = Float.parseFloat(substring2);
                    float parseFloat2 = Float.parseFloat(substring3);
                    if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                        f = i == 1 ? Math.abs(parseFloat2 / parseFloat) : Math.abs(parseFloat / parseFloat2);
                    }
                }
                i2 = i;
            } else {
                String substring4 = str.substring(i3);
                if (substring4.length() > 0) {
                    f = Float.parseFloat(substring4);
                }
                i2 = i;
            }
            i2 = i;
        }
        shVar.I = str;
        shVar.J = f;
        shVar.K = i2;
    }

    public static final int[] g(View view, String str) {
        int length;
        int i;
        HashMap hashMap;
        String[] split = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            length = split.length;
            if (i2 >= length) {
                break;
            }
            String trim = split[i2].trim();
            Object obj = null;
            try {
                i = su.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i = 0;
            }
            if (i == 0) {
                i = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i == 0) {
                if (view.isInEditMode() && (view.getParent() instanceof ConstraintLayout)) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view.getParent();
                    if ((trim instanceof String) && (hashMap = constraintLayout.f) != null && hashMap.containsKey(trim)) {
                        obj = constraintLayout.f.get(trim);
                    }
                    if (obj != null && (obj instanceof Integer)) {
                        i = ((Integer) obj).intValue();
                    }
                }
                i = 0;
            }
            iArr[i3] = i;
            i2++;
            i3++;
        }
        if (i3 != length) {
            return Arrays.copyOf(iArr, i3);
        }
        return iArr;
    }

    private static void h(sm smVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        sl slVar = new sl();
        smVar.g = slVar;
        smVar.c.b = false;
        smVar.d.c = false;
        smVar.b.a = false;
        smVar.e.b = false;
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            switch (d.get(index)) {
                case 2:
                    slVar.b(2, typedArray.getDimensionPixelSize(index, smVar.d.K));
                    break;
                case 3:
                case 4:
                case Barcode.WIFI /* 9 */:
                case Barcode.GEO /* 10 */:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", j(index, "Unknown attribute 0x", c));
                    break;
                case Barcode.PRODUCT /* 5 */:
                    slVar.c(5, typedArray.getString(index));
                    break;
                case Barcode.SMS /* 6 */:
                    slVar.b(6, typedArray.getDimensionPixelOffset(index, smVar.d.E));
                    break;
                case Barcode.TEXT /* 7 */:
                    slVar.b(7, typedArray.getDimensionPixelOffset(index, smVar.d.F));
                    break;
                case 8:
                    slVar.b(8, typedArray.getDimensionPixelSize(index, smVar.d.L));
                    break;
                case Barcode.CALENDAR_EVENT /* 11 */:
                    slVar.b(11, typedArray.getDimensionPixelSize(index, smVar.d.R));
                    break;
                case Barcode.DRIVER_LICENSE /* 12 */:
                    slVar.b(12, typedArray.getDimensionPixelSize(index, smVar.d.S));
                    break;
                case Barcode.BOARDING_PASS /* 13 */:
                    slVar.b(13, typedArray.getDimensionPixelSize(index, smVar.d.O));
                    break;
                case 14:
                    slVar.b(14, typedArray.getDimensionPixelSize(index, smVar.d.Q));
                    break;
                case 15:
                    slVar.b(15, typedArray.getDimensionPixelSize(index, smVar.d.T));
                    break;
                case 16:
                    slVar.b(16, typedArray.getDimensionPixelSize(index, smVar.d.P));
                    break;
                case 17:
                    slVar.b(17, typedArray.getDimensionPixelOffset(index, smVar.d.f));
                    break;
                case 18:
                    slVar.b(18, typedArray.getDimensionPixelOffset(index, smVar.d.g));
                    break;
                case 19:
                    slVar.a(19, typedArray.getFloat(index, smVar.d.h));
                    break;
                case 20:
                    slVar.a(20, typedArray.getFloat(index, smVar.d.y));
                    break;
                case 21:
                    slVar.b(21, typedArray.getLayoutDimension(index, smVar.d.e));
                    break;
                case 22:
                    slVar.b(22, a[typedArray.getInt(index, smVar.b.b)]);
                    break;
                case 23:
                    slVar.b(23, typedArray.getLayoutDimension(index, smVar.d.d));
                    break;
                case 24:
                    slVar.b(24, typedArray.getDimensionPixelSize(index, smVar.d.H));
                    break;
                case 27:
                    slVar.b(27, typedArray.getInt(index, smVar.d.G));
                    break;
                case 28:
                    slVar.b(28, typedArray.getDimensionPixelSize(index, smVar.d.I));
                    break;
                case 31:
                    slVar.b(31, typedArray.getDimensionPixelSize(index, smVar.d.M));
                    break;
                case 34:
                    slVar.b(34, typedArray.getDimensionPixelSize(index, smVar.d.J));
                    break;
                case 37:
                    slVar.a(37, typedArray.getFloat(index, smVar.d.z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, smVar.a);
                    smVar.a = resourceId;
                    slVar.b(38, resourceId);
                    break;
                case 39:
                    slVar.a(39, typedArray.getFloat(index, smVar.d.W));
                    break;
                case 40:
                    slVar.a(40, typedArray.getFloat(index, smVar.d.V));
                    break;
                case 41:
                    slVar.b(41, typedArray.getInt(index, smVar.d.X));
                    break;
                case 42:
                    slVar.b(42, typedArray.getInt(index, smVar.d.Y));
                    break;
                case 43:
                    slVar.a(43, typedArray.getFloat(index, smVar.b.d));
                    break;
                case 44:
                    slVar.d(44, true);
                    slVar.a(44, typedArray.getDimension(index, smVar.e.o));
                    break;
                case 45:
                    slVar.a(45, typedArray.getFloat(index, smVar.e.d));
                    break;
                case 46:
                    slVar.a(46, typedArray.getFloat(index, smVar.e.e));
                    break;
                case 47:
                    slVar.a(47, typedArray.getFloat(index, smVar.e.f));
                    break;
                case 48:
                    slVar.a(48, typedArray.getFloat(index, smVar.e.g));
                    break;
                case 49:
                    slVar.a(49, typedArray.getDimension(index, smVar.e.h));
                    break;
                case 50:
                    slVar.a(50, typedArray.getDimension(index, smVar.e.i));
                    break;
                case 51:
                    slVar.a(51, typedArray.getDimension(index, smVar.e.k));
                    break;
                case 52:
                    slVar.a(52, typedArray.getDimension(index, smVar.e.l));
                    break;
                case 53:
                    slVar.a(53, typedArray.getDimension(index, smVar.e.m));
                    break;
                case 54:
                    slVar.b(54, typedArray.getInt(index, smVar.d.Z));
                    break;
                case 55:
                    slVar.b(55, typedArray.getInt(index, smVar.d.aa));
                    break;
                case 56:
                    slVar.b(56, typedArray.getDimensionPixelSize(index, smVar.d.ab));
                    break;
                case 57:
                    slVar.b(57, typedArray.getDimensionPixelSize(index, smVar.d.ac));
                    break;
                case 58:
                    slVar.b(58, typedArray.getDimensionPixelSize(index, smVar.d.ad));
                    break;
                case 59:
                    slVar.b(59, typedArray.getDimensionPixelSize(index, smVar.d.ae));
                    break;
                case 60:
                    slVar.a(60, typedArray.getFloat(index, smVar.e.c));
                    break;
                case 62:
                    slVar.b(62, typedArray.getDimensionPixelSize(index, smVar.d.C));
                    break;
                case 63:
                    slVar.a(63, typedArray.getFloat(index, smVar.d.D));
                    break;
                case 64:
                    slVar.b(64, a(typedArray, index, smVar.c.c));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        slVar.c(65, typedArray.getString(index));
                        break;
                    } else {
                        slVar.c(65, re.a[typedArray.getInteger(index, 0)]);
                        break;
                    }
                case 66:
                    slVar.b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    slVar.a(67, typedArray.getFloat(index, smVar.c.j));
                    break;
                case 68:
                    slVar.a(68, typedArray.getFloat(index, smVar.b.e));
                    break;
                case 69:
                    slVar.a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    slVar.a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    slVar.b(72, typedArray.getInt(index, smVar.d.ah));
                    break;
                case 73:
                    slVar.b(73, typedArray.getDimensionPixelSize(index, smVar.d.ai));
                    break;
                case 74:
                    slVar.c(74, typedArray.getString(index));
                    break;
                case 75:
                    slVar.d(75, typedArray.getBoolean(index, smVar.d.ap));
                    break;
                case 76:
                    slVar.b(76, typedArray.getInt(index, smVar.c.f));
                    break;
                case 77:
                    slVar.c(77, typedArray.getString(index));
                    break;
                case 78:
                    slVar.b(78, typedArray.getInt(index, smVar.b.c));
                    break;
                case 79:
                    slVar.a(79, typedArray.getFloat(index, smVar.c.h));
                    break;
                case 80:
                    slVar.d(80, typedArray.getBoolean(index, smVar.d.an));
                    break;
                case 81:
                    slVar.d(81, typedArray.getBoolean(index, smVar.d.ao));
                    break;
                case 82:
                    slVar.b(82, typedArray.getInteger(index, smVar.c.d));
                    break;
                case 83:
                    slVar.b(83, a(typedArray, index, smVar.e.j));
                    break;
                case 84:
                    slVar.b(84, typedArray.getInteger(index, smVar.c.l));
                    break;
                case 85:
                    slVar.a(85, typedArray.getFloat(index, smVar.c.k));
                    break;
                case 86:
                    TypedValue peekValue = typedArray.peekValue(index);
                    if (peekValue.type == 1) {
                        smVar.c.o = typedArray.getResourceId(index, -1);
                        slVar.b(89, smVar.c.o);
                        so soVar = smVar.c;
                        if (soVar.o != -1) {
                            soVar.n = -2;
                            slVar.b(88, -2);
                            break;
                        } else {
                            break;
                        }
                    } else if (peekValue.type == 3) {
                        smVar.c.m = typedArray.getString(index);
                        slVar.c(90, smVar.c.m);
                        if (smVar.c.m.indexOf("/") > 0) {
                            smVar.c.o = typedArray.getResourceId(index, -1);
                            slVar.b(89, smVar.c.o);
                            smVar.c.n = -2;
                            slVar.b(88, -2);
                            break;
                        } else {
                            smVar.c.n = -1;
                            slVar.b(88, -1);
                            break;
                        }
                    } else {
                        so soVar2 = smVar.c;
                        soVar2.n = typedArray.getInteger(index, soVar2.o);
                        slVar.b(88, smVar.c.n);
                        break;
                    }
                case 87:
                    Log.w("ConstraintSet", j(index, "unused attribute 0x", c));
                    break;
                case 93:
                    slVar.b(93, typedArray.getDimensionPixelSize(index, smVar.d.N));
                    break;
                case 94:
                    slVar.b(94, typedArray.getDimensionPixelSize(index, smVar.d.U));
                    break;
                case 95:
                    e(slVar, typedArray, index, 0);
                    break;
                case 96:
                    e(slVar, typedArray, index, 1);
                    break;
                case 97:
                    slVar.b(97, typedArray.getInt(index, smVar.d.aq));
                    break;
                case 98:
                    if (typedArray.peekValue(index).type == 3) {
                        typedArray.getString(index);
                        break;
                    } else {
                        smVar.a = typedArray.getResourceId(index, smVar.a);
                        break;
                    }
                case 99:
                    slVar.d(99, typedArray.getBoolean(index, smVar.d.i));
                    break;
            }
        }
    }

    private static final sm i(Context context, AttributeSet attributeSet, boolean z) {
        int[] iArr;
        sm smVar = new sm();
        if (z) {
            iArr = sv.c;
        } else {
            iArr = sv.a;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        if (z) {
            h(smVar, obtainStyledAttributes);
        } else {
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index != 1 && index != 23 && index != 24) {
                    smVar.c.b = true;
                    smVar.d.c = true;
                    smVar.b.a = true;
                    smVar.e.b = true;
                }
                SparseIntArray sparseIntArray = c;
                switch (sparseIntArray.get(index)) {
                    case 1:
                        sn snVar = smVar.d;
                        snVar.r = a(obtainStyledAttributes, index, snVar.r);
                        break;
                    case 2:
                        sn snVar2 = smVar.d;
                        snVar2.K = obtainStyledAttributes.getDimensionPixelSize(index, snVar2.K);
                        break;
                    case 3:
                        sn snVar3 = smVar.d;
                        snVar3.q = a(obtainStyledAttributes, index, snVar3.q);
                        break;
                    case 4:
                        sn snVar4 = smVar.d;
                        snVar4.p = a(obtainStyledAttributes, index, snVar4.p);
                        break;
                    case Barcode.PRODUCT /* 5 */:
                        smVar.d.A = obtainStyledAttributes.getString(index);
                        break;
                    case Barcode.SMS /* 6 */:
                        sn snVar5 = smVar.d;
                        snVar5.E = obtainStyledAttributes.getDimensionPixelOffset(index, snVar5.E);
                        break;
                    case Barcode.TEXT /* 7 */:
                        sn snVar6 = smVar.d;
                        snVar6.F = obtainStyledAttributes.getDimensionPixelOffset(index, snVar6.F);
                        break;
                    case 8:
                        sn snVar7 = smVar.d;
                        snVar7.L = obtainStyledAttributes.getDimensionPixelSize(index, snVar7.L);
                        break;
                    case Barcode.WIFI /* 9 */:
                        sn snVar8 = smVar.d;
                        snVar8.x = a(obtainStyledAttributes, index, snVar8.x);
                        break;
                    case Barcode.GEO /* 10 */:
                        sn snVar9 = smVar.d;
                        snVar9.w = a(obtainStyledAttributes, index, snVar9.w);
                        break;
                    case Barcode.CALENDAR_EVENT /* 11 */:
                        sn snVar10 = smVar.d;
                        snVar10.R = obtainStyledAttributes.getDimensionPixelSize(index, snVar10.R);
                        break;
                    case Barcode.DRIVER_LICENSE /* 12 */:
                        sn snVar11 = smVar.d;
                        snVar11.S = obtainStyledAttributes.getDimensionPixelSize(index, snVar11.S);
                        break;
                    case Barcode.BOARDING_PASS /* 13 */:
                        sn snVar12 = smVar.d;
                        snVar12.O = obtainStyledAttributes.getDimensionPixelSize(index, snVar12.O);
                        break;
                    case 14:
                        sn snVar13 = smVar.d;
                        snVar13.Q = obtainStyledAttributes.getDimensionPixelSize(index, snVar13.Q);
                        break;
                    case 15:
                        sn snVar14 = smVar.d;
                        snVar14.T = obtainStyledAttributes.getDimensionPixelSize(index, snVar14.T);
                        break;
                    case 16:
                        sn snVar15 = smVar.d;
                        snVar15.P = obtainStyledAttributes.getDimensionPixelSize(index, snVar15.P);
                        break;
                    case 17:
                        sn snVar16 = smVar.d;
                        snVar16.f = obtainStyledAttributes.getDimensionPixelOffset(index, snVar16.f);
                        break;
                    case 18:
                        sn snVar17 = smVar.d;
                        snVar17.g = obtainStyledAttributes.getDimensionPixelOffset(index, snVar17.g);
                        break;
                    case 19:
                        sn snVar18 = smVar.d;
                        snVar18.h = obtainStyledAttributes.getFloat(index, snVar18.h);
                        break;
                    case 20:
                        sn snVar19 = smVar.d;
                        snVar19.y = obtainStyledAttributes.getFloat(index, snVar19.y);
                        break;
                    case 21:
                        sn snVar20 = smVar.d;
                        snVar20.e = obtainStyledAttributes.getLayoutDimension(index, snVar20.e);
                        break;
                    case 22:
                        sp spVar = smVar.b;
                        spVar.b = obtainStyledAttributes.getInt(index, spVar.b);
                        sp spVar2 = smVar.b;
                        spVar2.b = a[spVar2.b];
                        break;
                    case 23:
                        sn snVar21 = smVar.d;
                        snVar21.d = obtainStyledAttributes.getLayoutDimension(index, snVar21.d);
                        break;
                    case 24:
                        sn snVar22 = smVar.d;
                        snVar22.H = obtainStyledAttributes.getDimensionPixelSize(index, snVar22.H);
                        break;
                    case 25:
                        sn snVar23 = smVar.d;
                        snVar23.j = a(obtainStyledAttributes, index, snVar23.j);
                        break;
                    case 26:
                        sn snVar24 = smVar.d;
                        snVar24.k = a(obtainStyledAttributes, index, snVar24.k);
                        break;
                    case 27:
                        sn snVar25 = smVar.d;
                        snVar25.G = obtainStyledAttributes.getInt(index, snVar25.G);
                        break;
                    case 28:
                        sn snVar26 = smVar.d;
                        snVar26.I = obtainStyledAttributes.getDimensionPixelSize(index, snVar26.I);
                        break;
                    case 29:
                        sn snVar27 = smVar.d;
                        snVar27.l = a(obtainStyledAttributes, index, snVar27.l);
                        break;
                    case 30:
                        sn snVar28 = smVar.d;
                        snVar28.m = a(obtainStyledAttributes, index, snVar28.m);
                        break;
                    case 31:
                        sn snVar29 = smVar.d;
                        snVar29.M = obtainStyledAttributes.getDimensionPixelSize(index, snVar29.M);
                        break;
                    case 32:
                        sn snVar30 = smVar.d;
                        snVar30.u = a(obtainStyledAttributes, index, snVar30.u);
                        break;
                    case 33:
                        sn snVar31 = smVar.d;
                        snVar31.v = a(obtainStyledAttributes, index, snVar31.v);
                        break;
                    case 34:
                        sn snVar32 = smVar.d;
                        snVar32.J = obtainStyledAttributes.getDimensionPixelSize(index, snVar32.J);
                        break;
                    case 35:
                        sn snVar33 = smVar.d;
                        snVar33.o = a(obtainStyledAttributes, index, snVar33.o);
                        break;
                    case 36:
                        sn snVar34 = smVar.d;
                        snVar34.n = a(obtainStyledAttributes, index, snVar34.n);
                        break;
                    case 37:
                        sn snVar35 = smVar.d;
                        snVar35.z = obtainStyledAttributes.getFloat(index, snVar35.z);
                        break;
                    case 38:
                        smVar.a = obtainStyledAttributes.getResourceId(index, smVar.a);
                        break;
                    case 39:
                        sn snVar36 = smVar.d;
                        snVar36.W = obtainStyledAttributes.getFloat(index, snVar36.W);
                        break;
                    case 40:
                        sn snVar37 = smVar.d;
                        snVar37.V = obtainStyledAttributes.getFloat(index, snVar37.V);
                        break;
                    case 41:
                        sn snVar38 = smVar.d;
                        snVar38.X = obtainStyledAttributes.getInt(index, snVar38.X);
                        break;
                    case 42:
                        sn snVar39 = smVar.d;
                        snVar39.Y = obtainStyledAttributes.getInt(index, snVar39.Y);
                        break;
                    case 43:
                        sp spVar3 = smVar.b;
                        spVar3.d = obtainStyledAttributes.getFloat(index, spVar3.d);
                        break;
                    case 44:
                        sq sqVar = smVar.e;
                        sqVar.n = true;
                        sqVar.o = obtainStyledAttributes.getDimension(index, sqVar.o);
                        break;
                    case 45:
                        sq sqVar2 = smVar.e;
                        sqVar2.d = obtainStyledAttributes.getFloat(index, sqVar2.d);
                        break;
                    case 46:
                        sq sqVar3 = smVar.e;
                        sqVar3.e = obtainStyledAttributes.getFloat(index, sqVar3.e);
                        break;
                    case 47:
                        sq sqVar4 = smVar.e;
                        sqVar4.f = obtainStyledAttributes.getFloat(index, sqVar4.f);
                        break;
                    case 48:
                        sq sqVar5 = smVar.e;
                        sqVar5.g = obtainStyledAttributes.getFloat(index, sqVar5.g);
                        break;
                    case 49:
                        sq sqVar6 = smVar.e;
                        sqVar6.h = obtainStyledAttributes.getDimension(index, sqVar6.h);
                        break;
                    case 50:
                        sq sqVar7 = smVar.e;
                        sqVar7.i = obtainStyledAttributes.getDimension(index, sqVar7.i);
                        break;
                    case 51:
                        sq sqVar8 = smVar.e;
                        sqVar8.k = obtainStyledAttributes.getDimension(index, sqVar8.k);
                        break;
                    case 52:
                        sq sqVar9 = smVar.e;
                        sqVar9.l = obtainStyledAttributes.getDimension(index, sqVar9.l);
                        break;
                    case 53:
                        sq sqVar10 = smVar.e;
                        sqVar10.m = obtainStyledAttributes.getDimension(index, sqVar10.m);
                        break;
                    case 54:
                        sn snVar40 = smVar.d;
                        snVar40.Z = obtainStyledAttributes.getInt(index, snVar40.Z);
                        break;
                    case 55:
                        sn snVar41 = smVar.d;
                        snVar41.aa = obtainStyledAttributes.getInt(index, snVar41.aa);
                        break;
                    case 56:
                        sn snVar42 = smVar.d;
                        snVar42.ab = obtainStyledAttributes.getDimensionPixelSize(index, snVar42.ab);
                        break;
                    case 57:
                        sn snVar43 = smVar.d;
                        snVar43.ac = obtainStyledAttributes.getDimensionPixelSize(index, snVar43.ac);
                        break;
                    case 58:
                        sn snVar44 = smVar.d;
                        snVar44.ad = obtainStyledAttributes.getDimensionPixelSize(index, snVar44.ad);
                        break;
                    case 59:
                        sn snVar45 = smVar.d;
                        snVar45.ae = obtainStyledAttributes.getDimensionPixelSize(index, snVar45.ae);
                        break;
                    case 60:
                        sq sqVar11 = smVar.e;
                        sqVar11.c = obtainStyledAttributes.getFloat(index, sqVar11.c);
                        break;
                    case 61:
                        sn snVar46 = smVar.d;
                        snVar46.B = a(obtainStyledAttributes, index, snVar46.B);
                        break;
                    case 62:
                        sn snVar47 = smVar.d;
                        snVar47.C = obtainStyledAttributes.getDimensionPixelSize(index, snVar47.C);
                        break;
                    case 63:
                        sn snVar48 = smVar.d;
                        snVar48.D = obtainStyledAttributes.getFloat(index, snVar48.D);
                        break;
                    case 64:
                        so soVar = smVar.c;
                        soVar.c = a(obtainStyledAttributes, index, soVar.c);
                        break;
                    case 65:
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            smVar.c.e = obtainStyledAttributes.getString(index);
                            break;
                        } else {
                            smVar.c.e = re.a[obtainStyledAttributes.getInteger(index, 0)];
                            break;
                        }
                    case 66:
                        smVar.c.g = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 67:
                        so soVar2 = smVar.c;
                        soVar2.j = obtainStyledAttributes.getFloat(index, soVar2.j);
                        break;
                    case 68:
                        sp spVar4 = smVar.b;
                        spVar4.e = obtainStyledAttributes.getFloat(index, spVar4.e);
                        break;
                    case 69:
                        smVar.d.af = obtainStyledAttributes.getFloat(index, 1.0f);
                        break;
                    case 70:
                        smVar.d.ag = obtainStyledAttributes.getFloat(index, 1.0f);
                        break;
                    case 71:
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        sn snVar49 = smVar.d;
                        snVar49.ah = obtainStyledAttributes.getInt(index, snVar49.ah);
                        break;
                    case 73:
                        sn snVar50 = smVar.d;
                        snVar50.ai = obtainStyledAttributes.getDimensionPixelSize(index, snVar50.ai);
                        break;
                    case 74:
                        smVar.d.al = obtainStyledAttributes.getString(index);
                        break;
                    case 75:
                        sn snVar51 = smVar.d;
                        snVar51.ap = obtainStyledAttributes.getBoolean(index, snVar51.ap);
                        break;
                    case 76:
                        so soVar3 = smVar.c;
                        soVar3.f = obtainStyledAttributes.getInt(index, soVar3.f);
                        break;
                    case 77:
                        smVar.d.am = obtainStyledAttributes.getString(index);
                        break;
                    case 78:
                        sp spVar5 = smVar.b;
                        spVar5.c = obtainStyledAttributes.getInt(index, spVar5.c);
                        break;
                    case 79:
                        so soVar4 = smVar.c;
                        soVar4.h = obtainStyledAttributes.getFloat(index, soVar4.h);
                        break;
                    case 80:
                        sn snVar52 = smVar.d;
                        snVar52.an = obtainStyledAttributes.getBoolean(index, snVar52.an);
                        break;
                    case 81:
                        sn snVar53 = smVar.d;
                        snVar53.ao = obtainStyledAttributes.getBoolean(index, snVar53.ao);
                        break;
                    case 82:
                        so soVar5 = smVar.c;
                        soVar5.d = obtainStyledAttributes.getInteger(index, soVar5.d);
                        break;
                    case 83:
                        sq sqVar12 = smVar.e;
                        sqVar12.j = a(obtainStyledAttributes, index, sqVar12.j);
                        break;
                    case 84:
                        so soVar6 = smVar.c;
                        soVar6.l = obtainStyledAttributes.getInteger(index, soVar6.l);
                        break;
                    case 85:
                        so soVar7 = smVar.c;
                        soVar7.k = obtainStyledAttributes.getFloat(index, soVar7.k);
                        break;
                    case 86:
                        TypedValue peekValue = obtainStyledAttributes.peekValue(index);
                        if (peekValue.type == 1) {
                            smVar.c.o = obtainStyledAttributes.getResourceId(index, -1);
                            so soVar8 = smVar.c;
                            if (soVar8.o != -1) {
                                soVar8.n = -2;
                                break;
                            } else {
                                break;
                            }
                        } else if (peekValue.type == 3) {
                            smVar.c.m = obtainStyledAttributes.getString(index);
                            if (smVar.c.m.indexOf("/") > 0) {
                                smVar.c.o = obtainStyledAttributes.getResourceId(index, -1);
                                smVar.c.n = -2;
                                break;
                            } else {
                                smVar.c.n = -1;
                                break;
                            }
                        } else {
                            so soVar9 = smVar.c;
                            soVar9.n = obtainStyledAttributes.getInteger(index, soVar9.o);
                            break;
                        }
                    case 87:
                        Log.w("ConstraintSet", j(index, "unused attribute 0x", sparseIntArray));
                        break;
                    case 88:
                    case 89:
                    case 90:
                    default:
                        Log.w("ConstraintSet", j(index, "Unknown attribute 0x", sparseIntArray));
                        break;
                    case 91:
                        sn snVar54 = smVar.d;
                        snVar54.s = a(obtainStyledAttributes, index, snVar54.s);
                        break;
                    case 92:
                        sn snVar55 = smVar.d;
                        snVar55.t = a(obtainStyledAttributes, index, snVar55.t);
                        break;
                    case 93:
                        sn snVar56 = smVar.d;
                        snVar56.N = obtainStyledAttributes.getDimensionPixelSize(index, snVar56.N);
                        break;
                    case 94:
                        sn snVar57 = smVar.d;
                        snVar57.U = obtainStyledAttributes.getDimensionPixelSize(index, snVar57.U);
                        break;
                    case 95:
                        e(smVar.d, obtainStyledAttributes, index, 0);
                        break;
                    case 96:
                        e(smVar.d, obtainStyledAttributes, index, 1);
                        break;
                    case 97:
                        sn snVar58 = smVar.d;
                        snVar58.aq = obtainStyledAttributes.getInt(index, snVar58.aq);
                        break;
                }
            }
            sn snVar59 = smVar.d;
            if (snVar59.al != null) {
                snVar59.ak = null;
            }
        }
        obtainStyledAttributes.recycle();
        return smVar;
    }

    private static /* synthetic */ String j(int i, String str, SparseIntArray sparseIntArray) {
        return str + Integer.toHexString(i) + "   " + sparseIntArray.get(i);
    }

    public final void b(Context context, int i) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        sr srVar = this;
        ConstraintLayout constraintLayout3 = (ConstraintLayout) LayoutInflater.from(context).inflate(i, (ViewGroup) null);
        int childCount = constraintLayout3.getChildCount();
        srVar.b.clear();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = constraintLayout3.getChildAt(i2);
            sh shVar = (sh) childAt.getLayoutParams();
            int id = childAt.getId();
            if (id != -1) {
                HashMap hashMap = srVar.b;
                Integer valueOf = Integer.valueOf(id);
                if (!hashMap.containsKey(valueOf)) {
                    srVar.b.put(valueOf, new sm());
                }
                sm smVar = (sm) srVar.b.get(valueOf);
                if (smVar == null) {
                    constraintLayout = constraintLayout3;
                } else {
                    HashMap hashMap2 = srVar.e;
                    HashMap hashMap3 = new HashMap();
                    Class<?> cls = childAt.getClass();
                    for (String str : hashMap2.keySet()) {
                        se seVar = (se) hashMap2.get(str);
                        try {
                            if (str.equals("BackgroundColor")) {
                                constraintLayout2 = constraintLayout3;
                                try {
                                    hashMap3.put(str, new se(seVar, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                                } catch (IllegalAccessException e) {
                                    e = e;
                                    Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e);
                                    constraintLayout3 = constraintLayout2;
                                } catch (NoSuchMethodException e2) {
                                    e = e2;
                                    Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e);
                                    constraintLayout3 = constraintLayout2;
                                } catch (InvocationTargetException e3) {
                                    e = e3;
                                    Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e);
                                    constraintLayout3 = constraintLayout2;
                                }
                            } else {
                                constraintLayout2 = constraintLayout3;
                                hashMap3.put(str, new se(seVar, cls.getMethod(a.aq(str, "getMap"), null).invoke(childAt, null)));
                            }
                        } catch (IllegalAccessException e4) {
                            e = e4;
                            constraintLayout2 = constraintLayout3;
                        } catch (NoSuchMethodException e5) {
                            e = e5;
                            constraintLayout2 = constraintLayout3;
                        } catch (InvocationTargetException e6) {
                            e = e6;
                            constraintLayout2 = constraintLayout3;
                        }
                        constraintLayout3 = constraintLayout2;
                    }
                    constraintLayout = constraintLayout3;
                    smVar.f = hashMap3;
                    smVar.a = id;
                    int i3 = shVar.e;
                    sn snVar = smVar.d;
                    snVar.j = i3;
                    snVar.k = shVar.f;
                    snVar.l = shVar.g;
                    snVar.m = shVar.h;
                    snVar.n = shVar.i;
                    snVar.o = shVar.j;
                    snVar.p = shVar.k;
                    snVar.q = shVar.l;
                    snVar.r = shVar.m;
                    snVar.s = shVar.n;
                    snVar.t = shVar.o;
                    snVar.u = shVar.s;
                    snVar.v = shVar.t;
                    snVar.w = shVar.u;
                    snVar.x = shVar.v;
                    snVar.y = shVar.G;
                    snVar.z = shVar.H;
                    snVar.A = shVar.I;
                    snVar.B = shVar.p;
                    snVar.C = shVar.q;
                    snVar.D = shVar.r;
                    snVar.E = shVar.X;
                    snVar.F = shVar.Y;
                    snVar.G = shVar.Z;
                    snVar.h = shVar.c;
                    snVar.f = shVar.a;
                    snVar.g = shVar.b;
                    snVar.d = shVar.width;
                    smVar.d.e = shVar.height;
                    smVar.d.H = shVar.leftMargin;
                    smVar.d.I = shVar.rightMargin;
                    smVar.d.J = shVar.topMargin;
                    smVar.d.K = shVar.bottomMargin;
                    int i4 = shVar.D;
                    sn snVar2 = smVar.d;
                    snVar2.N = i4;
                    snVar2.V = shVar.M;
                    snVar2.W = shVar.L;
                    snVar2.Y = shVar.O;
                    snVar2.X = shVar.N;
                    snVar2.an = shVar.aa;
                    snVar2.ao = shVar.ab;
                    snVar2.Z = shVar.P;
                    snVar2.aa = shVar.Q;
                    snVar2.ab = shVar.T;
                    snVar2.ac = shVar.U;
                    snVar2.ad = shVar.R;
                    snVar2.ae = shVar.S;
                    snVar2.af = shVar.V;
                    snVar2.ag = shVar.W;
                    snVar2.am = shVar.ac;
                    snVar2.P = shVar.x;
                    snVar2.R = shVar.z;
                    snVar2.O = shVar.w;
                    snVar2.Q = shVar.y;
                    snVar2.T = shVar.A;
                    snVar2.S = shVar.B;
                    snVar2.U = shVar.C;
                    snVar2.aq = shVar.ad;
                    snVar2.L = shVar.getMarginEnd();
                    smVar.d.M = shVar.getMarginStart();
                    smVar.b.b = childAt.getVisibility();
                    smVar.b.d = childAt.getAlpha();
                    smVar.e.c = childAt.getRotation();
                    smVar.e.d = childAt.getRotationX();
                    smVar.e.e = childAt.getRotationY();
                    smVar.e.f = childAt.getScaleX();
                    smVar.e.g = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        sq sqVar = smVar.e;
                        sqVar.h = pivotX;
                        sqVar.i = pivotY;
                    }
                    smVar.e.k = childAt.getTranslationX();
                    smVar.e.l = childAt.getTranslationY();
                    smVar.e.m = childAt.getTranslationZ();
                    sq sqVar2 = smVar.e;
                    if (sqVar2.n) {
                        sqVar2.o = childAt.getElevation();
                    }
                    if (childAt instanceof sd) {
                        sd sdVar = (sd) childAt;
                        sn snVar3 = smVar.d;
                        snVar3.ap = sdVar.b.b;
                        snVar3.ak = Arrays.copyOf(sdVar.c, sdVar.d);
                        sn snVar4 = smVar.d;
                        snVar4.ah = sdVar.a;
                        snVar4.ai = sdVar.b.c;
                    }
                }
                i2++;
                srVar = this;
                constraintLayout3 = constraintLayout;
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    public final void c(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType != 2) {
                    continue;
                } else {
                    String name = xml.getName();
                    sm i2 = i(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        i2.d.b = true;
                    }
                    this.b.put(Integer.valueOf(i2.a), i2);
                    continue;
                }
            }
        } catch (IOException e) {
            Log.e("ConstraintSet", a.ak(i, "Error parsing resource: "), e);
        } catch (XmlPullParserException e2) {
            Log.e("ConstraintSet", a.ak(i, "Error parsing resource: "), e2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void d(Context context, XmlPullParser xmlPullParser) {
        char c2;
        Object obj;
        char c3;
        try {
            int eventType = xmlPullParser.getEventType();
            sm smVar = null;
            while (eventType != 1) {
                if (eventType != 0) {
                    int i = 0;
                    if (eventType != 2) {
                        if (eventType == 3) {
                            String lowerCase = xmlPullParser.getName().toLowerCase(Locale.ROOT);
                            switch (lowerCase.hashCode()) {
                                case -2075718416:
                                    if (lowerCase.equals("guideline")) {
                                        c3 = 3;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case -190376483:
                                    if (lowerCase.equals("constraint")) {
                                        c3 = 1;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case 426575017:
                                    if (lowerCase.equals("constraintoverride")) {
                                        c3 = 2;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case 2146106725:
                                    if (lowerCase.equals("constraintset")) {
                                        c3 = 0;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                default:
                                    c3 = 65535;
                                    break;
                            }
                            if (c3 != 0) {
                                if (c3 == 1 || c3 == 2 || c3 == 3) {
                                    this.b.put(Integer.valueOf(smVar.a), smVar);
                                    smVar = null;
                                }
                            } else {
                                return;
                            }
                        }
                    } else {
                        String name = xmlPullParser.getName();
                        switch (name.hashCode()) {
                            case -2025855158:
                                if (name.equals("Layout")) {
                                    c2 = 6;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1984451626:
                                if (name.equals("Motion")) {
                                    c2 = 7;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1962203927:
                                if (name.equals("ConstraintOverride")) {
                                    c2 = 1;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1269513683:
                                if (name.equals("PropertySet")) {
                                    c2 = 4;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1238332596:
                                if (name.equals("Transform")) {
                                    c2 = 5;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -71750448:
                                if (name.equals("Guideline")) {
                                    c2 = 2;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 366511058:
                                if (name.equals("CustomMethod")) {
                                    c2 = '\t';
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 1331510167:
                                if (name.equals("Barrier")) {
                                    c2 = 3;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 1791837707:
                                if (name.equals("CustomAttribute")) {
                                    c2 = '\b';
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 1803088381:
                                if (name.equals("Constraint")) {
                                    c2 = 0;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            default:
                                c2 = 65535;
                                break;
                        }
                        switch (c2) {
                            case 0:
                                smVar = i(context, Xml.asAttributeSet(xmlPullParser), false);
                                break;
                            case 1:
                                smVar = i(context, Xml.asAttributeSet(xmlPullParser), true);
                                break;
                            case 2:
                                smVar = i(context, Xml.asAttributeSet(xmlPullParser), false);
                                sn snVar = smVar.d;
                                snVar.b = true;
                                snVar.c = true;
                                break;
                            case 3:
                                smVar = i(context, Xml.asAttributeSet(xmlPullParser), false);
                                smVar.d.aj = 1;
                                break;
                            case 4:
                                if (smVar != null) {
                                    sp spVar = smVar.b;
                                    TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), sv.g);
                                    spVar.a = true;
                                    int indexCount = obtainStyledAttributes.getIndexCount();
                                    for (int i2 = 0; i2 < indexCount; i2++) {
                                        int index = obtainStyledAttributes.getIndex(i2);
                                        if (index == 1) {
                                            spVar.d = obtainStyledAttributes.getFloat(1, spVar.d);
                                        } else if (index == 0) {
                                            int i3 = obtainStyledAttributes.getInt(0, spVar.b);
                                            spVar.b = i3;
                                            spVar.b = a[i3];
                                        } else {
                                            if (index == 4) {
                                                spVar.c = obtainStyledAttributes.getInt(4, spVar.c);
                                            } else if (index == 3) {
                                                spVar.e = obtainStyledAttributes.getFloat(3, spVar.e);
                                            }
                                        }
                                    }
                                    obtainStyledAttributes.recycle();
                                    break;
                                } else {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                            case Barcode.PRODUCT /* 5 */:
                                if (smVar != null) {
                                    sq sqVar = smVar.e;
                                    TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), sv.i);
                                    sqVar.b = true;
                                    int indexCount2 = obtainStyledAttributes2.getIndexCount();
                                    for (int i4 = 0; i4 < indexCount2; i4++) {
                                        int index2 = obtainStyledAttributes2.getIndex(i4);
                                        switch (sq.a.get(index2)) {
                                            case 1:
                                                sqVar.c = obtainStyledAttributes2.getFloat(index2, sqVar.c);
                                                break;
                                            case 2:
                                                sqVar.d = obtainStyledAttributes2.getFloat(index2, sqVar.d);
                                                break;
                                            case 3:
                                                sqVar.e = obtainStyledAttributes2.getFloat(index2, sqVar.e);
                                                break;
                                            case 4:
                                                sqVar.f = obtainStyledAttributes2.getFloat(index2, sqVar.f);
                                                break;
                                            case Barcode.PRODUCT /* 5 */:
                                                sqVar.g = obtainStyledAttributes2.getFloat(index2, sqVar.g);
                                                break;
                                            case Barcode.SMS /* 6 */:
                                                sqVar.h = obtainStyledAttributes2.getDimension(index2, sqVar.h);
                                                break;
                                            case Barcode.TEXT /* 7 */:
                                                sqVar.i = obtainStyledAttributes2.getDimension(index2, sqVar.i);
                                                break;
                                            case 8:
                                                sqVar.k = obtainStyledAttributes2.getDimension(index2, sqVar.k);
                                                break;
                                            case Barcode.WIFI /* 9 */:
                                                sqVar.l = obtainStyledAttributes2.getDimension(index2, sqVar.l);
                                                break;
                                            case Barcode.GEO /* 10 */:
                                                sqVar.m = obtainStyledAttributes2.getDimension(index2, sqVar.m);
                                                break;
                                            case Barcode.CALENDAR_EVENT /* 11 */:
                                                sqVar.n = true;
                                                sqVar.o = obtainStyledAttributes2.getDimension(index2, sqVar.o);
                                                break;
                                            case Barcode.DRIVER_LICENSE /* 12 */:
                                                sqVar.j = a(obtainStyledAttributes2, index2, sqVar.j);
                                                break;
                                        }
                                    }
                                    obtainStyledAttributes2.recycle();
                                    break;
                                } else {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                            case Barcode.SMS /* 6 */:
                                if (smVar != null) {
                                    sn snVar2 = smVar.d;
                                    TypedArray obtainStyledAttributes3 = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), sv.e);
                                    snVar2.c = true;
                                    int indexCount3 = obtainStyledAttributes3.getIndexCount();
                                    for (int i5 = 0; i5 < indexCount3; i5++) {
                                        int index3 = obtainStyledAttributes3.getIndex(i5);
                                        int i6 = sn.a.get(index3);
                                        switch (i6) {
                                            case 1:
                                                snVar2.r = a(obtainStyledAttributes3, index3, snVar2.r);
                                                break;
                                            case 2:
                                                snVar2.K = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.K);
                                                break;
                                            case 3:
                                                snVar2.q = a(obtainStyledAttributes3, index3, snVar2.q);
                                                break;
                                            case 4:
                                                snVar2.p = a(obtainStyledAttributes3, index3, snVar2.p);
                                                break;
                                            case Barcode.PRODUCT /* 5 */:
                                                snVar2.A = obtainStyledAttributes3.getString(index3);
                                                break;
                                            case Barcode.SMS /* 6 */:
                                                snVar2.E = obtainStyledAttributes3.getDimensionPixelOffset(index3, snVar2.E);
                                                break;
                                            case Barcode.TEXT /* 7 */:
                                                snVar2.F = obtainStyledAttributes3.getDimensionPixelOffset(index3, snVar2.F);
                                                break;
                                            case 8:
                                                snVar2.L = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.L);
                                                break;
                                            case Barcode.WIFI /* 9 */:
                                                snVar2.x = a(obtainStyledAttributes3, index3, snVar2.x);
                                                break;
                                            case Barcode.GEO /* 10 */:
                                                snVar2.w = a(obtainStyledAttributes3, index3, snVar2.w);
                                                break;
                                            case Barcode.CALENDAR_EVENT /* 11 */:
                                                snVar2.R = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.R);
                                                break;
                                            case Barcode.DRIVER_LICENSE /* 12 */:
                                                snVar2.S = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.S);
                                                break;
                                            case Barcode.BOARDING_PASS /* 13 */:
                                                snVar2.O = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.O);
                                                break;
                                            case 14:
                                                snVar2.Q = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.Q);
                                                break;
                                            case 15:
                                                snVar2.T = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.T);
                                                break;
                                            case 16:
                                                snVar2.P = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.P);
                                                break;
                                            case 17:
                                                snVar2.f = obtainStyledAttributes3.getDimensionPixelOffset(index3, snVar2.f);
                                                break;
                                            case 18:
                                                snVar2.g = obtainStyledAttributes3.getDimensionPixelOffset(index3, snVar2.g);
                                                break;
                                            case 19:
                                                snVar2.h = obtainStyledAttributes3.getFloat(index3, snVar2.h);
                                                break;
                                            case 20:
                                                snVar2.y = obtainStyledAttributes3.getFloat(index3, snVar2.y);
                                                break;
                                            case 21:
                                                snVar2.e = obtainStyledAttributes3.getLayoutDimension(index3, snVar2.e);
                                                break;
                                            case 22:
                                                snVar2.d = obtainStyledAttributes3.getLayoutDimension(index3, snVar2.d);
                                                break;
                                            case 23:
                                                snVar2.H = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.H);
                                                break;
                                            case 24:
                                                snVar2.j = a(obtainStyledAttributes3, index3, snVar2.j);
                                                break;
                                            case 25:
                                                snVar2.k = a(obtainStyledAttributes3, index3, snVar2.k);
                                                break;
                                            case 26:
                                                snVar2.G = obtainStyledAttributes3.getInt(index3, snVar2.G);
                                                break;
                                            case 27:
                                                snVar2.I = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.I);
                                                break;
                                            case 28:
                                                snVar2.l = a(obtainStyledAttributes3, index3, snVar2.l);
                                                break;
                                            case 29:
                                                snVar2.m = a(obtainStyledAttributes3, index3, snVar2.m);
                                                break;
                                            case 30:
                                                snVar2.M = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.M);
                                                break;
                                            case 31:
                                                snVar2.u = a(obtainStyledAttributes3, index3, snVar2.u);
                                                break;
                                            case 32:
                                                snVar2.v = a(obtainStyledAttributes3, index3, snVar2.v);
                                                break;
                                            case 33:
                                                snVar2.J = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.J);
                                                break;
                                            case 34:
                                                snVar2.o = a(obtainStyledAttributes3, index3, snVar2.o);
                                                break;
                                            case 35:
                                                snVar2.n = a(obtainStyledAttributes3, index3, snVar2.n);
                                                break;
                                            case 36:
                                                snVar2.z = obtainStyledAttributes3.getFloat(index3, snVar2.z);
                                                break;
                                            case 37:
                                                snVar2.W = obtainStyledAttributes3.getFloat(index3, snVar2.W);
                                                break;
                                            case 38:
                                                snVar2.V = obtainStyledAttributes3.getFloat(index3, snVar2.V);
                                                break;
                                            case 39:
                                                snVar2.X = obtainStyledAttributes3.getInt(index3, snVar2.X);
                                                break;
                                            case 40:
                                                snVar2.Y = obtainStyledAttributes3.getInt(index3, snVar2.Y);
                                                break;
                                            case 41:
                                                e(snVar2, obtainStyledAttributes3, index3, 0);
                                                break;
                                            case 42:
                                                e(snVar2, obtainStyledAttributes3, index3, 1);
                                                break;
                                            default:
                                                switch (i6) {
                                                    case 61:
                                                        snVar2.B = a(obtainStyledAttributes3, index3, snVar2.B);
                                                        break;
                                                    case 62:
                                                        snVar2.C = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.C);
                                                        break;
                                                    case 63:
                                                        snVar2.D = obtainStyledAttributes3.getFloat(index3, snVar2.D);
                                                        break;
                                                    default:
                                                        switch (i6) {
                                                            case 69:
                                                                snVar2.af = obtainStyledAttributes3.getFloat(index3, 1.0f);
                                                                break;
                                                            case 70:
                                                                snVar2.ag = obtainStyledAttributes3.getFloat(index3, 1.0f);
                                                                break;
                                                            case 71:
                                                                Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                                break;
                                                            case 72:
                                                                snVar2.ah = obtainStyledAttributes3.getInt(index3, snVar2.ah);
                                                                break;
                                                            case 73:
                                                                snVar2.ai = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.ai);
                                                                break;
                                                            case 74:
                                                                snVar2.al = obtainStyledAttributes3.getString(index3);
                                                                break;
                                                            case 75:
                                                                snVar2.ap = obtainStyledAttributes3.getBoolean(index3, snVar2.ap);
                                                                break;
                                                            case 76:
                                                                snVar2.aq = obtainStyledAttributes3.getInt(index3, snVar2.aq);
                                                                break;
                                                            case 77:
                                                                snVar2.s = a(obtainStyledAttributes3, index3, snVar2.s);
                                                                break;
                                                            case 78:
                                                                snVar2.t = a(obtainStyledAttributes3, index3, snVar2.t);
                                                                break;
                                                            case 79:
                                                                snVar2.U = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.U);
                                                                break;
                                                            case 80:
                                                                snVar2.N = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.N);
                                                                break;
                                                            case 81:
                                                                snVar2.Z = obtainStyledAttributes3.getInt(index3, snVar2.Z);
                                                                break;
                                                            case 82:
                                                                snVar2.aa = obtainStyledAttributes3.getInt(index3, snVar2.aa);
                                                                break;
                                                            case 83:
                                                                snVar2.ac = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.ac);
                                                                break;
                                                            case 84:
                                                                snVar2.ab = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.ab);
                                                                break;
                                                            case 85:
                                                                snVar2.ae = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.ae);
                                                                break;
                                                            case 86:
                                                                snVar2.ad = obtainStyledAttributes3.getDimensionPixelSize(index3, snVar2.ad);
                                                                break;
                                                            case 87:
                                                                snVar2.an = obtainStyledAttributes3.getBoolean(index3, snVar2.an);
                                                                break;
                                                            case 88:
                                                                snVar2.ao = obtainStyledAttributes3.getBoolean(index3, snVar2.ao);
                                                                break;
                                                            case 89:
                                                                snVar2.am = obtainStyledAttributes3.getString(index3);
                                                                break;
                                                            case 90:
                                                                snVar2.i = obtainStyledAttributes3.getBoolean(index3, snVar2.i);
                                                                break;
                                                            case 91:
                                                                Log.w("ConstraintSet", j(index3, "unused attribute 0x", sn.a));
                                                                break;
                                                            default:
                                                                Log.w("ConstraintSet", j(index3, "Unknown attribute 0x", sn.a));
                                                                break;
                                                        }
                                                }
                                        }
                                    }
                                    obtainStyledAttributes3.recycle();
                                    break;
                                } else {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                            case Barcode.TEXT /* 7 */:
                                if (smVar != null) {
                                    so soVar = smVar.c;
                                    TypedArray obtainStyledAttributes4 = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), sv.f);
                                    soVar.b = true;
                                    int indexCount4 = obtainStyledAttributes4.getIndexCount();
                                    int i7 = 0;
                                    while (i7 < indexCount4) {
                                        int index4 = obtainStyledAttributes4.getIndex(i7);
                                        switch (so.a.get(index4)) {
                                            case 1:
                                                soVar.j = obtainStyledAttributes4.getFloat(index4, soVar.j);
                                                break;
                                            case 2:
                                                soVar.f = obtainStyledAttributes4.getInt(index4, soVar.f);
                                                break;
                                            case 3:
                                                if (obtainStyledAttributes4.peekValue(index4).type == 3) {
                                                    soVar.e = obtainStyledAttributes4.getString(index4);
                                                    break;
                                                } else {
                                                    soVar.e = re.a[obtainStyledAttributes4.getInteger(index4, 0)];
                                                    break;
                                                }
                                            case 4:
                                                soVar.g = obtainStyledAttributes4.getInt(index4, i);
                                                break;
                                            case Barcode.PRODUCT /* 5 */:
                                                soVar.c = a(obtainStyledAttributes4, index4, soVar.c);
                                                break;
                                            case Barcode.SMS /* 6 */:
                                                soVar.d = obtainStyledAttributes4.getInteger(index4, soVar.d);
                                                break;
                                            case Barcode.TEXT /* 7 */:
                                                soVar.h = obtainStyledAttributes4.getFloat(index4, soVar.h);
                                                break;
                                            case 8:
                                                soVar.l = obtainStyledAttributes4.getInteger(index4, soVar.l);
                                                break;
                                            case Barcode.WIFI /* 9 */:
                                                soVar.k = obtainStyledAttributes4.getFloat(index4, soVar.k);
                                                break;
                                            case Barcode.GEO /* 10 */:
                                                TypedValue peekValue = obtainStyledAttributes4.peekValue(index4);
                                                if (peekValue.type == 1) {
                                                    int resourceId = obtainStyledAttributes4.getResourceId(index4, -1);
                                                    soVar.o = resourceId;
                                                    if (resourceId == -1) {
                                                        break;
                                                    } else {
                                                        soVar.n = -2;
                                                    }
                                                } else if (peekValue.type == 3) {
                                                    soVar.m = obtainStyledAttributes4.getString(index4);
                                                    if (soVar.m.indexOf("/") > 0) {
                                                        soVar.o = obtainStyledAttributes4.getResourceId(index4, -1);
                                                        soVar.n = -2;
                                                    } else {
                                                        soVar.n = -1;
                                                        break;
                                                    }
                                                } else {
                                                    soVar.n = obtainStyledAttributes4.getInteger(index4, soVar.o);
                                                    break;
                                                }
                                        }
                                        i7++;
                                        i = 0;
                                    }
                                    obtainStyledAttributes4.recycle();
                                    break;
                                } else {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                            case '\b':
                            case Barcode.WIFI /* 9 */:
                                if (smVar != null) {
                                    HashMap hashMap = smVar.f;
                                    TypedArray obtainStyledAttributes5 = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), sv.d);
                                    int indexCount5 = obtainStyledAttributes5.getIndexCount();
                                    int i8 = 0;
                                    boolean z = false;
                                    String str = null;
                                    Object obj2 = null;
                                    for (int i9 = 0; i9 < indexCount5; i9++) {
                                        int index5 = obtainStyledAttributes5.getIndex(i9);
                                        if (index5 == 0) {
                                            String string = obtainStyledAttributes5.getString(0);
                                            if (string != null && string.length() > 0) {
                                                str = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                                            } else {
                                                str = string;
                                            }
                                        } else if (index5 == 10) {
                                            str = obtainStyledAttributes5.getString(10);
                                            z = true;
                                        } else {
                                            if (index5 == 1) {
                                                obj2 = Boolean.valueOf(obtainStyledAttributes5.getBoolean(1, false));
                                                i8 = 6;
                                            } else if (index5 == 3) {
                                                obj2 = Integer.valueOf(obtainStyledAttributes5.getColor(3, 0));
                                                i8 = 3;
                                            } else if (index5 == 2) {
                                                obj2 = Integer.valueOf(obtainStyledAttributes5.getColor(2, 0));
                                                i8 = 4;
                                            } else if (index5 == 7) {
                                                obj2 = Float.valueOf(TypedValue.applyDimension(1, obtainStyledAttributes5.getDimension(7, 0.0f), context.getResources().getDisplayMetrics()));
                                                i8 = 7;
                                            } else if (index5 == 4) {
                                                obj2 = Float.valueOf(obtainStyledAttributes5.getDimension(4, 0.0f));
                                                i8 = 7;
                                            } else if (index5 == 5) {
                                                obj2 = Float.valueOf(obtainStyledAttributes5.getFloat(5, Float.NaN));
                                                i8 = 2;
                                            } else if (index5 == 6) {
                                                obj2 = Integer.valueOf(obtainStyledAttributes5.getInteger(6, -1));
                                                i8 = 1;
                                            } else if (index5 == 9) {
                                                obj2 = obtainStyledAttributes5.getString(9);
                                                i8 = 5;
                                            } else if (index5 == 8) {
                                                int resourceId2 = obtainStyledAttributes5.getResourceId(8, -1);
                                                if (resourceId2 == -1) {
                                                    resourceId2 = obtainStyledAttributes5.getInt(8, -1);
                                                }
                                                obj2 = Integer.valueOf(resourceId2);
                                                i8 = 8;
                                            }
                                        }
                                    }
                                    String str2 = str;
                                    if (str2 != null && (obj = obj2) != null) {
                                        hashMap.put(str2, new se(str2, i8, obj, z));
                                    }
                                    obtainStyledAttributes5.recycle();
                                    break;
                                } else {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                break;
                        }
                    }
                } else {
                    xmlPullParser.getName();
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e) {
            Log.e("ConstraintSet", "Error parsing XML resource", e);
        } catch (XmlPullParserException e2) {
            Log.e("ConstraintSet", "Error parsing XML resource", e2);
        }
    }
}
