package defpackage;

import j$.nio.channels.DesugarChannels;
import j$.time.Duration;
import j$.util.Optional;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: ceo  reason: default package */
/* loaded from: classes.dex */
public final class ceo implements cej {
    private static final lph b = flc.a;
    final List a;
    private boolean c = false;
    private final Object d = new Object();
    private float[][] e;
    private FileInputStream f;
    private paq g;

    public ceo(float f) {
        this.a = lgq.v(new cei(chz.SPEECH, 0, f), new cei(chz.LAUGHTER, 16, 0.13193697f), new cei(chz.CLAPPING, 63, 0.02502489f), new cei(chz.CHEERING, 66, 0.06450775f), new cei(chz.APPLAUSE, 67, 0.010187149f), new cei(chz.MUSIC, 137, 0.9258565f), new cei(chz.SILENCE, 500, 0.9f), new cei(chz.DIAL_TONE, 393, 0.3f), new cei(chz.BUSY_SIGNAL, 394, 0.3f), new cei(chz.ALARM, 388, 0.3f), new cei(chz.TELEPHONE, 389, 0.3f), new cei(chz.SINE_WAVE, 501, 0.3f), new cei(chz.SYNTHESIZER, 158, 0.3f), new cei(chz.PERCUSSION, 161, 0.3f), new cei(chz.MALLET_PERCUSSION, 179, 0.3f), new cei(chz.RINGTONE, 391, 0.3f), new cei(chz.KEYBOARD_MUSICAL, 152, 0.05f), new cei(chz.ENVIRONMENTAL_NOISE, 514, 0.19f), new cei(chz.HUBBUB_OR_SPEECH_NOISE_OR_SPEECH_BABBLE, 70, 0.01f), new cei(chz.WIND_NOISE_MICROPHONE, 285, 0.06f), new cei(chz.COMPUTER_KEYBOARD, 386, 0.1f), new cei(chz.BREATHING, 41, 0.01f), new cei(chz.WHISPERING, 15, 0.08f), new cei(chz.TRAFFIC_NOISE_OR_ROADWAY_NOISE, 327, 0.05f));
    }

    @Override // defpackage.cdm
    public final int a() {
        return 10720;
    }

    @Override // defpackage.cej
    public final cee b(byte[] bArr, Duration duration, Duration duration2) {
        Object obj = this.d;
        float[] q = a.q(bArr);
        synchronized (obj) {
            this.g.b(q, this.e);
        }
        float[] fArr = this.e[0];
        Optional p = a.p(bArr, this.c);
        ArrayList arrayList = new ArrayList();
        lnr listIterator = ((lgq) this.a).listIterator();
        while (listIterator.hasNext()) {
            cei ceiVar = (cei) listIterator.next();
            if (fArr[ceiVar.b] >= ceiVar.c) {
                cec cecVar = new cec(null);
                cecVar.g(ceiVar.a);
                cecVar.i(fArr[ceiVar.b]);
                cecVar.k(duration);
                cecVar.b(duration2);
                arrayList.add(cecVar.a());
            }
        }
        return cee.a(lgq.x(arrayList), p);
    }

    @Override // defpackage.cej
    public final synchronized void c(String str, boolean z) {
        FileInputStream fileInputStream = new FileInputStream(new File(new File(str, "audio_set_320ms.tflite").getAbsolutePath()));
        this.f = fileInputStream;
        FileChannel convertMaybeLegacyFileChannelFromLibrary = DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(fileInputStream.getChannel());
        this.g = obr.bi(convertMaybeLegacyFileChannelFromLibrary.map(FileChannel.MapMode.READ_ONLY, 0L, convertMaybeLegacyFileChannelFromLibrary.size()), new pap());
        this.e = (float[][]) Array.newInstance(Float.TYPE, 1, 527);
        this.c = z;
        ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/impl/DaredevilSoundRecognizer", "initialize", 100, "DaredevilSoundRecognizer.java")).s("DaredevilSoundRecognizer initialized");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        synchronized (this.d) {
            paq paqVar = this.g;
            if (paqVar != null) {
                paqVar.close();
            }
        }
        try {
            FileInputStream fileInputStream = this.f;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
        } catch (IOException e) {
            ((lpe) ((lpe) ((lpe) b.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/impl/DaredevilSoundRecognizer", "close", (char) 142, "DaredevilSoundRecognizer.java")).s("Failed to close model input stream");
        }
    }

    @Override // defpackage.cej
    public final boolean d(String str) {
        return new File(str, "audio_set_320ms.tflite").exists();
    }
}
