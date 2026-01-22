package defpackage;

import android.media.AudioRecord;
import android.media.AudioTimestamp;
import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: jkd  reason: default package */
/* loaded from: classes.dex */
public final class jkd {
    private static final lob a = lob.m("com/google/android/libraries/search/audio/core/timestamp/AudioTimestampAdjuster");
    private final jkc b;
    private final int c;
    private final long d;
    private long e;
    private long f;
    private long g;
    private final bdy h;

    public jkd(AudioRecord audioRecord, jkc jkcVar) {
        ogo.e(audioRecord, "audioRecord");
        ogo.e(jkcVar, "audioInputParams");
        bdy bdyVar = new bdy(audioRecord);
        ogo.e(jkcVar, "audioInputParams");
        this.h = bdyVar;
        this.b = jkcVar;
        this.c = 1000000000 / jkcVar.c;
        jkb jkbVar = jkcVar.f;
        long j = (jkbVar == null ? jkb.a : jkbVar).c;
        if (j < 50) {
            ((lnz) ((lnz) jke.a.h().h(lpi.a, "ALT.OptimizationUtils")).j("com/google/android/libraries/search/audio/utils/AudioParamsOptimizationUtils", "getTimestampPollingIntervalMillis", 107, "AudioParamsOptimizationUtils.java")).u("#audio# timestamp polling interval is smaller than min value(%s), using min value", 50L);
            j = 50;
        }
        this.d = j;
        this.e = -j;
        this.f = hqu.a();
    }

    private final long b(long j) {
        return j * this.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006d, code lost:
        if (((android.media.AudioRecord) r13.a).getTimestamp(r6, 1) == 0) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a0 A[Catch: all -> 0x00f0, TryCatch #0 {, blocks: (B:3:0x0001, B:13:0x0014, B:14:0x0019, B:15:0x001a, B:18:0x0041, B:20:0x005c, B:21:0x0065, B:26:0x0073, B:29:0x00a0, B:31:0x00a6, B:32:0x00d3, B:34:0x00e4, B:33:0x00de), top: B:41:0x0001, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00de A[Catch: all -> 0x00f0, TryCatch #0 {, blocks: (B:3:0x0001, B:13:0x0014, B:14:0x0019, B:15:0x001a, B:18:0x0041, B:20:0x005c, B:21:0x0065, B:26:0x0073, B:29:0x00a0, B:31:0x00a6, B:32:0x00d3, B:34:0x00e4, B:33:0x00de), top: B:41:0x0001, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized kcs a(int i) {
        AudioTimestamp audioTimestamp;
        long j;
        long b;
        AudioTimestamp audioTimestamp2;
        jkc jkcVar = this.b;
        int i2 = jkcVar.e;
        int i3 = 2;
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4 && i2 != 22) {
                    try {
                        throw new IllegalArgumentException();
                    } catch (RuntimeException unused) {
                        ((lnz) ((lnz) jke.a.h().h(lpi.a, "ALT.OptimizationUtils")).j("com/google/android/libraries/search/audio/utils/AudioParamsOptimizationUtils", "getBytesPerSample", 120, "AudioParamsOptimizationUtils.java")).t("#audio# invalid encoding(%d), fallback to PCM_16BIT", i2);
                    }
                } else {
                    i3 = 4;
                }
            } else {
                i3 = 1;
            }
        }
        long bitCount = i / (i3 * Integer.bitCount(jkcVar.d));
        long j2 = this.g + bitCount;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        audioTimestamp = null;
        if (elapsedRealtime - this.e >= this.d) {
            this.e = elapsedRealtime;
            bdy bdyVar = this.h;
            audioTimestamp2 = new AudioTimestamp();
        }
        if (audioTimestamp == null) {
            if (audioTimestamp.framePosition != j2) {
                ((lnz) ((lnz) a.c().h(lpi.a, "ALT.TimestampAdjuster")).g(1, TimeUnit.SECONDS).j("com/google/android/libraries/search/audio/core/timestamp/AudioTimestampAdjuster", "getTimestampElapsedNanos", 79, "AudioTimestampAdjuster.kt")).C("#audio# timestamps: received(frame@%d) vs expected(frame@%d)", audioTimestamp.framePosition, j2);
            }
            long j3 = audioTimestamp.framePosition;
            j = audioTimestamp.nanoTime;
            b = b(j2 - j3);
        } else {
            j = this.f;
            b = b(bitCount);
        }
        long j4 = j + b;
        this.f = j4;
        this.g = j2;
        return new kcs(j4);
        audioTimestamp2 = null;
        if (audioTimestamp2 == null) {
            ((lnz) ((lnz) a.h().h(lpi.a, "ALT.TimestampAdjuster")).g(1, TimeUnit.SECONDS).j("com/google/android/libraries/search/audio/core/timestamp/AudioTimestampAdjuster", "getAndroidTimestampOrNull", 103, "AudioTimestampAdjuster.kt")).s("#audio# unable to retrieve audio timestamp");
        } else {
            audioTimestamp = audioTimestamp2;
        }
        if (audioTimestamp == null) {
        }
        long j42 = j + b;
        this.f = j42;
        this.g = j2;
        return new kcs(j42);
    }
}
