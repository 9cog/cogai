package defpackage;

import android.media.AudioRecord;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
/* compiled from: PG */
/* renamed from: dco  reason: default package */
/* loaded from: classes.dex */
final class dco implements Runnable {
    private final AudioRecord a;
    private final List b;
    private final dcg c;

    public dco(AudioRecord audioRecord, List list, dcg dcgVar) {
        this.a = audioRecord;
        this.b = list;
        this.c = dcgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cib cibVar = new cib();
        try {
            ((lpe) ((lpe) dcp.a.f()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/PlaybackAudioTeeImpl$TeeRunnable", "runInternal", 191, "PlaybackAudioTeeImpl.java")).s("run(): Tee read loop starting");
            byte[] bArr = new byte[2048];
            this.a.startRecording();
            int recordingState = this.a.getRecordingState();
            if (recordingState != 3) {
                ((lpe) ((lpe) dcp.a.g()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/PlaybackAudioTeeImpl$TeeRunnable", "runInternal", 198, "PlaybackAudioTeeImpl.java")).t("run(): Failed to initialize audio record sink: %d", recordingState);
            }
            boolean z = false;
            while (!Thread.interrupted() && this.a.getRecordingState() == 3) {
                int read = this.a.read(bArr, 0, 2048, 0);
                ((lpe) ((lpe) dcp.a.e()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/PlaybackAudioTeeImpl$TeeRunnable", "runInternal", 206, "PlaybackAudioTeeImpl.java")).t("run(): Read %d bytes from system audio out", read);
                if (read != 0) {
                    if (!z) {
                        if (!a.t(bArr, read)) {
                            this.c.a();
                        }
                    }
                    try {
                        lnr listIterator = ((lgq) this.b).listIterator();
                        while (listIterator.hasNext()) {
                            ((OutputStream) listIterator.next()).write(bArr, 0, read);
                        }
                    } catch (IOException e) {
                        if (!"Pipe closed".equals(e.getMessage())) {
                            ((lpe) ((lpe) ((lpe) dcp.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/tee/impl/PlaybackAudioTeeImpl$TeeRunnable", "runInternal", (char) 228, "PlaybackAudioTeeImpl.java")).s("run(): IO error writing to pipe");
                        } else {
                            ((lpe) ((lpe) dcp.a.f()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/PlaybackAudioTeeImpl$TeeRunnable", "runInternal", 226, "PlaybackAudioTeeImpl.java")).s("run(): Pipe closed");
                        }
                    }
                    z = true;
                }
            }
            if (this.a.getRecordingState() == 3) {
                this.a.stop();
            }
            this.a.release();
            ((lpe) ((lpe) dcp.a.f()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/PlaybackAudioTeeImpl$TeeRunnable", "runInternal", 237, "PlaybackAudioTeeImpl.java")).s("run(): Tee read loop finishing");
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
