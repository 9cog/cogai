package defpackage;

import java.nio.charset.Charset;
/* compiled from: PG */
/* renamed from: nhq  reason: default package */
/* loaded from: classes.dex */
public final class nhq {
    public static final Charset a = Charset.forName("US-ASCII");
    public static final ltw b = niy.c;

    public static niu a(String str, nhp nhpVar) {
        boolean z = false;
        if (!str.isEmpty() && str.charAt(0) == ':') {
            z = true;
        }
        int i = niu.d;
        return new niw(str, z, nhpVar);
    }
}
