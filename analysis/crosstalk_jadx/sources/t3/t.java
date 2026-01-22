package t3;

import com.pichillilorenzo.flutter_inappwebview_android.R;
/* loaded from: classes.dex */
public final class t {
    public static int a(int i10) {
        boolean z9;
        if (i10 != 100 && i10 != 102 && i10 != 104) {
            if (i10 != 105) {
                z9 = false;
                b3.r.c(z9, "priority %d must be a Priority.PRIORITY_* constant", Integer.valueOf(i10));
                return i10;
            }
            i10 = R.styleable.AppCompatTheme_textAppearanceListItemSmall;
        }
        z9 = true;
        b3.r.c(z9, "priority %d must be a Priority.PRIORITY_* constant", Integer.valueOf(i10));
        return i10;
    }

    public static String b(int i10) {
        if (i10 != 100) {
            if (i10 != 102) {
                if (i10 != 104) {
                    if (i10 == 105) {
                        return "PASSIVE";
                    }
                    throw new IllegalArgumentException();
                }
                return "LOW_POWER";
            }
            return "BALANCED_POWER_ACCURACY";
        }
        return "HIGH_ACCURACY";
    }
}
