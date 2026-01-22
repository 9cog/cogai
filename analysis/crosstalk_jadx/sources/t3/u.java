package t3;
/* loaded from: classes.dex */
public final class u {
    public static int a(int i10) {
        boolean z9;
        if (i10 != 0 && i10 != 1) {
            if (i10 != 2) {
                z9 = false;
                b3.r.c(z9, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i10));
                return i10;
            }
            i10 = 2;
        }
        z9 = true;
        b3.r.c(z9, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i10));
        return i10;
    }

    public static String b(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    return "THROTTLE_NEVER";
                }
                throw new IllegalArgumentException();
            }
            return "THROTTLE_ALWAYS";
        }
        return "THROTTLE_BACKGROUND";
    }
}
