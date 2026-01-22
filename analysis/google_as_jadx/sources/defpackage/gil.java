package defpackage;

import android.content.AttributionSource;
import android.os.ParcelFileDescriptor;
import j$.util.Objects;
import java.io.IOException;
import java.io.InputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
/* compiled from: PG */
/* renamed from: gil  reason: default package */
/* loaded from: classes.dex */
public final class gil implements juu {
    public static final lph a = fmb.a;
    public final mar b;
    public final jtg c;
    public eaq d;
    man e;
    private final mar f;
    private final jut g;
    private final AtomicBoolean h = new AtomicBoolean(false);
    private final csx i;

    public gil(csx csxVar, mar marVar, mar marVar2, jut jutVar, jtg jtgVar) {
        this.i = csxVar;
        this.b = marVar;
        this.f = marVar2;
        this.g = jutVar;
        this.c = jtgVar;
    }

    @Override // defpackage.juu
    public final int a() {
        int i;
        if (!this.g.h.isPresent() || (i = ((jsx) this.g.h.get()).c) == 1) {
            return 16;
        }
        if (i == 2) {
            return 12;
        }
        throw new IllegalStateException("Unsupported audio channel count!");
    }

    @Override // defpackage.juu
    public final int b() {
        if (this.g.h.isPresent()) {
            return ((jsx) this.g.h.get()).b;
        }
        return 16000;
    }

    @Override // defpackage.juu
    public final synchronized InputStream c() {
        ((lpe) ((lpe) a.c()).j("com/google/android/apps/miphone/aiai/speech/audio/AiAiAudioController", "createAudioInputStream", 203, "AiAiAudioController.java")).s("#createAudioInputStream");
        return new gik(this.e);
    }

