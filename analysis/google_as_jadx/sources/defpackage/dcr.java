package defpackage;

import android.media.AudioRecord;
import android.media.AudioTrack;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
/* compiled from: PG */
/* renamed from: dcr  reason: default package */
/* loaded from: classes.dex */
final class dcr implements Runnable {
    private final AudioRecord a;
    private final List b;
    private final AudioTrack c;
    private final dcg d;

    public dcr(AudioRecord audioRecord, List list, AudioTrack audioTrack, dcg dcgVar) {
        this.a = audioRecord;
        this.b = list;
        this.c = audioTrack;
        this.d = dcgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cib cibVar = new cib();
        try {
            ((lpe) ((lpe) dcs.a.f()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/RoutingAudioTeeImpl$TeeRunnable", "runInternal", 257, "RoutingAudioTeeImpl.java")).s("run(): Tee read loop starting");
            byte[] bArr = new byte[2048];
            this.c.play();
            this.a.startRecording();
            int recordingState = this.a.getRecordingState();
            if (recordingState != 3) {
                ((lpe) ((lpe) dcs.a.g()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/RoutingAudioTeeImpl$TeeRunnable", "runInternal", 265, "RoutingAudioTeeImpl.java")).t("run(): Failed to initialize audio record sink: %d", recordingState);
            }
            boolean z = false;
            while (!Thread.interrupted() && this.a.getRecordingState() == 3) {
                int read = this.a.read(bArr, 0, 2048, 0);
                ((lpe) ((lpe) dcs.a.e()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/RoutingAudioTeeImpl$TeeRunnable", "runInternal", 273, "RoutingAudioTeeImpl.java")).t("run(): Read %d bytes from system audio out", read);
                if (read != 0) {
                    if (!z) {
                        if (!a.t(bArr, read)) {
                            this.d.a();
                        }
                    }
                    int write = this.c.write(bArr, 0, read);
                    if (write < 0) {
                        ((lpe) ((lpe) dcs.a.g()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/RoutingAudioTeeImpl$TeeRunnable", "runInternal", 289, "RoutingAudioTeeImpl.java")).t("run(): Error %d playing audio back out", write);
                    }
                    try {
                        lnr listIterator = ((lgq) this.b).listIterator();
                        while (listIterator.hasNext()) {
                            ((OutputStream) listIterator.next()).write(bArr, 0, read);
                        }
                    } catch (IOException e) {
                        if (!"Pipe closed".equals(e.getMessage())) {
                            ((lpe) ((lpe) ((lpe) dcs.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/tee/impl/RoutingAudioTeeImpl$TeeRunnable", "runInternal", (char) 299, "RoutingAudioTeeImpl.java")).s("run(): IO error writing to pipe");
                        } else {
                            ((lpe) ((lpe) dcs.a.f()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/RoutingAudioTeeImpl$TeeRunnable", "runInternal", 297, "RoutingAudioTeeImpl.java")).s("run(): Pipe closed");
                        }
                    }
                    z = true;
                }
            }
            if (this.a.getRecordingState() == 3) {
                this.a.stop();
            }
            this.a.release();
            ((lpe) ((lpe) dcs.a.f()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/RoutingAudioTeeImpl$TeeRunnable", "runInternal", 308, "RoutingAudioTeeImpl.java")).s("run(): Tee read loop finishing");
            cibVar.close();
        } catch (Throwable th) {
            try {
                cibVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
