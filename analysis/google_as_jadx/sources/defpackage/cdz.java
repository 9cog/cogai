package defpackage;

import android.content.Context;
import com.google.mediapipe.framework.Graph;
import com.google.mediapipe.framework.Packet;
import com.google.mediapipe.framework.PacketCreator;
import com.google.mediapipe.framework.ProtoUtil$SerializedMessage;
import java.io.IOException;
import java.io.InputStream;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicBoolean;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cdz  reason: default package */
/* loaded from: classes.dex */
public final class cdz implements cdr {
    public static final lph a = flc.a;
    public final cea b;
    public final InputStream c;
    public final cdp d;
    public final crk e;
    public final mar f;
    public final ihp g = ihp.a(Void.class);
    public man h = null;
    public final AtomicBoolean i = new AtomicBoolean(false);
    public final Context j;

    public cdz(Context context, InputStream inputStream, cdp cdpVar, crk crkVar, mar marVar) {
        this.j = context;
        this.c = inputStream;
        this.d = cdpVar;
        this.f = marVar;
        this.e = crkVar;
        this.b = new cdt(cdpVar);
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.dza
    public final void a(dyz dyzVar, mzz mzzVar) {
        RuntimeException runtimeException;
        PacketCreator packetCreator;
        ProtoUtil$SerializedMessage protoUtil$SerializedMessage;
        mzw mzwVar;
        if (mzzVar != null) {
            int i = mzzVar.b;
            if (i != 2) {
                if (i == 1) {
                    i = 1;
                }
            }
            cea ceaVar = this.b;
            if (i == 2) {
                naf nafVar = ((mzw) mzzVar.c).e;
                if (nafVar == null) {
                    nafVar = naf.a;
                }
                long j = nafVar.c;
                cdt cdtVar = (cdt) ceaVar;
                long j2 = cdtVar.b;
                if (j2 != -1 && j != j2) {
                    ((lpe) ((lpe) cdt.a.h()).j("com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/CascadeEmotionRecognizer", "onAsrRecognitionEvent", 117, "CascadeEmotionRecognizer.java")).C("XENO  partial event start time mismatch: %d vs %d", j, cdtVar.b);
                    if (j - cdtVar.b > 10000000 && j - cdtVar.c < 1000000) {
                        return;
                    }
                }
                cdtVar.b = j;
                if (mzzVar.b == 2) {
                    mzwVar = (mzw) mzzVar.c;
                } else {
                    mzwVar = mzw.a;
                }
                naf nafVar2 = mzwVar.e;
                if (nafVar2 == null) {
                    nafVar2 = naf.a;
                }
                cdtVar.c = nafVar2.d;
            } else {
                ((cdt) ceaVar).b = -1L;
            }
            synchronized (((cdt) ceaVar).f) {
                if (((cdt) ceaVar).e == null) {
                    ((cdt) ceaVar).d.aU(cdo.d(), mzzVar);
                    return;
                }
                Packet packet = null;
                try {
                    try {
                        packetCreator = ((cdt) ceaVar).g;
                        nzl nzlVar = mlf.a;
                        protoUtil$SerializedMessage = new ProtoUtil$SerializedMessage();
                        protoUtil$SerializedMessage.typeName = (String) mlf.a.a.get(mzzVar.getClass());
                    } catch (RuntimeException e) {
                        runtimeException = e;
                    }
                    if (protoUtil$SerializedMessage.typeName != null) {
                        protoUtil$SerializedMessage.value = mzzVar.toByteArray();
                        Packet create = Packet.create(packetCreator.nativeCreateProto(packetCreator.a.a(), protoUtil$SerializedMessage));
                        try {
                            Graph graph = ((cdt) ceaVar).e;
                            if (graph != null) {
                                graph.b("asr_event", create, ((cdt) ceaVar).h);
                            }
                            ((cdt) ceaVar).h++;
                        } catch (RuntimeException e2) {
                            runtimeException = e2;
                            packet = create;
                            ((lpe) ((lpe) ((lpe) cdt.a.g()).i(runtimeException)).j("com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/CascadeEmotionRecognizer", "onAsrRecognitionEvent", (char) 173, "CascadeEmotionRecognizer.java")).s("onAsrRecognitionEvent(): Mediapipe error.");
                            if (packet != null) {
                                packet.release();
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            packet = create;
                            if (packet != null) {
                                packet.release();
                            }
                            throw th;
                        }
                        return;
                    }
                    throw new NoSuchElementException("Cannot determine the protobuf type name for class: " + String.valueOf(mzzVar.getClass()) + ". Have you called ProtoUtil.registerTypeName?");
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        ((lpe) ((lpe) cdt.a.e()).j("com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/CascadeEmotionRecognizer", "onAsrRecognitionEvent", 109, "CascadeEmotionRecognizer.java")).s("Received null or empty RecognitionEvent.");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.i.get()) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/EmotionRecognitionSessionImpl", "close", 186, "EmotionRecognitionSessionImpl.java")).s("close(): Already closed emotion recognition session");
            return;
        }
        this.i.set(true);
        try {
            this.c.close();
            this.b.close();
        } catch (IOException e) {
            ((lpe) ((lpe) ((lpe) a.f()).i(e)).j("com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/EmotionRecognitionSessionImpl", "close", (char) 197, "EmotionRecognitionSessionImpl.java")).s("close(): failed to close emotion recognition session.");
        }
        man manVar = this.h;
        if (manVar != null) {
            bdy.h(lys.h(maf.q(manVar), new cdv(this, 1), this.f), a, this.f);
        }
    }

    @Override // defpackage.dza
    public final void b(dzl dzlVar) {
    }

    @Override // defpackage.dza
    public final void c(dzj dzjVar) {
    }
}
