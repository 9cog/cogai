package defpackage;

import android.os.Build;
import dalvik.system.VMStack;
/* compiled from: PG */
/* renamed from: lqw  reason: default package */
/* loaded from: classes.dex */
public final class lqw extends lqn {
    private static final boolean a = lqv.a();
    private static final boolean b;
    private static final lqm c;

    static {
        boolean z = true;
        if (Build.FINGERPRINT != null && !"robolectric".equals(Build.FINGERPRINT)) {
            z = false;
        }
        b = z;
        c = new lqu();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Class p() {
        return VMStack.getStackClass2();
    }

    static String q() {
        try {
            return VMStack.getStackClass2().getName();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean t() {
        try {
            Class.forName("dalvik.system.VMStack").getMethod("getStackClass2", null);
            return lqv.class.getName().equals(q());
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // defpackage.lqn
    protected lpp e(String str) {
        if (lqz.d.get() != null) {
            return ((lqs) lqz.d.get()).a(str);
        }
        int length = str.length();
        while (true) {
            length--;
            if (length >= 0) {
                char charAt = str.charAt(length);
                if (charAt == '$') {
                    str = str.replace('$', '.');
                    break;
                } else if (charAt == '.') {
                    break;
                }
            } else {
                break;
            }
        }
        lqz lqzVar = new lqz(str);
        lqy.a.offer(lqzVar);
        if (lqz.d.get() == null) {
            return lqzVar;
        }
        lqz.c();
        return lqzVar;
    }

    @Override // defpackage.lqn
    protected lqm h() {
        return c;
    }

    @Override // defpackage.lqn
    protected lre j() {
        return lra.a;
    }

    @Override // defpackage.lqn
    protected String m() {
        return "platform: Android";
    }
}
