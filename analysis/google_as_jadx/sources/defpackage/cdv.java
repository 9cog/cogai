package defpackage;

import com.google.mediapipe.framework.Graph;
import com.google.mediapipe.framework.Packet;
import com.google.mediapipe.framework.PacketCreator;
import j$.time.Duration;
/* compiled from: PG */
/* renamed from: cdv  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cdv implements lzc {
    public final /* synthetic */ cdz a;
    private final /* synthetic */ int b;

    public /* synthetic */ cdv(cdz cdzVar, int i) {
        this.b = i;
        this.a = cdzVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        long ag;
        man manVar;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                String str = (String) obj;
                cdz cdzVar = this.a;
                try {
                    if (cdzVar.i.get()) {
                        manVar = mai.a;
                    } else {
                        System.loadLibrary("aiai_native");
                        cdzVar.b.b(cdzVar.j, str);
                        manVar = mai.a;
                    }
                    return manVar;
                } catch (Exception e) {
                    return mgb.H(new cdn("Failed to initialize Emotion Recognition session", e, 3));
                }
            }
            Void r1 = (Void) obj;
            this.a.b.close();
            return mai.a;
        }
        Void r12 = (Void) obj;
        cdz cdzVar2 = this.a;
        try {
            byte[] bArr = new byte[6400];
            Duration duration = Duration.ZERO;
            loop0: while (true) {
                int i2 = 0;
                do {
                    if (cdzVar2.i.get()) {
                        break loop0;
                    }
                    int read = cdzVar2.c.read(bArr, i2, 6400 - i2);
                    if (read == -1) {
                        ((lpe) ((lpe) cdz.a.e()).j("com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/EmotionRecognitionSessionImpl", "runEmotionRecognition", 155, "EmotionRecognitionSessionImpl.java")).s("runEmotionRecognition(): reached end of inputStream");
                        break loop0;
                    }
                    i2 += read;
                } while (i2 != 6400);
                cea ceaVar = cdzVar2.b;
                synchronized (((cdt) ceaVar).f) {
                    if (((cdt) ceaVar).e != null) {
                        Packet packet = null;
                        try {
                            try {
                                PacketCreator packetCreator = ((cdt) ceaVar).g;
                                packet = Packet.create(packetCreator.nativeCreateAudioPacket(packetCreator.a.a(), bArr, 0, 1, 3200));
                                int i3 = lxt.b;
                                if (duration.getSeconds() < -9223372036854L) {
                                    ag = mgb.ag(mgb.ah(duration.getSeconds() + 1, 1000000L), (duration.getNano() / 1000) - 1000000);
                                } else {
                                    ag = mgb.ag(mgb.ah(duration.getSeconds(), 1000000L), duration.getNano() / 1000);
                                }
                                Graph graph = ((cdt) ceaVar).e;
                                if (graph != null) {
                                    graph.b("input_audio", packet, ag);
                                }
                            } catch (RuntimeException e2) {
                                ((lpe) ((lpe) ((lpe) cdt.a.g()).i(e2)).j("com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/CascadeEmotionRecognizer", "processAudioBytes", '`', "CascadeEmotionRecognizer.java")).s("processAudioBytes(): Mediapipe error.");
                                if (packet != null) {
                                    packet.release();
                                }
                            }
                        } catch (Throwable th) {
                            if (packet != null) {
                                packet.release();
                            }
                            throw th;
                        }
                    }
                }
                duration = duration.plusMillis((long) (chw.c * 6400.0d));
            }
        } catch (Exception e3) {
            try {
                if (cdzVar2.i.get()) {
                    ((lpe) ((lpe) cdz.a.f()).j("com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/EmotionRecognitionSessionImpl", "runEmotionRecognition", 173, "EmotionRecognitionSessionImpl.java")).s("runEmotionRecognition(): Session is closed");
                } else {
                    throw new cdn("Failed to process InputStream", e3, 4);
                }
            } catch (cdn e4) {
                return mgb.H(e4);
            }
        }
        return mai.a;
    }
}
