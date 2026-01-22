package defpackage;

import j$.time.Duration;
import j$.util.Optional;
import java.io.IOException;
/* compiled from: PG */
/* renamed from: ces  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ces implements lzc {
    public final /* synthetic */ cev a;
    private final /* synthetic */ int b;

    public /* synthetic */ ces(cev cevVar, int i) {
        this.b = i;
        this.a = cevVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
        ((defpackage.lpe) ((defpackage.lpe) defpackage.cev.a.e()).j("com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/impl/SoundRecognitionSessionImpl", "runSoundRecognition", 212, "SoundRecognitionSessionImpl.java")).s("runSoundRecognition(): Reached end of inputStream");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [cej, java.lang.Object] */
    @Override // defpackage.lzc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final man a(Object obj) {
        int i;
        int i2;
        if (this.b != 0) {
            String str = (String) obj;
            cev cevVar = this.a;
            try {
                boolean z = cevVar.h;
                cej cejVar = cevVar.e;
                Optional optional = cevVar.f;
                cej cejVar2 = cejVar;
                if (z) {
                    optional.isPresent();
                    cejVar2 = cejVar;
                    if (optional.get().d(str)) {
                        cejVar2 = optional.get();
                    }
                }
                cevVar.g = cejVar2;
                cevVar.g.c(str, cevVar.b.f());
                return mai.a;
            } catch (IOException e) {
                if (true != (cevVar.g instanceof ceo)) {
                    i2 = 4;
                } else {
                    i2 = 3;
                }
                return mgb.H(new ceb("Failed to initialize Sound Recognition session", e, i2));
            }
        }
        Void r13 = (Void) obj;
        cev cevVar2 = this.a;
        try {
            try {
                int a = cevVar2.g.a();
                byte[] bArr = new byte[a];
                long j = 0;
                loop0: while (true) {
                    int i3 = 0;
                    do {
                        if (cevVar2.l) {
                            break loop0;
                        }
                        int read = cevVar2.c.read(bArr, i3, a - i3);
                        if (read == -1) {
                            break loop0;
                        }
                        i3 += read;
                    } while (i3 != a);
                    long j2 = ((long) (a * chw.c)) + j;
                    cevVar2.b.e(cevVar2.g.b(bArr, Duration.ofMillis(j), Duration.ofMillis(j2)));
                    cevVar2.i.isPresent();
                    j = j2;
                }
            } catch (IOException | RuntimeException e2) {
                if (cevVar2.l) {
                    ((lpe) ((lpe) cev.a.f()).j("com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/impl/SoundRecognitionSessionImpl", "runSoundRecognition", 246, "SoundRecognitionSessionImpl.java")).s("runSoundRecognition(): Session is closed");
                } else {
                    if (true != (cevVar2.g instanceof ceo)) {
                        i = 6;
                    } else {
                        i = 5;
                    }
                    throw new ceb("Failed to process inputStream", e2, i);
                }
            }
            return mai.a;
        } catch (ceb e3) {
            return mgb.H(e3);
        }
    }
}
