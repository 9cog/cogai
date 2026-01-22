package defpackage;

import android.os.SystemClock;
/* compiled from: PG */
/* renamed from: kxr  reason: default package */
/* loaded from: classes.dex */
public final class kxr {
    public static final lai a;

    static {
        lai kxqVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            kxqVar = new kxp();
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            kxqVar = new kxq();
        }
        a = kxqVar;
    }
}
