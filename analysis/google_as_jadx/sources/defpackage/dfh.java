package defpackage;

import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Predicate$CC;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: dfh  reason: default package */
/* loaded from: classes.dex */
public final class dfh implements cua {
    private int e = 0;
    private boolean f = true;
    private boolean g = false;
    private boolean h = false;
    private static final lph d = flc.a;
    public static final lgq a = lgq.u(chz.TELEPHONE, chz.DIAL_TONE, chz.ALARM, chz.BUSY_SIGNAL, chz.SINE_WAVE, chz.MUSIC, chz.KEYBOARD_MUSICAL, chz.SYNTHESIZER, chz.PERCUSSION, chz.RINGTONE, chz.MALLET_PERCUSSION);
    public static final lgq b = lgq.v(chz.SPEECH, chz.LAUGHTER, chz.CLAPPING, chz.CHEERING, chz.APPLAUSE, chz.ENVIRONMENTAL_NOISE, chz.WIND_NOISE_MICROPHONE, chz.TRAFFIC_NOISE_OR_ROADWAY_NOISE, chz.COMPUTER_KEYBOARD, chz.BREATHING, chz.WHISPERING, chz.HUBBUB_OR_SPEECH_NOISE_OR_SPEECH_BABBLE, new chz[0]);
    public static final lhz c = new lmy(chz.SPEECH);

    private static lgq c(cee ceeVar, final List list) {
        return (lgq) Collection.EL.stream(ceeVar.a).filter(new Predicate() { // from class: dfd
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                lgq lgqVar = dfh.a;
                return list.contains(((ced) obj).a);
            }
        }).map(new dff(1)).collect(led.a);
    }

    private static boolean d(cee ceeVar) {
        return Collection.EL.stream(ceeVar.a).anyMatch(new dfe(2));
    }

    private static boolean e(int i) {
        if (i >= 9) {
            return true;
        }
        return false;
    }

    @Override // defpackage.cua
    public final void a() {
        ((lpe) ((lpe) d.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallAnswerDetectorImpl", "start", 108, "CallAnswerDetectorImpl.java")).s("CallAnswerDetectorImpl::start(): Call answer detector is started.");
        this.h = true;
        this.g = false;
        this.e = 0;
        this.f = true;
    }

    @Override // defpackage.cua
    public final boolean b(cee ceeVar) {
        if (!this.h) {
            ((lpe) ((lpe) d.h()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallAnswerDetectorImpl", "detect", 139, "CallAnswerDetectorImpl.java")).s("CallAnswerDetectorImpl::detect(): The detector is not started.");
            return false;
        } else if (this.g) {
            ((lpe) ((lpe) d.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallAnswerDetectorImpl", "detect", 144, "CallAnswerDetectorImpl.java")).s("CallAnswerDetectorImpl::detect(): Call answer is already detected.");
            return true;
        } else {
            lph lphVar = d;
            ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallAnswerDetectorImpl", "detect", 148, "CallAnswerDetectorImpl.java")).t("CallAnswerDetectorImpl::detect(): Trying to detect call answer. Suggestions count: %d", ceeVar.a.size());
            if (!Collection.EL.stream(ceeVar.a).anyMatch(new dfe(1))) {
                if (Collection.EL.stream(ceeVar.a).anyMatch(new dfe(3))) {
                    ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallAnswerDetectorImpl", "detect", 160, "CallAnswerDetectorImpl.java")).v("CallAnswerDetectorImpl::detect(): Ringback is detected by: %s", c(ceeVar, a));
                    this.e = 0;
                    return false;
                }
                if (this.f) {
                    Optional map = ceeVar.b.map(new dff(0));
                    if (map.isPresent()) {
                        dfg dfgVar = (dfg) map.get();
                        int i = dfgVar.b;
                        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallAnswerDetectorImpl", "isZeroedBufferEvent", 248, "CallAnswerDetectorImpl.java")).t("CallAnswerDetectorImpl::isZeroedBuffer(): Zeros percentage is: %d.", (i * 100) / dfgVar.a);
                        if (i < ((int) (dfgVar.a * 0.97f))) {
                            dfg dfgVar2 = (dfg) map.get();
                            int i2 = dfgVar2.b;
                            ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallAnswerDetectorImpl", "isMicEnabledEvent", 262, "CallAnswerDetectorImpl.java")).t("CallAnswerDetectorImpl::isMicEnabledEvent(): Zeros percentage is: %d.", (i2 * 100) / dfgVar2.a);
                            if (i2 <= ((int) (dfgVar2.a * 0.85f))) {
                                this.f = false;
                                ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallAnswerDetectorImpl", "detect", 178, "CallAnswerDetectorImpl.java")).s("CallAnswerDetectorImpl::detect(): Mic enabled event is detected - skipping zeroed buffers is stopped.");
                            }
                        } else {
                            ((lpe) ((lpe) ((lpe) lphVar.f()).g(1, TimeUnit.MINUTES)).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallAnswerDetectorImpl", "detect", 171, "CallAnswerDetectorImpl.java")).s("CallAnswerDetectorImpl::detect(): Zeroed buffer is detected.");
                            ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallAnswerDetectorImpl", "detect", 173, "CallAnswerDetectorImpl.java")).s("CallAnswerDetectorImpl::detect(): Zeroed buffer is detected.");
                            this.e = 0;
                            return false;
                        }
                    }
                }
                if (Collection.EL.stream(ceeVar.a).anyMatch(new dfe(0))) {
                    this.e++;
                }
                int i3 = this.e;
                if (!d(ceeVar) && !e(i3)) {
                    return false;
                }
                ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallAnswerDetectorImpl", "detect", 190, "CallAnswerDetectorImpl.java")).z("CallAnswerDetectorImpl::detect(): Call answer detected. Silence frames: %d. Matched suggestions: %s", this.e, c(ceeVar, b));
                ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallAnswerDetectorImpl", "detect", 195, "CallAnswerDetectorImpl.java")).J("CallAnswerDetectorImpl::detect(): Call answer detected. Silence detection: %s. Noise detection: %s", e(this.e), d(ceeVar));
                this.g = true;
                return true;
            }
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallAnswerDetectorImpl", "detect", 153, "CallAnswerDetectorImpl.java")).s("CallAnswerDetectorImpl::detect(): Call answer is detected with high confidence.");
            this.g = true;
            return true;
        }
    }
}
