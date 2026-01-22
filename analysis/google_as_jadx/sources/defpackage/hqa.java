package defpackage;

import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: hqa  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hqa implements Runnable {
    public final /* synthetic */ hqd a;
    private final /* synthetic */ int b;

    public /* synthetic */ hqa(hqd hqdVar, int i) {
        this.b = i;
        this.a = hqdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            hqd hqdVar = this.a;
            if (hqdVar.e) {
                final hpp hppVar = hqdVar.g;
                final String c = hqdVar.c();
                hpw hpwVar = hqdVar.c;
                ((lnz) ((lnz) hpp.a.f()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "stopDetection", 406, "ConcurrentSodaManager.java")).s("#stopDetection");
                synchronized (hppVar.h) {
                    hqi b = hppVar.b(c, hpwVar);
                    if (b != null && b.q()) {
                        ((lnz) ((lnz) hpp.a.c()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "stopDetection", 410, "ConcurrentSodaManager.java")).s("Stopping SODA");
                        hppVar.j.put(c, mgb.O(kr.y(new qq() { // from class: hpm
                            @Override // defpackage.qq
                            public final Object a(qo qoVar) {
                                hpp.this.k.put(c, qoVar);
                                return "ConcurrentSodaManager.stopDetection operation";
                            }
                        }), 500L, TimeUnit.MILLISECONDS, hppVar.d));
                        try {
                            b.n();
                        } catch (IllegalStateException e) {
                            ((lnz) ((lnz) ((lnz) hpp.a.g()).i(e)).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "stopDetection", 430, "ConcurrentSodaManager.java")).s("SODA failed to stop capturing.");
                        }
                    }
                }
                return;
            } else if (hqdVar.g()) {
                ((lnz) ((lnz) hqd.a.c()).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler", "stopDetection", 598, "SodaDetectionHandler.java")).s("Stopping SODA");
                try {
                    ((hqi) hqdVar.f.b()).n();
                    return;
                } catch (IllegalStateException e2) {
                    ((lnz) ((lnz) ((lnz) hqd.a.g()).i(e2)).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler", "stopDetection", 602, "SodaDetectionHandler.java")).s("SODA failed to stop capturing.");
                    return;
                }
            } else {
                return;
            }
        }
        ((hqi) this.a.f.b()).k();
    }
}
