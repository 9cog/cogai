package defpackage;

import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.libraries.barhopper.Barcode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: fpk  reason: default package */
/* loaded from: classes.dex */
public final class fpk {
    public static final /* synthetic */ int a = 0;
    private static final lph b = flo.a;

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0077, code lost:
        if (r1.getClassName().equals("com.google.android.apps.miphone.aiai.matchmaker.LensIntentReceiver") == false) goto L175;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0213  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static fpe a(Intent intent, boolean z) {
        ComponentName component;
        Bundle extras;
        mns createBuilder = fpe.a.createBuilder();
        String action = intent.getAction();
        if (action != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fpe fpeVar = (fpe) createBuilder.b;
            fpeVar.b |= 4;
            fpeVar.f = action;
        }
        Uri data = intent.getData();
        if (data != null) {
            String uri = data.toString();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fpe fpeVar2 = (fpe) createBuilder.b;
            uri.getClass();
            fpeVar2.b |= 8;
            fpeVar2.g = uri;
        }
        Uri data2 = intent.getData();
        if (data2 == null || !data2.toString().startsWith("googleapp://lens")) {
            if (intent.getComponent() != null) {
                ComponentName component2 = intent.getComponent();
                hgz.at(component2);
            }
            ComponentName component3 = intent.getComponent();
            if (component3 != null) {
                String className = component3.getClassName();
                if (className.equals("com.google.android.apps.miphone.aiai.matchmaker.CopyIntentReceiver")) {
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    fpe fpeVar3 = (fpe) createBuilder.b;
                    fpeVar3.j = 1;
                    fpeVar3.b |= 64;
                } else if (className.equals("com.google.android.apps.miphone.aiai.matchmaker.ImageIntentReceiver")) {
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    fpe fpeVar4 = (fpe) createBuilder.b;
                    fpeVar4.j = 2;
                    fpeVar4.b |= 64;
                } else if (className.equals("com.google.android.apps.miphone.aiai.matchmaker.SaveIntentReceiver")) {
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    fpe fpeVar5 = (fpe) createBuilder.b;
                    fpeVar5.j = 4;
                    fpeVar5.b |= 64;
                } else if (className.equals("com.google.android.apps.miphone.aiai.matchmaker.CopyImageIntentReceiver")) {
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    fpe fpeVar6 = (fpe) createBuilder.b;
                    fpeVar6.j = 5;
                    fpeVar6.b |= 64;
                } else if (className.equals("com.google.android.apps.miphone.aiai.matchmaker.searchImageIntentReceiver")) {
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    fpe fpeVar7 = (fpe) createBuilder.b;
                    fpeVar7.j = 7;
                    fpeVar7.b |= 64;
                } else if (className.equals("com.google.android.apps.miphone.aiai.matchmaker.wifiConnectIntentReceiver")) {
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    fpe fpeVar8 = (fpe) createBuilder.b;
                    fpeVar8.j = 8;
                    fpeVar8.b |= 64;
                } else if (className.equals("com.google.android.apps.miphone.aiai.matchmaker.feedbackMsgIntentReceiver")) {
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    fpe fpeVar9 = (fpe) createBuilder.b;
                    fpeVar9.j = 9;
                    fpeVar9.b |= 64;
                }
            }
            component = intent.getComponent();
            if (component == null) {
                String packageName = component.getPackageName();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                fpe fpeVar10 = (fpe) createBuilder.b;
                packageName.getClass();
                fpeVar10.b |= 1;
                fpeVar10.d = packageName;
                String className2 = component.getClassName();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                fpe fpeVar11 = (fpe) createBuilder.b;
                className2.getClass();
                fpeVar11.b |= 2;
                fpeVar11.e = className2;
            } else if (!TextUtils.isEmpty(intent.getPackage())) {
                String str = intent.getPackage();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                fpe fpeVar12 = (fpe) createBuilder.b;
                str.getClass();
                fpeVar12.b |= 1;
                fpeVar12.d = str;
            }
            if (intent.getType() != null) {
                String type = intent.getType();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                fpe fpeVar13 = (fpe) createBuilder.b;
                type.getClass();
                fpeVar13.b |= 16;
                fpeVar13.h = type;
            }
            if (intent.getFlags() != 0) {
                int flags = intent.getFlags();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                fpe fpeVar14 = (fpe) createBuilder.b;
                fpeVar14.b |= 32;
                fpeVar14.i = flags;
            }
            extras = intent.getExtras();
            if (extras != null) {
                for (String str2 : extras.keySet()) {
                    Object obj = extras.get(str2);
                    if (obj instanceof String) {
                        mns createBuilder2 = fpf.a.createBuilder();
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        mnz mnzVar = createBuilder2.b;
                        fpf fpfVar = (fpf) mnzVar;
                        str2.getClass();
                        fpfVar.b |= 1;
                        fpfVar.c = str2;
                        if (!mnzVar.isMutable()) {
                            createBuilder2.o();
                        }
                        mnz mnzVar2 = createBuilder2.b;
                        fpf fpfVar2 = (fpf) mnzVar2;
                        fpfVar2.d = 1;
                        fpfVar2.b |= 2;
                        String str3 = (String) obj;
                        if (!mnzVar2.isMutable()) {
                            createBuilder2.o();
                        }
                        fpf fpfVar3 = (fpf) createBuilder2.b;
                        str3.getClass();
                        fpfVar3.b |= 4;
                        fpfVar3.e = str3;
                        createBuilder.am(createBuilder2);
                    } else if (obj instanceof Integer) {
                        mns createBuilder3 = fpf.a.createBuilder();
                        if (!createBuilder3.b.isMutable()) {
                            createBuilder3.o();
                        }
                        mnz mnzVar3 = createBuilder3.b;
                        fpf fpfVar4 = (fpf) mnzVar3;
                        str2.getClass();
                        fpfVar4.b |= 1;
                        fpfVar4.c = str2;
                        if (!mnzVar3.isMutable()) {
                            createBuilder3.o();
                        }
                        fpf fpfVar5 = (fpf) createBuilder3.b;
                        fpfVar5.d = 2;
                        fpfVar5.b |= 2;
                        int intValue = ((Integer) obj).intValue();
                        if (!createBuilder3.b.isMutable()) {
                            createBuilder3.o();
                        }
                        fpf fpfVar6 = (fpf) createBuilder3.b;
                        fpfVar6.b |= 8;
                        fpfVar6.f = intValue;
                        createBuilder.am(createBuilder3);
                    } else if (obj instanceof Float) {
                        mns createBuilder4 = fpf.a.createBuilder();
                        if (!createBuilder4.b.isMutable()) {
                            createBuilder4.o();
                        }
                        mnz mnzVar4 = createBuilder4.b;
                        fpf fpfVar7 = (fpf) mnzVar4;
                        str2.getClass();
                        fpfVar7.b |= 1;
                        fpfVar7.c = str2;
                        if (!mnzVar4.isMutable()) {
                            createBuilder4.o();
                        }
                        fpf fpfVar8 = (fpf) createBuilder4.b;
                        fpfVar8.d = 3;
                        fpfVar8.b |= 2;
                        float floatValue = ((Float) obj).floatValue();
                        if (!createBuilder4.b.isMutable()) {
                            createBuilder4.o();
                        }
                        fpf fpfVar9 = (fpf) createBuilder4.b;
                        fpfVar9.b |= 16;
                        fpfVar9.g = floatValue;
                        createBuilder.am(createBuilder4);
                    } else if (obj instanceof Long) {
                        mns createBuilder5 = fpf.a.createBuilder();
                        if (!createBuilder5.b.isMutable()) {
                            createBuilder5.o();
                        }
                        mnz mnzVar5 = createBuilder5.b;
                        fpf fpfVar10 = (fpf) mnzVar5;
                        str2.getClass();
                        fpfVar10.b |= 1;
                        fpfVar10.c = str2;
                        if (!mnzVar5.isMutable()) {
                            createBuilder5.o();
                        }
                        fpf fpfVar11 = (fpf) createBuilder5.b;
                        fpfVar11.d = 4;
                        fpfVar11.b |= 2;
                        long longValue = ((Long) obj).longValue();
                        if (!createBuilder5.b.isMutable()) {
                            createBuilder5.o();
                        }
                        fpf fpfVar12 = (fpf) createBuilder5.b;
                        fpfVar12.b |= 32;
                        fpfVar12.h = longValue;
                        createBuilder.am(createBuilder5);
                    } else if (obj instanceof Boolean) {
                        mns createBuilder6 = fpf.a.createBuilder();
                        if (!createBuilder6.b.isMutable()) {
                            createBuilder6.o();
                        }
                        mnz mnzVar6 = createBuilder6.b;
                        fpf fpfVar13 = (fpf) mnzVar6;
                        str2.getClass();
                        fpfVar13.b |= 1;
                        fpfVar13.c = str2;
                        if (!mnzVar6.isMutable()) {
                            createBuilder6.o();
                        }
                        fpf fpfVar14 = (fpf) createBuilder6.b;
                        fpfVar14.d = 7;
                        fpfVar14.b |= 2;
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        if (!createBuilder6.b.isMutable()) {
                            createBuilder6.o();
                        }
                        fpf fpfVar15 = (fpf) createBuilder6.b;
                        fpfVar15.b |= 64;
                        fpfVar15.i = booleanValue;
                        createBuilder.am(createBuilder6);
                    } else if (obj instanceof Uri) {
                        mns createBuilder7 = fpf.a.createBuilder();
                        if (!createBuilder7.b.isMutable()) {
                            createBuilder7.o();
                        }
                        mnz mnzVar7 = createBuilder7.b;
                        fpf fpfVar16 = (fpf) mnzVar7;
                        str2.getClass();
                        fpfVar16.b |= 1;
                        fpfVar16.c = str2;
                        if (!mnzVar7.isMutable()) {
                            createBuilder7.o();
                        }
                        fpf fpfVar17 = (fpf) createBuilder7.b;
                        fpfVar17.d = 6;
                        fpfVar17.b |= 2;
                        String uri2 = ((Uri) obj).toString();
                        if (!createBuilder7.b.isMutable()) {
                            createBuilder7.o();
                        }
                        fpf fpfVar18 = (fpf) createBuilder7.b;
                        uri2.getClass();
                        fpfVar18.b |= 256;
                        fpfVar18.k = uri2;
                        createBuilder.am(createBuilder7);
                    } else if (obj instanceof Intent) {
                        if (z) {
                            mns createBuilder8 = fpf.a.createBuilder();
                            if (!createBuilder8.b.isMutable()) {
                                createBuilder8.o();
                            }
                            mnz mnzVar8 = createBuilder8.b;
                            fpf fpfVar19 = (fpf) mnzVar8;
                            str2.getClass();
                            fpfVar19.b |= 1;
                            fpfVar19.c = str2;
                            if (!mnzVar8.isMutable()) {
                                createBuilder8.o();
                            }
                            fpf fpfVar20 = (fpf) createBuilder8.b;
                            fpfVar20.d = 5;
                            fpfVar20.b |= 2;
                            fpe a2 = a((Intent) obj, false);
                            if (!createBuilder8.b.isMutable()) {
                                createBuilder8.o();
                            }
                            fpf fpfVar21 = (fpf) createBuilder8.b;
                            a2.getClass();
                            fpfVar21.j = a2;
                            fpfVar21.b |= 128;
                            createBuilder.am(createBuilder8);
                        } else {
                            throw new IllegalArgumentException("Only ONE level of nested intent is allowed");
                        }
                    } else if (obj != null) {
                        throw new IllegalArgumentException("Unsupported intent extra type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
                    } else {
                        throw new IllegalArgumentException("Null intent extra for key ".concat(String.valueOf(str2)));
                    }
                }
            }
            return (fpe) createBuilder.m();
        }
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fpe fpeVar15 = (fpe) createBuilder.b;
        fpeVar15.j = 3;
        fpeVar15.b |= 64;
        component = intent.getComponent();
        if (component == null) {
        }
        if (intent.getType() != null) {
        }
        if (intent.getFlags() != 0) {
        }
        extras = intent.getExtras();
        if (extras != null) {
        }
        return (fpe) createBuilder.m();
    }

    @Deprecated
    public static fpy b(fpw fpwVar, List list) {
        Iterator it = list.iterator();
        int i = -1;
        int i2 = -1;
        while (it.hasNext()) {
            int intValue = ((Integer) it.next()).intValue();
            if (intValue >= 0 && intValue < ((lmc) fpwVar.a()).c) {
                fpv fpvVar = (fpv) fpwVar.a().get(intValue);
                if (i < 0) {
                    i = fpvVar.c;
                    i2 = fpvVar.d;
                } else {
                    i = Math.min(i, fpvVar.c);
                    i2 = Math.max(i2, fpvVar.d);
                }
            }
        }
        if (i >= 0 && i2 >= 0) {
            fpy fpyVar = fpy.a;
            return new fpq(i, i2, false, 0);
        }
        return null;
    }

    @Deprecated
    public static List c(fpw fpwVar, fpy fpyVar) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ((lmc) fpwVar.a()).c; i++) {
            fpv fpvVar = (fpv) fpwVar.a().get(i);
            if (dor.R(fpyVar, fpvVar.c, fpvVar.d)) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    @Deprecated
    public static foz d(fpw fpwVar, fpx fpxVar, int i, Map map, Map map2, int i2, String str) {
        String str2;
        String str3 = fpxVar.a;
        if (str3.isEmpty()) {
            str3 = dor.ab("ent_");
        }
        ((lpe) b.l().j("com/google/android/apps/miphone/aiai/matchmaker/common/ApiEntityUtils", "extractEntity", 78, "ApiEntityUtils.java")).v("ApiEntityUtils.extractEntities textEntity: %s", fpxVar);
        mns createBuilder = foz.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        foz fozVar = (foz) mnzVar;
        fozVar.b |= 1;
        fozVar.c = str3;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        foz fozVar2 = (foz) mnzVar2;
        fozVar2.b |= 64;
        fozVar2.k = i;
        int i3 = fpxVar.d;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        foz fozVar3 = (foz) mnzVar3;
        fozVar3.b |= 128;
        fozVar3.l = i3;
        boolean z = !fpxVar.g;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar4 = createBuilder.b;
        foz fozVar4 = (foz) mnzVar4;
        fozVar4.b |= 256;
        fozVar4.m = z;
        int i4 = fpxVar.h;
        if (!mnzVar4.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar5 = createBuilder.b;
        foz fozVar5 = (foz) mnzVar5;
        fozVar5.b |= 512;
        fozVar5.n = i4;
        switch (fpxVar.l) {
            case 1:
                str2 = "UNKNOWN_ANNOTATION_SOURCE";
                break;
            case 2:
                str2 = "WEBREF";
                break;
            case 3:
                str2 = "SAFT";
                break;
            case 4:
                str2 = "TEXT_CLASSIFIER";
                break;
            case Barcode.PRODUCT /* 5 */:
                str2 = "GENERIC";
                break;
            case Barcode.SMS /* 6 */:
                str2 = "IMAGE_CLASSIFIER";
                break;
            case Barcode.TEXT /* 7 */:
                str2 = "ANDROIDTC";
                break;
            case 8:
                str2 = "AIAIAUGMENTEDTC";
                break;
            case Barcode.WIFI /* 9 */:
                str2 = "AIAIWEBREFTC";
                break;
            default:
                str2 = "AIAITC";
                break;
        }
        if (!mnzVar5.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar6 = createBuilder.b;
        foz fozVar6 = (foz) mnzVar6;
        fozVar6.b |= 8;
        fozVar6.h = str2;
        if (!mnzVar6.isMutable()) {
            createBuilder.o();
        }
        foz fozVar7 = (foz) createBuilder.b;
        fozVar7.b |= 4;
        fozVar7.g = "UNKNOWN_ANNOTATION_TYPE";
        String name = fpxVar.f.name();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar7 = createBuilder.b;
        foz fozVar8 = (foz) mnzVar7;
        name.getClass();
        fozVar8.b |= 16;
        fozVar8.i = name;
        if (!mnzVar7.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar8 = createBuilder.b;
        foz fozVar9 = (foz) mnzVar8;
        fozVar9.s = i2 - 1;
        fozVar9.b |= 16384;
        fpy fpyVar = fpxVar.b;
        if (!mnzVar8.isMutable()) {
            createBuilder.o();
        }
        int i5 = fpyVar.b;
        mnz mnzVar9 = createBuilder.b;
        foz fozVar10 = (foz) mnzVar9;
        fozVar10.b |= 2048;
        fozVar10.p = i5;
        fpy fpyVar2 = fpxVar.b;
        if (!mnzVar9.isMutable()) {
            createBuilder.o();
        }
        int i6 = fpyVar2.c;
        mnz mnzVar10 = createBuilder.b;
        foz fozVar11 = (foz) mnzVar10;
        fozVar11.b |= 4096;
        fozVar11.q = i6;
        int i7 = fpxVar.i;
        if (!mnzVar10.isMutable()) {
            createBuilder.o();
        }
        foz fozVar12 = (foz) createBuilder.b;
        fozVar12.b |= 1024;
        fozVar12.o = i7;
        String str4 = fpxVar.c;
        fpy fpyVar3 = fpxVar.b;
        mns createBuilder2 = fpa.a.createBuilder();
        for (int i8 = 0; i8 < ((lmc) fpwVar.a()).c; i8++) {
            fpv fpvVar = (fpv) fpwVar.a().get(i8);
            if (dor.R(fpyVar3, fpvVar.c, fpvVar.d)) {
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                fpa fpaVar = (fpa) createBuilder2.b;
                str.getClass();
                fpaVar.b |= 1;
                fpaVar.d = str;
                mns createBuilder3 = fow.a.createBuilder();
                fpg X = dor.X(fpvVar.b);
                if (!createBuilder3.b.isMutable()) {
                    createBuilder3.o();
                }
                mnz mnzVar11 = createBuilder3.b;
                fow fowVar = (fow) mnzVar11;
                X.getClass();
                fowVar.c = X;
                fowVar.b |= 1;
                String str5 = fpvVar.a;
                if (!mnzVar11.isMutable()) {
                    createBuilder3.o();
                }
                mnz mnzVar12 = createBuilder3.b;
                fow fowVar2 = (fow) mnzVar12;
                fowVar2.b |= 2;
                fowVar2.d = str5;
                int i9 = fpvVar.e;
                if (!mnzVar12.isMutable()) {
                    createBuilder3.o();
                }
                mnz mnzVar13 = createBuilder3.b;
                fow fowVar3 = (fow) mnzVar13;
                fowVar3.b |= 8;
                fowVar3.f = i9;
                int i10 = fpvVar.f;
                if (!mnzVar13.isMutable()) {
                    createBuilder3.o();
                }
                mnz mnzVar14 = createBuilder3.b;
                fow fowVar4 = (fow) mnzVar14;
                fowVar4.b = 32 | fowVar4.b;
                fowVar4.h = i10;
                if (!mnzVar14.isMutable()) {
                    createBuilder3.o();
                }
                fow fowVar5 = (fow) createBuilder3.b;
                fowVar5.e = 1;
                fowVar5.b |= 4;
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                fpa fpaVar2 = (fpa) createBuilder2.b;
                fow fowVar6 = (fow) createBuilder3.m();
                fowVar6.getClass();
                fpaVar2.b();
                fpaVar2.c.add(fowVar6);
                createBuilder2.H(i8);
            }
        }
        createBuilder.G((fpa) createBuilder2.m());
        String trim = str4.replace('\n', ' ').trim();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        foz fozVar13 = (foz) createBuilder.b;
        trim.getClass();
        fozVar13.b |= 2;
        fozVar13.f = trim;
        e(createBuilder, fpxVar.e, map, map2);
        return (foz) createBuilder.m();
    }

    public static void e(mns mnsVar, lgq lgqVar, Map map, Map map2) {
        for (int i = 0; i < ((lmc) lgqVar).c; i++) {
            fpt fptVar = (fpt) lgqVar.get(i);
            mns createBuilder = fov.a.createBuilder();
            String ab = dor.ab("act_group_");
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar = createBuilder.b;
            fov fovVar = (fov) mnzVar;
            fovVar.b |= 1;
            fovVar.c = ab;
            String str = fptVar.a;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar2 = createBuilder.b;
            fov fovVar2 = (fov) mnzVar2;
            fovVar2.b |= 2;
            fovVar2.d = str;
            boolean z = fptVar.c;
            if (!mnzVar2.isMutable()) {
                createBuilder.o();
            }
            fov fovVar3 = (fov) createBuilder.b;
            fovVar3.b |= 8;
            fovVar3.g = z;
            lgq lgqVar2 = fptVar.b;
            if (((lmc) lgqVar2).c > 0) {
                fps fpsVar = (fps) lgqVar2.get(0);
                String ab2 = dor.ab("act_");
                mns createBuilder2 = fou.a.createBuilder();
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                mnz mnzVar3 = createBuilder2.b;
                fou fouVar = (fou) mnzVar3;
                fouVar.b |= 1;
                fouVar.c = ab2;
                String str2 = fptVar.a;
                if (!mnzVar3.isMutable()) {
                    createBuilder2.o();
                }
                fou fouVar2 = (fou) createBuilder2.b;
                fouVar2.b |= 2;
                fouVar2.d = str2;
                fpsVar.e.isPresent();
                if (fpsVar.a.isPresent()) {
                    fpe a2 = a((Intent) fpsVar.a.get(), true);
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    fou fouVar3 = (fou) createBuilder2.b;
                    a2.getClass();
                    fouVar3.h = a2;
                    fouVar3.b |= 32;
                } else if (fpsVar.b.isPresent()) {
                    fpsVar.d.isPresent();
                }
                if (fpsVar.b.isPresent()) {
                    map2.put(ab2, fpsVar.b.get());
                }
                if (!TextUtils.isEmpty(ab2) && fpsVar.c.isPresent() && !map.containsKey(ab2)) {
                    Drawable drawable = (Drawable) fpsVar.c.get();
                    if (drawable instanceof BitmapDrawable) {
                        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                        if (bitmap != null) {
                            map.put(ab2, bitmap);
                        }
                    } else {
                        Bitmap createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                        drawable.draw(canvas);
                        map.put(ab2, createBitmap);
                    }
                }
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                fov fovVar4 = (fov) createBuilder.b;
                fou fouVar4 = (fou) createBuilder2.m();
                fouVar4.getClass();
                fovVar4.e = fouVar4;
                fovVar4.b |= 4;
            }
            if (!mnsVar.b.isMutable()) {
                mnsVar.o();
            }
            foz fozVar = (foz) mnsVar.b;
            fov fovVar5 = (fov) createBuilder.m();
            foz fozVar2 = foz.a;
            fovVar5.getClass();
            fozVar.a();
            fozVar.d.add(fovVar5);
        }
    }
}
