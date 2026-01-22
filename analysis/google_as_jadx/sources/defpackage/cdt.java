package defpackage;

import android.content.Context;
import com.google.mediapipe.framework.Graph;
import com.google.mediapipe.framework.MediaPipeException;
import com.google.mediapipe.framework.Packet;
import com.google.mediapipe.framework.PacketCreator;
import java.io.IOException;
import java.io.InputStream;
/* compiled from: PG */
/* renamed from: cdt  reason: default package */
/* loaded from: classes.dex */
public final class cdt extends cea {
    public static final lph a = flc.a;
    public final cdp d;
    public Graph e;
    public PacketCreator g;
    public long b = -1;
    public long c = -1;
    public final Object f = new Object();
    public long h = 0;

    public cdt(cdp cdpVar) {
        this.d = cdpVar;
    }

    @Override // defpackage.cdm
    public final int a() {
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.cea
    public final synchronized void b(Context context, String str) {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/CascadeEmotionRecognizer", "initialize", 57, "CascadeEmotionRecognizer.java")).s("initialize(): initializing CascadeEmotionRecognizer.");
        nzl nzlVar = mlf.a;
        boolean containsKey = nzlVar.a.containsKey(mzz.class);
        String concat = String.valueOf(str).concat("/ec_ser_20240617_non_calibrated_NON_OPTIMIZED.tflite");
        if (containsKey && !((String) nzlVar.a.get(mzz.class)).equals("speech.soda.RecognitionEvent")) {
            throw new MediaPipeException(mle.ALREADY_EXISTS.ordinal(), "Protobuf type name: speech.soda.RecognitionEvent conflicts with: ".concat(String.valueOf((String) nzlVar.a.get(mzz.class))));
        }
        nzlVar.a.put(mzz.class, "speech.soda.RecognitionEvent");
        synchronized (this.f) {
            Graph graph = this.e;
            if (graph != null) {
                graph.c();
                this.e.g();
                this.e = null;
            }
            Graph graph2 = new Graph();
            this.e = graph2;
            InputStream open = context.getAssets().open("speech_emotion_graph");
            int available = open.available();
            byte[] bArr = new byte[available];
            if (open.read(bArr) == available) {
                if (open != null) {
                    open.close();
                }
                graph2.d((mbp) mnz.parseFrom(mbp.a, bArr, mnl.a()));
                mns createBuilder = mbs.a.createBuilder();
                createBuilder.ab(c("ARG_max_wait_time_ms", 2000.0d));
                createBuilder.ab(c("ARG_window_samples", 80000.0d));
                mns createBuilder2 = mbr.a.createBuilder();
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                mbr mbrVar = (mbr) createBuilder2.b;
                mbrVar.b |= 1;
                mbrVar.c = "ARG_speech_emotion_model_path";
                mns createBuilder3 = mbq.a.createBuilder();
                if (!createBuilder3.b.isMutable()) {
                    createBuilder3.o();
                }
                mbq mbqVar = (mbq) createBuilder3.b;
                mbqVar.b = 1;
                mbqVar.c = concat;
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                mbr mbrVar2 = (mbr) createBuilder2.b;
                mbq mbqVar2 = (mbq) createBuilder3.m();
                mbqVar2.getClass();
                mbrVar2.d = mbqVar2;
                mbrVar2.b |= 2;
                createBuilder.ab((mbr) createBuilder2.m());
                mbs mbsVar = (mbs) createBuilder.m();
                mns createBuilder4 = mbo.a.createBuilder();
                mnu mnuVar = (mnu) mbn.a.createBuilder();
                mnx mnxVar = mbt.b;
                mns createBuilder5 = mbt.a.createBuilder();
                if (!createBuilder5.b.isMutable()) {
                    createBuilder5.o();
                }
                mbt mbtVar = (mbt) createBuilder5.b;
                mbsVar.getClass();
                mbtVar.d = mbsVar;
                mbtVar.c |= 1;
                mnuVar.as(mnxVar, (mbt) createBuilder5.m());
                if (!createBuilder4.b.isMutable()) {
                    createBuilder4.o();
                }
                mbo mboVar = (mbo) createBuilder4.b;
                mbn mbnVar = (mbn) mnuVar.m();
                mbnVar.getClass();
                mboVar.c = mbnVar;
                mboVar.b |= 1;
                graph2.e((mbo) createBuilder4.m());
                PacketCreator packetCreator = new PacketCreator(graph2);
                this.g = packetCreator;
                graph2.i(Packet.create(packetCreator.nativeCreateTimeSeriesHeader(packetCreator.a.a(), 1, 16000.0d)));
                graph2.h(new cds(this));
                graph2.f();
            } else {
                throw new IOException("Failed to read graph file");
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/CascadeEmotionRecognizer", "close", 184, "CascadeEmotionRecognizer.java")).s("close(): closing CascadeEmotionRecognizer.");
        synchronized (this.f) {
            Graph graph = this.e;
            if (graph != null) {
                graph.c();
                this.e.g();
                this.e = null;
            }
        }
    }
}
