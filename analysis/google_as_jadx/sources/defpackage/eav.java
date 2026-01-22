package defpackage;

import android.media.AudioRecord;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
/* compiled from: PG */
/* renamed from: eav  reason: default package */
/* loaded from: classes.dex */
final class eav implements Runnable {
    private final AudioRecord a;
    private final List b;
    private final pac c;

    public eav(AudioRecord audioRecord, List list, pac pacVar) {
        this.a = audioRecord;
        this.b = list;
        this.c = pacVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dzs dzsVar = new dzs();
        try {
            ((lpe) ((lpe) eaw.a.f()).j("com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl$TeeRunnable", "runInternal", 163, "MicrophoneAudioTeeImpl.java")).s("run(): Tee read loop starting");
            byte[] bArr = new byte[2048];
            this.a.startRecording();
            int recordingState = this.a.getRecordingState();
            if (recordingState != 3) {
                ((lpe) ((lpe) eaw.a.g()).j("com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl$TeeRunnable", "runInternal", 170, "MicrophoneAudioTeeImpl.java")).t("run(): Failed to initialize audio record sink: %d", recordingState);
            }
            boolean z = false;
            while (!Thread.interrupted() && this.a.getRecordingState() == 3) {
                int read = this.a.read(bArr, 0, 2048, 0);
                ((lpe) ((lpe) eaw.a.e()).j("com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl$TeeRunnable", "runInternal", 178, "MicrophoneAudioTeeImpl.java")).t("run(): Read %d bytes from system audio out", read);
                if (read < 0) {
                    break;
                } else if (read != 0) {
                    if (!z) {
                        if (a.t(bArr, read)) {
                            ((lpe) ((lpe) eaw.a.c()).j("com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl$TeeRunnable", "runInternal", 189, "MicrophoneAudioTeeImpl.java")).s("All bytes read are zeros; ignored");
                        } else {
                            pac pacVar = this.c;
                            if (pacVar != null) {
                                ((gil) ((eat) pacVar.a).g.a).c.c();
                            }
                        }
                    }
                    try {
                        lnr listIterator = ((lgq) this.b).listIterator();
                        while (listIterator.hasNext()) {
                            ((OutputStream) listIterator.next()).write(bArr, 0, read);
                        }
                    } catch (IOException e) {
                        if (!"Pipe closed".equals(e.getMessage())) {
                            ((lpe) ((lpe) ((lpe) eaw.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl$TeeRunnable", "runInternal", (char) 207, "MicrophoneAudioTeeImpl.java")).s("run(): IO error writing to pipe");
                        } else {
                            ((lpe) ((lpe) eaw.a.f()).j("com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl$TeeRunnable", "runInternal", 205, "MicrophoneAudioTeeImpl.java")).s("run(): Pipe closed");
                        }
                    }
                    z = true;
                }
            }
            if (this.a.getRecordingState() == 3) {
                this.a.stop();
            }
            this.a.release();
            pac pacVar2 = this.c;
            if (pacVar2 != null && z) {
                ((gil) ((eat) pacVar2.a).g.a).c.b();
            }
            ((lpe) ((lpe) eaw.a.f()).j("com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl$TeeRunnable", "runInternal", 219, "MicrophoneAudioTeeImpl.java")).s("run(): Tee read loop finishing");
            dzsVar.close();
        } catch (Throwable th) {
            try {
                dzsVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
