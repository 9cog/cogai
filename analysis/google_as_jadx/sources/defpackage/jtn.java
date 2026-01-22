package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import android.speech.RecognitionService;
import com.google.android.as.R;
import com.google.android.libraries.barhopper.Barcode;
import j$.util.concurrent.atomic.DesugarAtomicReference;
import j$.util.function.Function$CC;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.function.UnaryOperator;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: jtn  reason: default package */
/* loaded from: classes.dex */
public final class jtn implements jtg, jur {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final AtomicReference d = new AtomicReference();
    public long e;
    final /* synthetic */ jto f;

    public jtn(jto jtoVar) {
        this.f = jtoVar;
    }

    @Override // defpackage.jtg
    public final void a() {
        ((lnz) ((lnz) jto.a.c()).j("com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener", "onMicrophoneCloseRequested", 145, "RecognitionClient.java")).s("#onMicrophoneCloseRequested");
        ((lnz) ((lnz) jvm.a.f()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceImpl$1", "onMicrophoneCloseRequested", 211, "RecognitionServiceImpl.java")).s("RecognitionService#onMicrophoneCloseRequested");
        ((jvf) this.f.d).b.f.ifPresent(new jve(2));
    }

    @Override // defpackage.jtg
    public final void b() {
        ((lnz) ((lnz) jto.a.c()).j("com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener", "onMicrophoneClosed", 151, "RecognitionClient.java")).s("#onMicrophoneClosed");
    }

    @Override // defpackage.jtg
    public final void c() {
        ((lnz) ((lnz) jto.a.c()).j("com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener", "onMicrophoneOpened", 108, "RecognitionClient.java")).s("#onMicrophoneOpened");
        this.e = SystemClock.elapsedRealtime();
        if (this.f.c()) {
            icq icqVar = this.f.h;
            if (!((AtomicBoolean) icqVar.b).get()) {
                ((jsb) icqVar.a).a(R.raw.open);
            }
        }
        jto jtoVar = this.f;
        ((lnz) ((lnz) jvm.a.f()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceImpl$1", "onMicrophoneOpened", 198, "RecognitionServiceImpl.java")).s("RecognitionService#onMicrophoneOpened");
        Bundle bundle = new Bundle();
        jvf jvfVar = (jvf) jtoVar.d;
        kbj.c(new jvs((RecognitionService.Callback) jvfVar.c.a, bundle, 2));
        jvfVar.b.f.ifPresent(new jve(0));
        jto jtoVar2 = this.f;
        if (jtoVar2.c.f > 0) {
            jtoVar2.b.d(kwy.d(new Runnable() { // from class: jtl
                @Override // java.lang.Runnable
                public final void run() {
                    jtn jtnVar = jtn.this;
                    if (!jtnVar.b.get()) {
                        jtnVar.f.f.d();
                    }
                }
            }), this.f.c.f, TimeUnit.MILLISECONDS);
        }
        int i = this.f.c.g;
        if (i > 0) {
            f(i);
        }
    }

    @Override // defpackage.jtg
    public final void d(int i) {
        ((lnz) ((lnz) ((lnz) jto.a.e()).g(1, TimeUnit.SECONDS)).j("com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener", "onSoundLevelChanged", 157, "RecognitionClient.java")).t("#onSoundLevelChanged %d", i);
        jvf jvfVar = (jvf) this.f.d;
        if (i != jvfVar.a) {
            jvfVar.a = i;
            final RecognitionService.Callback callback = (RecognitionService.Callback) jvfVar.c.a;
            final float f = ((i / 100.0f) * 12.0f) - 2.0f;
            kbj.c(new jvu() { // from class: jvq
                @Override // defpackage.jvu
                public final void a() {
                    callback.rmsChanged(f);
                }
            });
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0103, code lost:
        if (((defpackage.jvl) r10).b.e != false) goto L44;
     */
    @Override // defpackage.jur
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(jsk jskVar) {
        lnz lnzVar = (lnz) ((lnz) jto.a.h()).j("com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener", "onError", 213, "RecognitionClient.java");
        jsd jsdVar = jskVar.b;
        int i = jsdVar.b;
        String a = hgz.a(i);
        if (i != 0) {
            lnzVar.E("#onError space %s code %d!", "agsa_transcription_".concat(a), jsdVar.a);
            if (!this.a.compareAndSet(false, true)) {
                ((lnz) ((lnz) jto.a.h()).j("com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener", "onError", 218, "RecognitionClient.java")).s("#onError already finished - ignoring");
                return;
            }
            this.f.f.d();
            if (this.f.c()) {
                int i2 = jskVar.b.b;
                if (i2 != 0) {
                    if (i2 == 2) {
                        icq icqVar = this.f.h;
                        if (((AtomicBoolean) icqVar.b).compareAndSet(false, true)) {
                            ((jsb) icqVar.a).a(R.raw.no_input);
                        }
                    } else {
                        icq icqVar2 = this.f.h;
                        if (((AtomicBoolean) icqVar2.b).compareAndSet(false, true)) {
                            ((jsb) icqVar2.a).a(R.raw.failure);
                        }
                    }
                } else {
                    throw null;
                }
            }
            jto jtoVar = this.f;
            jsd jsdVar2 = jskVar.b;
            int i3 = jsdVar2.b;
            final int i4 = jsdVar2.a;
            lnz lnzVar2 = (lnz) ((lnz) jvm.a.h()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceImpl$2", "onError", 254, "RecognitionServiceImpl.java");
            String a2 = hgz.a(i3);
            if (i3 != 0) {
                jur jurVar = jtoVar.e;
                lnzVar2.E("Speech recognition error type %s with error code %d", a2, i4);
                switch (i3 - 1) {
                    case 0:
                    case 1:
                    case 4:
                    case Barcode.SMS /* 6 */:
                    case Barcode.WIFI /* 9 */:
                    case Barcode.GEO /* 10 */:
                        i4 = 5;
                        break;
                    case 2:
                    case 8:
                        i4 = 3;
                        break;
                    case 3:
                        break;
                    case Barcode.PRODUCT /* 5 */:
                    case Barcode.DRIVER_LICENSE /* 12 */:
                        i4 = 2;
                        break;
                    case Barcode.TEXT /* 7 */:
                    case Barcode.BOARDING_PASS /* 13 */:
                        i4 = 7;
                        break;
                    case Barcode.CALENDAR_EVENT /* 11 */:
                        if (((jvl) jurVar).b.e) {
                            if (i4 == 2 || i4 == 13) {
                                i4 = 8;
                                break;
                            }
                            i4 = 5;
                            break;
                        }
                        i4 = 2;
                        break;
                    default:
                        if (i4 != 12 && i4 != 13) {
                            ((lnz) ((lnz) jvm.a.h()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceImpl$2", "onError", 308, "RecognitionServiceImpl.java")).t("Invalid error code for LANGUAGE_PACK_ERROR: %d", i4);
                            i4 = 5;
                            break;
                        }
                        break;
                }
                if (i3 == 2) {
                    jvl jvlVar = (jvl) jurVar;
                    jvlVar.d.a(i4);
                    jvlVar.c.d.remove(jvlVar.d);
                    jvlVar.c.f.ifPresent(new jvk(jvlVar.a, i4, 1));
                    return;
                }
                final jvl jvlVar2 = (jvl) jurVar;
                jvm jvmVar = jvlVar2.c;
                final kbj kbjVar = jvlVar2.d;
                final String str = jvlVar2.a;
                Runnable runnable = new Runnable() { // from class: jvh
                    @Override // java.lang.Runnable
                    public final void run() {
                        kbj kbjVar2 = kbjVar;
                        int i5 = i4;
                        kbjVar2.a(i5);
                        jvl jvlVar3 = jvl.this;
                        jvlVar3.c.d.remove(kbjVar2);
                        jvlVar3.c.f.ifPresent(new jvk(str, i5, 0));
                    }
                };
                juz juzVar = jvmVar.c;
                juzVar.a.a(kwy.d(new juy(juzVar, runnable, 1)));
                return;
            }
            throw null;
        }
        throw null;
    }

    public final void f(final int i) {
        map mapVar = (map) DesugarAtomicReference.getAndUpdate(this.d, new UnaryOperator() { // from class: jtk
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                map mapVar2 = (map) obj;
                if (mapVar2 != null) {
                    mapVar2.cancel(false);
                }
                final int i2 = i;
                final jtn jtnVar = jtn.this;
                return jtnVar.f.b.d(kwy.d(new Runnable() { // from class: jtm
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((lnz) ((lnz) jto.a.c()).j("com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener", "scheduleSpeechInputCompleteSilenceLengthTimeout", 340, "RecognitionClient.java")).t("%d ms silence timeout reached - closing mic", i2);
                        jtn.this.f.f.d();
                    }
                }), i2, TimeUnit.MILLISECONDS);
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
    }
}
