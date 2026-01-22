package defpackage;

import com.google.android.libraries.assistant.soda.Soda;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
/* compiled from: PG */
/* renamed from: hpv  reason: default package */
/* loaded from: classes.dex */
public final class hpv {
    public static final lob a = lob.m("com/google/android/libraries/assistant/soda/SodaAudioPusher");
    public final maq b;
    public final Soda c;
    public final int d;
    public final int e;
    public mbc f;
    public final Object g = new Object();
    public man h;
    public mbc i;

    public hpv(maq maqVar, Soda soda, int i, int i2) {
        this.b = maqVar;
        this.c = soda;
        this.d = i2;
        this.e = i;
        ((lnz) ((lnz) a.f()).j("com/google/android/libraries/assistant/soda/SodaAudioPusher", "<init>", 64, "SodaAudioPusher.java")).x("channelCount %d, sampleRate %d", i2, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Soda soda, InputStream inputStream, kzi kziVar, mbc mbcVar, int i) {
        ((lnz) ((lnz) a.f()).j("com/google/android/libraries/assistant/soda/SodaAudioPusher", "runPushLoop", 161, "SodaAudioPusher.java")).s("Starting to push audio to Soda");
        byte[] bArr = new byte[i];
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i);
        ByteBuffer.allocateDirect(16);
        if (i == 0) {
            mbcVar.n(new RuntimeException("Invalid audio buffer size for reading"));
            c(soda, allocateDirect, mbcVar, kziVar);
        }
        while (!mbcVar.isCancelled()) {
            try {
                allocateDirect.clear();
                int read = inputStream.read(bArr, 0, i);
                if (read < 0) {
                    break;
                } else if (read > 0) {
                    if (kziVar.e()) {
                        try {
                            ((OutputStream) kziVar.b()).write(bArr, 0, read);
                        } catch (IOException e) {
                            ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/SodaAudioPusher", "dumpAudioIfNeeded", 263, "SodaAudioPusher.java")).v("Failed to write to output stream: %s", e.getMessage());
                        }
                    }
                    allocateDirect.put(bArr, 0, read);
                    soda.h(allocateDirect, read);
                }
            } catch (IOException | UnsupportedOperationException e2) {
                ((lnz) ((lnz) ((lnz) a.h()).i(e2)).j("com/google/android/libraries/assistant/soda/SodaAudioPusher", "runPushLoop", 207, "SodaAudioPusher.java")).s("Failed to push audio to Soda");
                mbcVar.n(e2);
            }
        }
        c(soda, allocateDirect, mbcVar, kziVar);
    }

    private static void c(Soda soda, ByteBuffer byteBuffer, mbc mbcVar, kzi kziVar) {
        ((lnz) ((lnz) a.f()).j("com/google/android/libraries/assistant/soda/SodaAudioPusher", "endPushingAudioToSoda", 143, "SodaAudioPusher.java")).s("Sending end of audio to Soda.");
        try {
            soda.h(byteBuffer, 0);
        } catch (IllegalStateException e) {
            mbcVar.n(e);
        }
        if (kziVar.e()) {
            try {
                ((OutputStream) kziVar.b()).close();
            } catch (IOException e2) {
                ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/SodaAudioPusher", "finishDumpingAudioIfNeeded", 273, "SodaAudioPusher.java")).v("Failed to write to output stream: %s", e2.getMessage());
            }
        }
    }

    public final void a() {
        synchronized (this.g) {
            mbc mbcVar = this.i;
            if (mbcVar != null) {
                mbcVar.d(null);
            }
            this.h = null;
        }
    }
}
