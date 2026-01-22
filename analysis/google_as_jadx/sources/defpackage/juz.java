package defpackage;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: juz  reason: default package */
/* loaded from: classes.dex */
public final class juz {
    private static final lob b = lob.m("com/google/android/libraries/speech/transcription/recognition/service/CallbackThrottler");
    public final mar a;
    private volatile long c;
    private volatile long d;

    public juz(mar marVar) {
        this.a = marVar;
    }

    public final synchronized void a(Runnable runnable) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        if (j >= this.d) {
            runnable.run();
            this.c = elapsedRealtime;
            if (j >= 5000) {
                this.d = 0L;
            }
            long j2 = this.d + 50;
            this.d = Math.min(3000L, j2 + j2);
            return;
        }
        long j3 = this.d - j;
        ((lnz) ((lnz) b.c()).j("com/google/android/libraries/speech/transcription/recognition/service/CallbackThrottler", "throttleSynchronized", 92, "CallbackThrottler.java")).u("scheduling callback in %dms", j3);
        this.a.d(new juy(this, runnable, 0), j3, TimeUnit.MILLISECONDS);
    }
}
