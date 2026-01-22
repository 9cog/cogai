package defpackage;

import android.content.Context;
import android.os.UserManager;
import android.util.Log;
/* compiled from: PG */
/* renamed from: hsw  reason: default package */
/* loaded from: classes.dex */
public final class hsw {
    public static final /* synthetic */ int a = 0;
    private static UserManager b = null;
    private static volatile boolean c = false;

    private hsw() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0037, code lost:
        if (r3.isUserRunning(android.os.Process.myUserHandle()) == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0039, code lost:
        r5 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(Context context) {
        boolean z;
        if (c) {
            return true;
        }
        synchronized (hsw.class) {
            if (c) {
                return true;
            }
            int i = 1;
            while (true) {
                z = false;
                if (i > 2) {
                    break;
                }
                if (b == null) {
                    b = (UserManager) context.getSystemService(UserManager.class);
                }
                UserManager userManager = b;
                if (userManager == null) {
                    z = true;
                    break;
                }
                try {
                    if (userManager.isUserUnlocked()) {
                        break;
                    }
                } catch (NullPointerException e) {
                    Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e);
                    b = null;
                    i++;
                }
            }
            if (z) {
                b = null;
            }
            if (z) {
                c = true;
            }
            return z;
        }
    }
}
