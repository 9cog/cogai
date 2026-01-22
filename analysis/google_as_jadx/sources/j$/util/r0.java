package j$.util;

import java.security.AccessController;
/* loaded from: classes2.dex */
abstract class r0 {
    static final boolean a = ((Boolean) AccessController.doPrivileged(new j$.sun.security.action.a(1))).booleanValue();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Class cls, String str) {
        String valueOf = String.valueOf(cls);
        throw new UnsupportedOperationException(valueOf + " tripwire tripped but logging not supported: " + str);
    }
}
