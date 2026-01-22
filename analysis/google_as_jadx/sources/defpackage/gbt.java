package defpackage;

import android.net.Uri;
import com.google.android.libraries.barhopper.Barcode;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: gbt  reason: default package */
/* loaded from: classes.dex */
public final class gbt {
    public static Uri a(gcs gcsVar, Optional optional) {
        Uri parse = Uri.parse("googleapp://lens");
        if (gcsVar != gcs.OVERVIEW_VISUAL_SEARCH_CHIP) {
            parse = parse.buildUpon().appendQueryParameter("lens_intent_type", gcsVar.e).build();
        }
        optional.isPresent();
        return parse;
    }

    public static int b(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case Barcode.PRODUCT /* 5 */:
                return 6;
            case Barcode.SMS /* 6 */:
                return 7;
            case Barcode.TEXT /* 7 */:
                return 8;
            case 8:
            default:
                return 0;
            case Barcode.WIFI /* 9 */:
                return 10;
            case Barcode.GEO /* 10 */:
                return 11;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return 12;
        }
    }

    public static void c(boolean z, lph lphVar, String str, Object... objArr) {
        if (z) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/smartrec/semanticintent/utils/LogUtils", "log", 53, "LogUtils.java")).R(str, objArr);
        } else {
            ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/smartrec/semanticintent/utils/LogUtils", "log", 55, "LogUtils.java")).R(str, objArr);
        }
    }
}
