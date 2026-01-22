package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.TextView;
import com.google.android.libraries.barhopper.Barcode;
import j$.util.Optional;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
/* compiled from: PG */
/* renamed from: wr  reason: default package */
/* loaded from: classes.dex */
public class wr {
    public wr() {
    }

    public static View.AccessibilityDelegate a(View view) {
        return view.getAccessibilityDelegate();
    }

    public static void b(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
        view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i, i2);
    }

    public static void c(TextView textView, int i) {
        wl.r(i);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i != fontMetricsInt) {
            textView.setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }

    public static void d(ActionMode.Callback callback) {
        if (!(callback instanceof yk)) {
            return;
        }
        yk ykVar = (yk) callback;
        throw null;
    }

    public static aco h(ack ackVar) {
        if (ackVar instanceof aat) {
            return ((aat) ackVar).L();
        }
        return acm.a;
    }

    public static Interpolator k(Context context, int i) {
        Interpolator loadInterpolator = AnimationUtils.loadInterpolator(context, i);
        wl.u(loadInterpolator, "Failed to parse interpolator, no start tag found");
        return loadInterpolator;
    }

    public static void l(String str) {
        ogo.e(str, "label");
        Trace.beginSection(n(str));
    }

    public static void m(String str, int i) {
        ogo.e(str, "counterName");
        String n = n(str);
        ogo.e(n, "counterName");
        Trace.setCounter(n, i);
    }

    public static String n(String str) {
        String str2;
        if (str.length() <= 127) {
            str2 = str;
        } else {
            str2 = null;
        }
        if (str2 == null) {
            String substring = str.substring(0, 127);
            ogo.d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            return substring;
        }
        return str2;
    }

    public static /* synthetic */ String o(int i) {
        switch (i) {
            case 2:
                return "SOUND_TYPE_UNSPECIFIED";
            case 3:
                return "SOUND_TYPE_SPEECH";
            case 4:
                return "SOUND_TYPE_APPLAUSE";
            case Barcode.PRODUCT /* 5 */:
                return "SOUND_TYPE_BABBLING";
            case Barcode.SMS /* 6 */:
                return "SOUND_TYPE_BELL";
            case Barcode.TEXT /* 7 */:
                return "SOUND_TYPE_BITING";
            case 8:
                return "SOUND_TYPE_BREATHING";
            case Barcode.WIFI /* 9 */:
                return "SOUND_TYPE_CACKLE";
            case Barcode.GEO /* 10 */:
                return "SOUND_TYPE_CHANT";
            case Barcode.CALENDAR_EVENT /* 11 */:
                return "SOUND_TYPE_CHEERING";
            case Barcode.DRIVER_LICENSE /* 12 */:
                return "SOUND_TYPE_CHEWING_MASTICATION";
            case Barcode.BOARDING_PASS /* 13 */:
                return "SOUND_TYPE_CHILDREN_SHOUTING";
            case 14:
                return "SOUND_TYPE_CHOIR";
            case 15:
                return "SOUND_TYPE_CHUCKLE";
            case 16:
                return "SOUND_TYPE_CHUCKLE_CHORTLE";
            case 17:
                return "SOUND_TYPE_CLAPPING";
            case 18:
                return "SOUND_TYPE_COUGH";
            case 19:
                return "SOUND_TYPE_CRYING_SOBBING";
            case 20:
                return "SOUND_TYPE_GARGLING";
            case 21:
                return "SOUND_TYPE_GASP";
            case 22:
                return "SOUND_TYPE_GIGGLE";
            case 23:
                return "SOUND_TYPE_GROAN";
            case 24:
                return "SOUND_TYPE_GRUNT";
            case 25:
                return "SOUND_TYPE_HICCUP";
            case 26:
                return "SOUND_TYPE_HUMAN_GROUP_ACTIONS";
            case 27:
                return "SOUND_TYPE_HUMAN_SOUNDS";
            case 28:
                return "SOUND_TYPE_HUMAN_VOICE";
            case 29:
                return "SOUND_TYPE_HUMMING";
            case 30:
                return "SOUND_TYPE_LAUGHTER";
            case 31:
                return "SOUND_TYPE_MOAN";
            case 32:
                return "SOUND_TYPE_MUSIC";
            case 33:
                return "SOUND_TYPE_PANT";
            case 34:
                return "SOUND_TYPE_RAPPING";
            case 35:
                return "SOUND_TYPE_SCREAMING";
            case 36:
                return "SOUND_TYPE_SHOUT";
            case 37:
                return "SOUND_TYPE_SHRIEK";
            case 38:
                return "SOUND_TYPE_SIGH";
            case 39:
                return "SOUND_TYPE_SINGING";
            case 40:
                return "SOUND_TYPE_SNEEZE";
            case 41:
                return "SOUND_TYPE_SNICKER";
            case 42:
                return "SOUND_TYPE_SNIFF";
            case 43:
                return "SOUND_TYPE_SNORING";
            case 44:
                return "SOUND_TYPE_SNORT";
            case 45:
                return "SOUND_TYPE_SOB";
            case 46:
                return "SOUND_TYPE_STOMACH_RUMBLE";
            case 47:
                return "SOUND_TYPE_THROAT_CLEARING";
            case 48:
                return "SOUND_TYPE_VEHICLE";
            case 49:
                return "SOUND_TYPE_WAIL";
            case 50:
                return "SOUND_TYPE_WHEEZE";
            case 51:
                return "SOUND_TYPE_WHIMPER";
            case 52:
                return "SOUND_TYPE_WHISPERING";
            case 53:
                return "SOUND_TYPE_WHISTLING";
            case 54:
                return "SOUND_TYPE_WHOOP";
            case 55:
                return "SOUND_TYPE_YAWN";
            case 56:
                return "SOUND_TYPE_YELL";
            case 57:
                return "SOUND_TYPE_YELP";
            case 58:
                return "SOUND_TYPE_YODELING";
            default:
                return "UNRECOGNIZED";
        }
    }

    public static int p(int i) {
        switch (i) {
            case 0:
                return 2;
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 5;
            case 4:
                return 6;
            case Barcode.PRODUCT /* 5 */:
                return 7;
            case Barcode.SMS /* 6 */:
                return 8;
            case Barcode.TEXT /* 7 */:
                return 9;
            case 8:
                return 10;
            case Barcode.WIFI /* 9 */:
                return 11;
            case Barcode.GEO /* 10 */:
                return 12;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return 13;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return 14;
            case Barcode.BOARDING_PASS /* 13 */:
                return 15;
            case 14:
                return 16;
            case 15:
                return 17;
            case 16:
                return 18;
            case 17:
                return 19;
            case 18:
                return 20;
            case 19:
                return 21;
            case 20:
                return 22;
            case 21:
                return 23;
            case 22:
                return 24;
            case 23:
                return 25;
            case 24:
                return 26;
            case 25:
                return 27;
            case 26:
                return 28;
            case 27:
                return 29;
            case 28:
                return 30;
            case 29:
                return 31;
            case 30:
                return 32;
            case 31:
                return 33;
            case 32:
                return 34;
            case 33:
                return 35;
            case 34:
                return 36;
            case 35:
                return 37;
            case 36:
                return 38;
            case 37:
                return 39;
            case 38:
                return 40;
            case 39:
                return 41;
            case 40:
                return 42;
            case 41:
                return 43;
            case 42:
                return 44;
            case 43:
                return 45;
            case 44:
                return 46;
            case 45:
                return 47;
            case 46:
                return 48;
            case 47:
                return 49;
            case 48:
                return 50;
            case 49:
                return 51;
            case 50:
                return 52;
            case 51:
                return 53;
            case 52:
                return 54;
            case 53:
                return 55;
            case 54:
                return 56;
            case 55:
                return 57;
            case 56:
                return 58;
            default:
                return 0;
        }
    }

    public static Optional q(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        try {
            return Optional.of(packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 0)).toString());
        } catch (PackageManager.NameNotFoundException unused) {
            return Optional.empty();
        }
    }

    public static long r(cav cavVar) {
        ogo.e(cavVar, "<this>");
        return cavVar.a;
    }

    public static String s(String str) {
        return str.replaceAll("\\s+", " ").trim().replaceAll("[^a-zA-Z0-9 ]", "").toLowerCase(Locale.ROOT);
    }

    public static boolean t(gbj gbjVar) {
        if (gbjVar != gbj.KEYBOARD_ONLY && gbjVar != gbj.SUPPORT_ALL) {
            return false;
        }
        return true;
    }

    public static void u(bre breVar) {
        breVar.getClass().getSimpleName();
    }

    public static brc v(brc brcVar) {
        if (w(brcVar)) {
            return brcVar;
        }
        HashSet hashSet = new HashSet();
        brc f = brcVar.f();
        int i = 0;
        while (f != null) {
            if (i > 10 || hashSet.contains(f.k())) {
                return null;
            }
            hashSet.add(f.k());
            if (w(f)) {
                break;
            }
            f = f.f();
            i++;
        }
        return f;
    }

    public static boolean w(brc brcVar) {
        if (brcVar.f() == null) {
            return true;
        }
        return false;
    }

    public Set e(String str, Set set) {
        throw null;
    }

    public void f(String str, int i) {
        throw null;
    }

    public void g(String str, Set set) {
        throw null;
    }

    public boolean i() {
        return false;
    }

    public boolean j(int[] iArr) {
        return false;
    }

    public wr(char[] cArr) {
    }
}
