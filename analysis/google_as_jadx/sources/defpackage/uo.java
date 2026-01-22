package defpackage;

import android.content.res.Resources;
import android.os.Trace;
import j$.util.concurrent.ConcurrentHashMap;
/* compiled from: PG */
/* renamed from: uo  reason: default package */
/* loaded from: classes.dex */
public final class uo {
    public static final pz a;

    static {
        wr.l("TypefaceCompat static init");
        new ConcurrentHashMap();
        a = new pz(16);
        Trace.endSection();
    }

    public static String a(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
