package j$.util.stream;

import java.security.PrivilegedAction;
/* renamed from: j$.util.stream.c4  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0084c4 implements PrivilegedAction {
    @Override // java.security.PrivilegedAction
    public final Object run() {
        return Boolean.valueOf(Boolean.getBoolean("org.openjdk.java.util.stream.tripwire"));
    }
}
