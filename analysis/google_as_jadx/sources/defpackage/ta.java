package defpackage;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.net.Uri;
import android.os.Binder;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.Process;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.IconCompat;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* compiled from: PG */
/* renamed from: ta  reason: default package */
/* loaded from: classes.dex */
public class ta {
    public ta() {
    }

    public static void A(XmlPullParser xmlPullParser) {
        int i = 1;
        while (i > 0) {
            int next = xmlPullParser.next();
            if (next != 2) {
                if (next == 3) {
                    i--;
                }
            } else {
                i++;
            }
        }
    }

    public static int B(Context context, String str) {
        int noteProxyOpNoThrow;
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, myPid, myUid) == -1) {
            return -1;
        }
        String permissionToOp = AppOpsManager.permissionToOp(str);
        if (permissionToOp == null) {
            return 0;
        }
        if (packageName == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(myUid);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            packageName = packagesForUid[0];
        }
        int myUid2 = Process.myUid();
        String packageName2 = context.getPackageName();
        if (myUid2 == myUid && Objects.equals(packageName2, packageName)) {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
            noteProxyOpNoThrow = x(appOpsManager, permissionToOp, Binder.getCallingUid(), packageName);
            if (noteProxyOpNoThrow == 0) {
                noteProxyOpNoThrow = x(appOpsManager, permissionToOp, myUid, context.getOpPackageName());
            }
        } else {
            noteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(permissionToOp, packageName);
        }
        if (noteProxyOpNoThrow == 0) {
            return 0;
        }
        return -2;
    }

    public static float C(float f, float f2, float f3) {
        if (f < f2) {
            return f2;
        }
        if (f > f3) {
            return f3;
        }
        return f;
    }

    public static int D(int i, int i2, int i3) {
        if (i < i2) {
            return i2;
        }
        if (i > i3) {
            return i3;
        }
        return i;
    }

    public static int E(Object obj) {
        return ((Icon) obj).getResId();
    }

    public static int F(Object obj) {
        return ((Icon) obj).getType();
    }

    public static Uri G(Object obj) {
        return ((Icon) obj).getUri();
    }

    public static String H(Object obj) {
        return ((Icon) obj).getResPackage();
    }

    public static IconCompat I(Context context, Icon icon) {
        Resources resources;
        int F = F(icon);
        if (F != 2) {
            if (F != 4) {
                if (F != 6) {
                    IconCompat iconCompat = new IconCompat(-1);
                    iconCompat.c = icon;
                    return iconCompat;
                }
                return IconCompat.c(G(icon));
            }
            return IconCompat.d(G(icon));
        }
        String H = H(icon);
        try {
            if ("android".equals(H)) {
                resources = Resources.getSystem();
            } else {
                PackageManager packageManager = context.getPackageManager();
                try {
                    ApplicationInfo applicationInfo = packageManager.getApplicationInfo(H, 8192);
                    if (applicationInfo != null) {
                        resources = packageManager.getResourcesForApplication(applicationInfo);
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("IconCompat", String.format("Unable to find pkg=%s for icon", H), e);
                }
                resources = null;
            }
            return IconCompat.f(resources, H, E(icon));
        } catch (Resources.NotFoundException unused) {
            throw new IllegalArgumentException("Icon resource cannot be found");
        }
    }

    public static Font J(FontFamily fontFamily, int i) {
        int i2;
        int i3;
        int i4;
        int i5 = 1;
        if (1 != (i & 1)) {
            i2 = 400;
        } else {
            i2 = 700;
        }
        if ((i & 2) != 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        FontStyle fontStyle = new FontStyle(i2, i3);
        Font font = fontFamily.getFont(0);
        int ae = ae(fontStyle, font.getStyle());
        while (i5 < fontFamily.getSize()) {
            Font font2 = fontFamily.getFont(i5);
            int ae2 = ae(fontStyle, font2.getStyle());
            if (ae2 < ae) {
                i4 = ae2;
            } else {
                i4 = ae;
            }
            if (ae2 < ae) {
                font = font2;
            }
            i5++;
            ae = i4;
        }
        return font;
    }

    public static FontFamily K(vh[] vhVarArr, ContentResolver contentResolver) {
        FontFamily.Builder builder = null;
        for (vh vhVar : vhVarArr) {
            try {
                ParcelFileDescriptor openFileDescriptor = contentResolver.openFileDescriptor((Uri) vhVar.e, "r", null);
                if (openFileDescriptor != null) {
                    Font build = new Font.Builder(openFileDescriptor).setWeight(vhVar.b).setSlant(vhVar.c ? 1 : 0).setTtcIndex(vhVar.a).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                    openFileDescriptor.close();
                }
            } catch (IOException e) {
                Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    public static /* synthetic */ List L(Object[] objArr) {
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(Objects.requireNonNull(obj));
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void M(un[] unVarArr, Path path) {
        int i;
        int i2;
        float[] fArr;
        char c;
        int i3;
        int i4;
        un unVar;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        un[] unVarArr2 = unVarArr;
        float[] fArr2 = new float[6];
        int length = unVarArr2.length;
        char c2 = 0;
        int i5 = 0;
        char c3 = 'm';
        while (i5 < length) {
            un unVar2 = unVarArr2[i5];
            char c4 = unVar2.a;
            float[] fArr3 = unVar2.b;
            float f9 = fArr2[c2];
            float f10 = fArr2[1];
            float f11 = fArr2[2];
            float f12 = fArr2[3];
            float f13 = fArr2[4];
            float f14 = fArr2[5];
            switch (c4) {
                case 'A':
                case 'a':
                    i = 7;
                    break;
                case 'C':
                case 'c':
                    i = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f13, f14);
                    f9 = f13;
                    f11 = f9;
                    f10 = f14;
                    f12 = f10;
                    i = 2;
                    break;
            }
            float f15 = f13;
            float f16 = f14;
            float f17 = f9;
            float f18 = f10;
            int i6 = 0;
            while (i6 < fArr3.length) {
                if (c4 != 'A') {
                    if (c4 != 'C') {
                        if (c4 != 'H') {
                            if (c4 != 'Q') {
                                if (c4 != 'V') {
                                    if (c4 != 'a') {
                                        if (c4 != 'c') {
                                            if (c4 != 'h') {
                                                if (c4 != 'q') {
                                                    if (c4 != 'v') {
                                                        if (c4 != 'L') {
                                                            if (c4 != 'M') {
                                                                if (c4 != 'S') {
                                                                    if (c4 != 'T') {
                                                                        if (c4 != 'l') {
                                                                            if (c4 != 'm') {
                                                                                if (c4 != 's') {
                                                                                    if (c4 == 't') {
                                                                                        int i7 = i6 + 1;
                                                                                        if (c3 != 'q' && c3 != 't' && c3 != 'Q' && c3 != 'T') {
                                                                                            f7 = 0.0f;
                                                                                            f8 = 0.0f;
                                                                                        } else {
                                                                                            f7 = f18 - f12;
                                                                                            f8 = f17 - f11;
                                                                                        }
                                                                                        path.rQuadTo(f8, f7, fArr3[i6], fArr3[i7]);
                                                                                        float f19 = f8 + f17;
                                                                                        float f20 = f7 + f18;
                                                                                        f17 += fArr3[i6];
                                                                                        f18 += fArr3[i7];
                                                                                        f12 = f20;
                                                                                        f11 = f19;
                                                                                    }
                                                                                    i2 = i6;
                                                                                    fArr = fArr3;
                                                                                    c = c4;
                                                                                    i3 = i5;
                                                                                    i4 = length;
                                                                                } else {
                                                                                    int i8 = i6 + 3;
                                                                                    int i9 = i6 + 2;
                                                                                    int i10 = i6 + 1;
                                                                                    if (c3 != 'c' && c3 != 's' && c3 != 'C' && c3 != 'S') {
                                                                                        f5 = 0.0f;
                                                                                        f6 = 0.0f;
                                                                                    } else {
                                                                                        f5 = f17 - f11;
                                                                                        f6 = f18 - f12;
                                                                                    }
                                                                                    i2 = i6;
                                                                                    fArr = fArr3;
                                                                                    c = c4;
                                                                                    path.rCubicTo(f5, f6, fArr3[i6], fArr3[i10], fArr3[i9], fArr3[i8]);
                                                                                    f = fArr[i2] + f17;
                                                                                    f2 = fArr[i10] + f18;
                                                                                    f17 += fArr[i9];
                                                                                    f3 = fArr[i8];
                                                                                }
                                                                            } else {
                                                                                i2 = i6;
                                                                                fArr = fArr3;
                                                                                c = c4;
                                                                                float f21 = fArr[i2];
                                                                                f17 += f21;
                                                                                float f22 = fArr[i2 + 1];
                                                                                f18 += f22;
                                                                                if (i2 > 0) {
                                                                                    path.rLineTo(f21, f22);
                                                                                } else {
                                                                                    path.rMoveTo(f21, f22);
                                                                                    i3 = i5;
                                                                                    f15 = f17;
                                                                                    i4 = length;
                                                                                    f16 = f18;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            i2 = i6;
                                                                            fArr = fArr3;
                                                                            c = c4;
                                                                            int i11 = i2 + 1;
                                                                            path.rLineTo(fArr[i2], fArr[i11]);
                                                                            f17 += fArr[i2];
                                                                            f4 = fArr[i11];
                                                                        }
                                                                    } else {
                                                                        i2 = i6;
                                                                        fArr = fArr3;
                                                                        c = c4;
                                                                        int i12 = i2 + 1;
                                                                        if (c3 == 'q' || c3 == 't' || c3 == 'Q' || c3 == 'T') {
                                                                            f18 = (f18 + f18) - f12;
                                                                            f17 = (f17 + f17) - f11;
                                                                        }
                                                                        path.quadTo(f17, f18, fArr[i2], fArr[i12]);
                                                                        i3 = i5;
                                                                        f11 = f17;
                                                                        i4 = length;
                                                                        f12 = f18;
                                                                        f17 = fArr[i2];
                                                                        f18 = fArr[i12];
                                                                    }
                                                                } else {
                                                                    i2 = i6;
                                                                    fArr = fArr3;
                                                                    c = c4;
                                                                    int i13 = i2 + 3;
                                                                    int i14 = i2 + 2;
                                                                    int i15 = i2 + 1;
                                                                    if (c3 == 'c' || c3 == 's' || c3 == 'C' || c3 == 'S') {
                                                                        f18 = (f18 + f18) - f12;
                                                                        f17 = (f17 + f17) - f11;
                                                                    }
                                                                    path.cubicTo(f17, f18, fArr[i2], fArr[i15], fArr[i14], fArr[i13]);
                                                                    f = fArr[i2];
                                                                    f2 = fArr[i15];
                                                                    f17 = fArr[i14];
                                                                    f18 = fArr[i13];
                                                                    f11 = f;
                                                                    f12 = f2;
                                                                }
                                                            } else {
                                                                i2 = i6;
                                                                fArr = fArr3;
                                                                c = c4;
                                                                f17 = fArr[i2];
                                                                f18 = fArr[i2 + 1];
                                                                if (i2 > 0) {
                                                                    path.lineTo(f17, f18);
                                                                } else {
                                                                    path.moveTo(f17, f18);
                                                                    i3 = i5;
                                                                    f15 = f17;
                                                                    i4 = length;
                                                                    f16 = f18;
                                                                }
                                                            }
                                                            unVar = unVar2;
                                                        } else {
                                                            i2 = i6;
                                                            fArr = fArr3;
                                                            c = c4;
                                                            int i16 = i2 + 1;
                                                            path.lineTo(fArr[i2], fArr[i16]);
                                                            f17 = fArr[i2];
                                                            f18 = fArr[i16];
                                                        }
                                                    } else {
                                                        i2 = i6;
                                                        fArr = fArr3;
                                                        c = c4;
                                                        path.rLineTo(0.0f, fArr[i2]);
                                                        f4 = fArr[i2];
                                                    }
                                                    f18 += f4;
                                                } else {
                                                    i2 = i6;
                                                    fArr = fArr3;
                                                    c = c4;
                                                    int i17 = i2 + 3;
                                                    int i18 = i2 + 2;
                                                    int i19 = i2 + 1;
                                                    path.rQuadTo(fArr[i2], fArr[i19], fArr[i18], fArr[i17]);
                                                    float f23 = fArr[i2] + f17;
                                                    float f24 = fArr[i19] + f18;
                                                    f17 += fArr[i18];
                                                    f18 += fArr[i17];
                                                    f12 = f24;
                                                    f11 = f23;
                                                }
                                            } else {
                                                i2 = i6;
                                                fArr = fArr3;
                                                c = c4;
                                                path.rLineTo(fArr[i2], 0.0f);
                                                f17 += fArr[i2];
                                            }
                                            i3 = i5;
                                            i4 = length;
                                            unVar = unVar2;
                                        } else {
                                            i2 = i6;
                                            fArr = fArr3;
                                            c = c4;
                                            int i20 = i2 + 5;
                                            int i21 = i2 + 4;
                                            int i22 = i2 + 3;
                                            int i23 = i2 + 2;
                                            path.rCubicTo(fArr[i2], fArr[i2 + 1], fArr[i23], fArr[i22], fArr[i21], fArr[i20]);
                                            f = fArr[i23] + f17;
                                            f2 = fArr[i22] + f18;
                                            f17 += fArr[i21];
                                            f3 = fArr[i20];
                                        }
                                        f18 += f3;
                                        f11 = f;
                                        f12 = f2;
                                        i3 = i5;
                                        i4 = length;
                                        unVar = unVar2;
                                    } else {
                                        i2 = i6;
                                        fArr = fArr3;
                                        c = c4;
                                        int i24 = i2 + 6;
                                        int i25 = i2 + 5;
                                        int i26 = i2 + 4;
                                        float f25 = fArr[i25] + f17;
                                        float f26 = fArr[i24] + f18;
                                        float f27 = fArr[i2];
                                        float f28 = fArr[i2 + 1];
                                        float f29 = fArr[i2 + 2];
                                        if (fArr[i2 + 3] != 0.0f) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (fArr[i26] != 0.0f) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        i3 = i5;
                                        i4 = length;
                                        unVar = unVar2;
                                        un.a(path, f17, f18, f25, f26, f27, f28, f29, z3, z4);
                                        f17 += fArr[i25];
                                        f18 += fArr[i24];
                                    }
                                } else {
                                    i2 = i6;
                                    fArr = fArr3;
                                    c = c4;
                                    i3 = i5;
                                    i4 = length;
                                    unVar = unVar2;
                                    path.lineTo(f17, fArr[i2]);
                                    f18 = fArr[i2];
                                }
                            } else {
                                i2 = i6;
                                fArr = fArr3;
                                c = c4;
                                i3 = i5;
                                i4 = length;
                                unVar = unVar2;
                                int i27 = i2 + 3;
                                int i28 = i2 + 2;
                                int i29 = i2 + 1;
                                path.quadTo(fArr[i2], fArr[i29], fArr[i28], fArr[i27]);
                                float f30 = fArr[i2];
                                float f31 = fArr[i29];
                                f17 = fArr[i28];
                                f18 = fArr[i27];
                                f12 = f31;
                                f11 = f30;
                            }
                        } else {
                            i2 = i6;
                            fArr = fArr3;
                            c = c4;
                            i3 = i5;
                            i4 = length;
                            unVar = unVar2;
                            path.lineTo(fArr[i2], f18);
                            f17 = fArr[i2];
                        }
                    } else {
                        i2 = i6;
                        fArr = fArr3;
                        c = c4;
                        i3 = i5;
                        i4 = length;
                        unVar = unVar2;
                        int i30 = i2 + 5;
                        int i31 = i2 + 4;
                        int i32 = i2 + 3;
                        int i33 = i2 + 2;
                        path.cubicTo(fArr[i2], fArr[i2 + 1], fArr[i33], fArr[i32], fArr[i31], fArr[i30]);
                        f17 = fArr[i31];
                        f18 = fArr[i30];
                        f11 = fArr[i33];
                        f12 = fArr[i32];
                    }
                    i6 = i2 + i;
                    unVar2 = unVar;
                    i5 = i3;
                    length = i4;
                    fArr3 = fArr;
                    c3 = c;
                    c4 = c3;
                } else {
                    i2 = i6;
                    fArr = fArr3;
                    c = c4;
                    i3 = i5;
                    i4 = length;
                    unVar = unVar2;
                    int i34 = i2 + 6;
                    int i35 = i2 + 5;
                    int i36 = i2 + 4;
                    float f32 = fArr[i35];
                    float f33 = fArr[i34];
                    float f34 = fArr[i2];
                    float f35 = fArr[i2 + 1];
                    float f36 = fArr[i2 + 2];
                    if (fArr[i2 + 3] != 0.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (fArr[i36] != 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    un.a(path, f17, f18, f32, f33, f34, f35, f36, z, z2);
                    f17 = fArr[i35];
                    f18 = fArr[i34];
                }
                f11 = f17;
                f12 = f18;
                i6 = i2 + i;
                unVar2 = unVar;
                i5 = i3;
                length = i4;
                fArr3 = fArr;
                c3 = c;
                c4 = c3;
            }
            fArr2[0] = f17;
            fArr2[1] = f18;
            fArr2[2] = f11;
            fArr2[3] = f12;
            fArr2[4] = f15;
            fArr2[5] = f16;
            c3 = unVar2.a;
            i5++;
            c2 = 0;
            length = length;
            unVarArr2 = unVarArr;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b1 A[Catch: NumberFormatException -> 0x00d4, LOOP:3: B:32:0x0084->B:51:0x00b1, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00d4, blocks: (B:29:0x0070, B:32:0x0084, B:34:0x008a, B:38:0x0096, B:51:0x00b1, B:53:0x00b7, B:56:0x00c8, B:58:0x00cd), top: B:67:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b7 A[Catch: NumberFormatException -> 0x00d4, TryCatch #0 {NumberFormatException -> 0x00d4, blocks: (B:29:0x0070, B:32:0x0084, B:34:0x008a, B:38:0x0096, B:51:0x00b1, B:53:0x00b7, B:56:0x00c8, B:58:0x00cd), top: B:67:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c8 A[Catch: NumberFormatException -> 0x00d4, TryCatch #0 {NumberFormatException -> 0x00d4, blocks: (B:29:0x0070, B:32:0x0084, B:34:0x008a, B:38:0x0096, B:51:0x00b1, B:53:0x00b7, B:56:0x00c8, B:58:0x00cd), top: B:67:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00b0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static un[] N(String str) {
        String trim;
        int i;
        float[] fArr;
        ArrayList arrayList = new ArrayList();
        int i2 = 1;
        int i3 = 0;
        int i4 = 1;
        int i5 = 0;
        while (i4 < str.length()) {
            while (i4 < str.length()) {
                char charAt = str.charAt(i4);
                if (((charAt - 'A') * (charAt - 'Z') > 0 && (charAt - 'a') * (charAt - 'z') > 0) || charAt == 'e' || charAt == 'E') {
                    i4++;
                } else {
                    trim = str.substring(i5, i4).trim();
                    if (trim.isEmpty()) {
                        if (trim.charAt(i3) != 'z' && trim.charAt(i3) != 'Z') {
                            try {
                                float[] fArr2 = new float[trim.length()];
                                int length = trim.length();
                                int i6 = i2;
                                int i7 = i3;
                                while (i6 < length) {
                                    int i8 = i3;
                                    int i9 = i8;
                                    int i10 = i9;
                                    int i11 = i10;
                                    for (int i12 = i6; i12 < trim.length(); i12++) {
                                        char charAt2 = trim.charAt(i12);
                                        if (charAt2 != ' ') {
                                            if (charAt2 != 'E' && charAt2 != 'e') {
                                                switch (charAt2) {
                                                    case ',':
                                                        break;
                                                    case '-':
                                                        if (i12 != i6 && i9 == 0) {
                                                            i9 = 0;
                                                            i10 = 1;
                                                            i11 = 1;
                                                            break;
                                                        }
                                                        i9 = 0;
                                                        break;
                                                    case '.':
                                                        if (i8 == 0) {
                                                            i8 = 1;
                                                            i9 = 0;
                                                            break;
                                                        } else {
                                                            i8 = 1;
                                                            i9 = 0;
                                                            i10 = 1;
                                                            i11 = 1;
                                                            break;
                                                        }
                                                    default:
                                                        i9 = 0;
                                                        break;
                                                }
                                            } else {
                                                i9 = 1;
                                            }
                                            if (i10 == 0) {
                                                if (i6 < i12) {
                                                    fArr2[i7] = Float.parseFloat(trim.substring(i6, i12));
                                                    i7++;
                                                }
                                                if (i11 == 0) {
                                                    i6 = i12;
                                                } else {
                                                    i6 = i12 + 1;
                                                }
                                                i3 = 0;
                                            }
                                        }
                                        i9 = 0;
                                        i10 = 1;
                                        if (i10 == 0) {
                                        }
                                    }
                                    if (i6 < i12) {
                                    }
                                    if (i11 == 0) {
                                    }
                                    i3 = 0;
                                }
                                fArr = P(fArr2, i7);
                                i = 0;
                            } catch (NumberFormatException e) {
                                throw new RuntimeException(a.am(trim, "error in parsing \"", "\""), e);
                            }
                        } else {
                            i = i3;
                            fArr = new float[i];
                        }
                        af(arrayList, trim.charAt(i), fArr);
                    } else {
                        i = i3;
                    }
                    i5 = i4;
                    i4++;
                    i3 = i;
                    i2 = 1;
                }
            }
            trim = str.substring(i5, i4).trim();
            if (trim.isEmpty()) {
            }
            i5 = i4;
            i4++;
            i3 = i;
            i2 = 1;
        }
        if (i4 - i5 == i2 && i5 < str.length()) {
            af(arrayList, str.charAt(i5), new float[i3]);
        }
        return (un[]) arrayList.toArray(new un[i3]);
    }

    public static un[] O(un[] unVarArr) {
        un[] unVarArr2 = new un[unVarArr.length];
        for (int i = 0; i < unVarArr.length; i++) {
            unVarArr2[i] = new un(unVarArr[i]);
        }
        return unVarArr2;
    }

    public static float[] P(float[] fArr, int i) {
        if (i >= 0) {
            int min = Math.min(i, fArr.length);
            float[] fArr2 = new float[i];
            System.arraycopy(fArr, 0, fArr2, 0, min);
            return fArr2;
        }
        throw new IllegalArgumentException();
    }

    public static float Q(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, float f) {
        if (!Y(xmlPullParser, str)) {
            return f;
        }
        return typedArray.getFloat(i, f);
    }

    public static int R(Context context, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        if (typedValue.resourceId != 0) {
            return i;
        }
        return i2;
    }

    public static int S(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, int i2) {
        if (!Y(xmlPullParser, str)) {
            return i2;
        }
        return typedArray.getInt(i, i2);
    }

    public static int T(TypedArray typedArray, int i, int i2, int i3) {
        return typedArray.getResourceId(i, typedArray.getResourceId(i2, i3));
    }

    public static TypedArray U(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        if (theme == null) {
            return resources.obtainAttributes(attributeSet, iArr);
        }
        return theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static CharSequence V(TypedArray typedArray, int i, int i2) {
        CharSequence text = typedArray.getText(i);
        if (text == null) {
            return typedArray.getText(i2);
        }
        return text;
    }

    public static String W(TypedArray typedArray, int i, int i2) {
        String string = typedArray.getString(i);
        if (string == null) {
            return typedArray.getString(i2);
        }
        return string;
    }

    public static boolean X(TypedArray typedArray, int i, int i2, boolean z) {
        return typedArray.getBoolean(i, typedArray.getBoolean(i2, z));
    }

    public static boolean Y(XmlPullParser xmlPullParser, String str) {
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null) {
            return true;
        }
        return false;
    }

    public static CharSequence[] Z(TypedArray typedArray, int i, int i2) {
        CharSequence[] textArray = typedArray.getTextArray(i);
        if (textArray == null) {
            return typedArray.getTextArray(i2);
        }
        return textArray;
    }

    public static int aa(TypedArray typedArray, int i, int i2) {
        return typedArray.getInt(i, typedArray.getInt(i2, Integer.MAX_VALUE));
    }

    public static int ab(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i) {
        if (!Y(xmlPullParser, str)) {
            return 0;
        }
        return typedArray.getColor(i, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0174, code lost:
        if (r12.size() <= 0) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0176, code lost:
        r0 = new defpackage.csx((java.util.List) r12, (java.util.List) r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x017c, code lost:
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x017d, code lost:
        if (r0 == null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0181, code lost:
        if (r18 == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0183, code lost:
        r0 = new defpackage.csx(r8, r3, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0189, code lost:
        r0 = new defpackage.csx(r8, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x018f, code lost:
        if (r13 == 1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0192, code lost:
        if (r13 == 2) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0194, code lost:
        r15 = r23;
        r1 = new android.graphics.LinearGradient(r14, r15, r16, r17, (int[]) r0.a, (float[]) r0.b, y(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01ad, code lost:
        r1 = new android.graphics.SweepGradient(r22, r5, (int[]) r0.a, (float[]) r0.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01c6, code lost:
        if (r21 <= 0.0f) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01c8, code lost:
        r1 = new android.graphics.RadialGradient(r22, r5, r21, (int[]) r0.a, (float[]) r0.b, y(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01e3, code lost:
        r0 = new defpackage.ud(r1, null, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01f2, code lost:
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ud ac(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i) {
        ud udVar;
        char c;
        float f;
        if (Y(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            if (typedValue.type >= 28 && typedValue.type <= 31) {
                return new ud(null, null, typedValue.data);
            }
            Resources resources = typedArray.getResources();
            try {
                XmlResourceParser xml = resources.getXml(typedArray.getResourceId(i, 0));
                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                while (true) {
                    int next = xml.next();
                    if (next == 2) {
                        String name = xml.getName();
                        int hashCode = name.hashCode();
                        if (hashCode != 89650992) {
                            if (hashCode == 1191572447 && name.equals("selector")) {
                                c = 0;
                            }
                            c = 65535;
                        } else {
                            if (name.equals("gradient")) {
                                c = 1;
                            }
                            c = 65535;
                        }
                        if (c != 0) {
                            if (c == 1) {
                                String name2 = xml.getName();
                                if (name2.equals("gradient")) {
                                    TypedArray U = U(resources, theme, asAttributeSet, tj.d);
                                    float Q = Q(U, xml, "startX", 8, 0.0f);
                                    float Q2 = Q(U, xml, "startY", 9, 0.0f);
                                    float Q3 = Q(U, xml, "endX", 10, 0.0f);
                                    float Q4 = Q(U, xml, "endY", 11, 0.0f);
                                    float Q5 = Q(U, xml, "centerX", 3, 0.0f);
                                    float Q6 = Q(U, xml, "centerY", 4, 0.0f);
                                    int S = S(U, xml, "type", 2, 0);
                                    int ab = ab(U, xml, "startColor", 0);
                                    boolean Y = Y(xml, "centerColor");
                                    int ab2 = ab(U, xml, "centerColor", 7);
                                    int ab3 = ab(U, xml, "endColor", 1);
                                    int S2 = S(U, xml, "tileMode", 6, 0);
                                    float Q7 = Q(U, xml, "gradientRadius", 5, 0.0f);
                                    U.recycle();
                                    int depth = xml.getDepth() + 1;
                                    ArrayList arrayList = new ArrayList(20);
                                    ArrayList arrayList2 = new ArrayList(20);
                                    while (true) {
                                        int next2 = xml.next();
                                        float f2 = Q5;
                                        if (next2 == 1) {
                                            f = Q2;
                                            break;
                                        }
                                        int depth2 = xml.getDepth();
                                        f = Q2;
                                        if (depth2 < depth && next2 == 3) {
                                            break;
                                        }
                                        if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                                            TypedArray U2 = U(resources, theme, asAttributeSet, tj.e);
                                            boolean hasValue = U2.hasValue(0);
                                            boolean hasValue2 = U2.hasValue(1);
                                            if (!hasValue || !hasValue2) {
                                                break;
                                            }
                                            int color = U2.getColor(0, 0);
                                            float f3 = U2.getFloat(1, 0.0f);
                                            U2.recycle();
                                            arrayList2.add(Integer.valueOf(color));
                                            arrayList.add(Float.valueOf(f3));
                                        }
                                        Q5 = f2;
                                        Q2 = f;
                                    }
                                    throw new XmlPullParserException(String.valueOf(xml.getPositionDescription()).concat(": <item> tag requires a 'color' attribute and a 'offset' attribute!"));
                                }
                                throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
                            }
                            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
                        }
                        ColorStateList b = uc.b(resources, xml, asAttributeSet, theme);
                        udVar = new ud(null, b, b.getDefaultColor());
                    } else if (next == 1) {
                        throw new XmlPullParserException("No start tag found");
                    }
                }
            } catch (Exception e) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
                udVar = null;
            }
        }
        return new ud(null, null, 0);
        if (udVar != null) {
            return udVar;
        }
        return new ud(null, null, 0);
    }

    public static int ad(int i) {
        if (i <= 4) {
            return 8;
        }
        return i + i;
    }

    private static int ae(FontStyle fontStyle, FontStyle fontStyle2) {
        int i;
        int abs = Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100;
        if (fontStyle.getSlant() == fontStyle2.getSlant()) {
            i = 0;
        } else {
            i = 2;
        }
        return abs + i;
    }

    private static void af(ArrayList arrayList, char c, float[] fArr) {
        arrayList.add(new un(c, fArr));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void s(Context context, int i, SparseArray sparseArray, SparseArray sparseArray2) {
        boolean z;
        int i2;
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            sj sjVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    int i3 = -1;
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                z = true;
                                break;
                            }
                            z = true;
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                z = true;
                                break;
                            }
                            z = true;
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                z = true;
                                break;
                            }
                            z = true;
                            break;
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                z = false;
                                break;
                            }
                            z = true;
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                z = true;
                                break;
                            }
                            z = true;
                            break;
                        default:
                            z = true;
                            break;
                    }
                    if (!z) {
                        if (!z) {
                            if (z) {
                                sr srVar = new sr();
                                int attributeCount = xml.getAttributeCount();
                                for (int i4 = 0; i4 < attributeCount; i4++) {
                                    String attributeName = xml.getAttributeName(i4);
                                    String attributeValue = xml.getAttributeValue(i4);
                                    if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                                        if (attributeValue.contains("/")) {
                                            i2 = context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName());
                                        } else {
                                            i2 = -1;
                                        }
                                        if (i2 == -1) {
                                            if (attributeValue.length() > 1) {
                                                i3 = Integer.parseInt(attributeValue.substring(1));
                                            } else {
                                                Log.e("ConstraintLayoutStates", "error in parsing id");
                                            }
                                        } else {
                                            i3 = i2;
                                        }
                                        srVar.d(context, xml);
                                        sparseArray2.put(i3, srVar);
                                    }
                                }
                            }
                        } else {
                            sk skVar = new sk(context, xml);
                            if (sjVar != null) {
                                sjVar.b.add(skVar);
                            }
                        }
                        continue;
                    } else {
                        sj sjVar2 = new sj(context, xml);
                        sparseArray.put(sjVar2.a, sjVar2);
                        sjVar = sjVar2;
                        continue;
                    }
                }
                continue;
            }
        } catch (IOException e) {
            Log.e("ConstraintLayoutStates", a.ak(i, "Error parsing resource: "), e);
        } catch (XmlPullParserException e2) {
            Log.e("ConstraintLayoutStates", a.ak(i, "Error parsing resource: "), e2);
        }
    }

    public static Intent t(Activity activity) {
        Intent parentActivityIntent = activity.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        String v = v(activity);
        if (v == null) {
            return null;
        }
        ComponentName componentName = new ComponentName(activity, v);
        try {
            if (w(activity, componentName) == null) {
                return Intent.makeMainActivity(componentName);
            }
            return new Intent().setComponent(componentName);
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("NavUtils", a.am(v, "getParentActivityIntent: bad parentActivityName '", "' in manifest"));
            return null;
        }
    }

    public static Intent u(Context context, ComponentName componentName) {
        String w = w(context, componentName);
        if (w == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), w);
        if (w(context, componentName2) == null) {
            return Intent.makeMainActivity(componentName2);
        }
        return new Intent().setComponent(componentName2);
    }

    public static String v(Activity activity) {
        try {
            return w(activity, activity.getComponentName());
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static String w(Context context, ComponentName componentName) {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, 269222528);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        if (activityInfo.metaData == null || (string = activityInfo.metaData.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) == '.') {
            return String.valueOf(context.getPackageName()).concat(string);
        }
        return string;
    }

    public static int x(AppOpsManager appOpsManager, String str, int i, String str2) {
        if (appOpsManager == null) {
            return 1;
        }
        return appOpsManager.checkOpNoThrow(str, i, str2);
    }

    public static Shader.TileMode y(int i) {
        if (i != 1) {
            if (i != 2) {
                return Shader.TileMode.CLAMP;
            }
            return Shader.TileMode.MIRROR;
        }
        return Shader.TileMode.REPEAT;
    }

    public static List z(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }

    public boolean d(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return false;
    }

    public boolean e(CoordinatorLayout coordinatorLayout, View view, int i) {
        return false;
    }

    public boolean f(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
        return false;
    }

    public boolean g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return false;
    }

    public boolean h(View view) {
        return false;
    }

    public boolean k(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        return false;
    }

    public boolean l(View view) {
        return false;
    }

    public void n(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
        iArr[0] = iArr[0] + i2;
        iArr[1] = iArr[1] + i3;
    }

    public Parcelable p(View view) {
        return View.BaseSavedState.EMPTY_STATE;
    }

    public boolean q(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
        return false;
    }

    public boolean r(View view, Rect rect) {
        return false;
    }

    public ta(Context context, AttributeSet attributeSet) {
    }

    public void b() {
    }

    public void a(td tdVar) {
    }

    public void j(CoordinatorLayout coordinatorLayout, View view) {
    }

    public void o(View view, Parcelable parcelable) {
    }

    public void i(CoordinatorLayout coordinatorLayout, View view, View view2) {
    }

    public void c(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
    }

    public void m(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int[] iArr, int i2) {
    }
}
