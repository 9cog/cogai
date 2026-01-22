package j$.util.stream;

import java.security.AccessController;
import java.security.PrivilegedAction;
/* renamed from: j$.util.stream.d4  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
abstract class AbstractC0090d4 {
    static final boolean a = ((Boolean) AccessController.doPrivileged((PrivilegedAction<Object>) new Object())).booleanValue();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Class cls, String str) {
        String valueOf = String.valueOf(cls);
        throw new UnsupportedOperationException(valueOf + " tripwire tripped but logging not supported: " + str);
    }
}