    @Override // defpackage.juu
    public final synchronized void d() {
        ((lpe) ((lpe) a.c()).j("com/google/android/apps/miphone/aiai/speech/audio/AiAiAudioController", "closeMicIfNeeded", 209, "AiAiAudioController.java")).s("#closeMicIfNeeded");
        if (this.h.compareAndSet(false, true)) {
            if (this.g.h.isPresent() && ((jsx) this.g.h.get()).a.isPresent()) {
                this.c.a();
                man manVar = this.e;
                if (manVar != null) {
                    mgb.Q(manVar, new gij(this), this.f);
                }
            }
            if (this.d != null) {
                this.c.a();
                try {
                    this.d.b();
                } catch (eap e) {
                    ((lpe) ((lpe) ((lpe) a.g()).i(e)).j("com/google/android/apps/miphone/aiai/speech/audio/AiAiAudioController", "closeMicIfNeeded", (char) 247, "AiAiAudioController.java")).s("Microphone didn't close!");
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [obt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [obt, java.lang.Object] */
    @Override // defpackage.juu
    public final synchronized void e() {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.c()).j("com/google/android/apps/miphone/aiai/speech/audio/AiAiAudioController", "initializeAsync", 113, "AiAiAudioController.java")).s("#initializeAsync");
        if (this.h.get()) {
            ((lpe) ((lpe) lphVar.g()).j("com/google/android/apps/miphone/aiai/speech/audio/AiAiAudioController", "initializeAsync", 116, "AiAiAudioController.java")).s("#closeMicIfNeeded called before #initializeAsync");
            this.e = mgb.H(new jse());
            return;
        }
        if (this.g.h.isPresent() && ((jsx) this.g.h.get()).a.isPresent()) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/speech/audio/AiAiAudioController", "initializeAsync", 123, "AiAiAudioController.java")).s("Create input stream from external audio PFD");
            this.e = mgb.I(new ParcelFileDescriptor.AutoCloseInputStream((ParcelFileDescriptor) ((jsx) this.g.h.get()).a.get()));
            this.c.c();
            return;
        }
        csx csxVar = this.i;
        ear earVar = (ear) csxVar.b.a();
        earVar.getClass();
        bdy bdyVar = (bdy) csxVar.a.a();
        bdyVar.getClass();
        this.d = new eat(earVar, bdyVar);
        ((eat) this.d).g = new pac(this, null);
        int i = us.a;
        if (this.g.o.isPresent()) {
            ((eat) this.d).e = (AttributionSource) this.g.o.get();
        }
        mar marVar = this.f;
        final eaq eaqVar = this.d;
        Objects.requireNonNull(eaqVar);
        this.e = lys.h(marVar.b(new Callable() { // from class: gig
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ((lpe) ((lpe) eat.a.f()).j("com/google/android/apps/miphone/aiai/common/audio/impl/AudioListeningSessionImpl", "startListening", 70, "AudioListeningSessionImpl.java")).s("#startListening");
                eaq eaqVar2 = eaq.this;
                eat eatVar = (eat) eaqVar2;
                if (!eatVar.d.compareAndSet(false, true)) {
                    ((lpe) ((lpe) eat.a.g()).j("com/google/android/apps/miphone/aiai/common/audio/impl/AudioListeningSessionImpl", "startListening", 76, "AudioListeningSessionImpl.java")).s("Audio listening session already started");
                    int i2 = lgq.d;
                    return lmc.a;
                }
                if (!eatVar.c.isEmpty()) {
                    ((lpe) ((lpe) eat.a.h()).j("com/google/android/apps/miphone/aiai/common/audio/impl/AudioListeningSessionImpl", "startListening", 80, "AudioListeningSessionImpl.java")).s("Cleaning up streams from previous session");
                    eatVar.b();
                }
                lgl lglVar = new lgl();
                for (int i3 = 0; i3 < 2; i3++) {
                    long incrementAndGet = ((AtomicLong) eatVar.f.a).incrementAndGet();
                    PipedInputStream pipedInputStream = new PipedInputStream(20480);
                    try {
                        eas easVar = new eas(pipedInputStream, new PipedOutputStream(pipedInputStream));
                        eatVar.c.put(Long.valueOf(incrementAndGet), easVar);
                        lglVar.h(easVar.b);
                    } catch (IOException e) {
                        throw new eap("Failed to set up pipe", e);
                    }
                }
                if (eatVar.g != null) {
                    eatVar.b.d(new pac(eaqVar2, null));
                }
                int i4 = us.a;
                AttributionSource attributionSource = eatVar.e;
                if (attributionSource != null) {
                    eatVar.b.a(attributionSource);
                }
                eatVar.b.b(lglVar.f());
                return lgq.j(eatVar.c.keySet());
            }
        }), new lzc() { // from class: gih
            @Override // defpackage.lzc
            public final man a(Object obj) {
                man H;
                lgq lgqVar = (lgq) obj;
                int i2 = 0;
                if (lgqVar != null && lgqVar.size() == 2) {
                    final gil gilVar = gil.this;
                    Long l = (Long) lgqVar.get(0);
                    l.longValue();
                    Long l2 = (Long) lgqVar.get(1);
                    l2.longValue();
                    synchronized (gilVar) {
                        eaq eaqVar2 = gilVar.d;
                        if (eaqVar2 != null) {
                            InputStream a2 = eaqVar2.a(l);
                            final InputStream a3 = gilVar.d.a(l2);
                            if (a2 != null && a3 != null) {
                                gilVar.b.b(new Callable() { // from class: gii
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        float sqrt;
                                        int i3;
                                        float f;
                                        float f2;
                                        gil gilVar2 = gil.this;
                                        int b = gilVar2.b();
                                        int a4 = gilVar2.a();
                                        jtg jtgVar = gilVar2.c;
                                        Objects.requireNonNull(jtgVar);
                                        byte[] bArr = new byte[((b + b) / 1000) * 20 * a4];
                                        float f3 = 75.0f;
                                        while (true) {
                                            int read = a3.read(bArr);
                                            if (read == -1) {
                                                gkb.f(0, jtgVar);
                                                return null;
                                            } else if (read != 0) {
                                                if (read <= 0) {
                                                    sqrt = 0.0f;
                                                } else {
                                                    double d = read;
                                                    long j = 0;
                                                    long j2 = 0;
                                                    while (read >= 2) {
                                                        read -= 2;
                                                        j2 += (bArr[read - 1] << 8) + (bArr[read] & 255);
                                                        j += i3 * i3;
                                                    }
                                                    double d2 = d / 2.0d;
                                                    sqrt = (float) Math.sqrt(((j * d2) - (j2 * j2)) / (d2 * d2));
                                                }
                                                if (f3 < sqrt) {
                                                    f = f3 * 0.999f;
                                                    f2 = 0.001f;
                                                } else {
                                                    f = f3 * 0.95f;
                                                    f2 = 0.05f;
                                                }
                                                f3 = f + (f2 * sqrt);
                                                float f4 = -120.0f;
                                                if (f3 > 0.0d) {
                                                    double d3 = sqrt / f3;
                                                    if (d3 > 1.0E-6d) {
                                                        f4 = ((float) Math.log10(d3)) * 10.0f;
                                                    }
                                                }
                                                gkb.f((int) (((Math.min(Math.max(f4, -2.0f), 10.0f) + 2.0f) * 100.0f) / 12.0f), jtgVar);
                                            }
                                        }
                                    }
                                });
                                H = mgb.I(a2);
                            }
                            ((lpe) ((lpe) gil.a.g()).j("com/google/android/apps/miphone/aiai/speech/audio/AiAiAudioController", "initializeAsync", 176, "AiAiAudioController.java")).s("Input streams unavailable");
                            H = mgb.H(new jsj(2));
                        } else {
                            H = mgb.H(new jsj(3));
                        }
                    }
                    return H;
                }
                lpe lpeVar = (lpe) ((lpe) gil.a.g()).j("com/google/android/apps/miphone/aiai/speech/audio/AiAiAudioController", "initializeAsync", 161, "AiAiAudioController.java");
                if (lgqVar != null) {
                    i2 = lgqVar.size();
                }
                lpeVar.x("Expected %d streams but %d stream(s) created", 2, i2);
                return mgb.H(new jsj(1));
            }
        }, this.f);
    }
}
