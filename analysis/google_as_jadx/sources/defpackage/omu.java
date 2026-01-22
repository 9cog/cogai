package defpackage;

import android.os.Handler;
import android.os.Looper;
/* compiled from: PG */
/* renamed from: omu  reason: default package */
/* loaded from: classes.dex */
public final class omu {
    public static final olx a;

    static {
        Handler createAsync = Handler.createAsync(Looper.getMainLooper());
        int i = omt.a;
        a = new omr(createAsync, "main");
    }
}
