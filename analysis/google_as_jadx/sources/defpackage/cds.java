package defpackage;

import com.google.mediapipe.framework.Packet;
import com.google.mediapipe.framework.PacketCallback;
import com.google.mediapipe.framework.PacketGetter;
/* compiled from: PG */
/* renamed from: cds  reason: default package */
/* loaded from: classes.dex */
final class cds implements PacketCallback {
    final /* synthetic */ cdt a;

    public cds(cdt cdtVar) {
        this.a = cdtVar;
    }

    @Override // com.google.mediapipe.framework.PacketCallback
    public final void process(Packet packet) {
        try {
            nce nceVar = (nce) mnz.parseFrom(nce.a, PacketGetter.nativeGetProtoBytes(packet.getNativeHandle()), mnl.a());
            cdp cdpVar = this.a.d;
            cdo cdoVar = new cdo(nceVar);
            mzz mzzVar = nceVar.e;
            if (mzzVar == null) {
                mzzVar = mzz.a;
            }
            cdpVar.aU(cdoVar, mzzVar);
        } catch (Exception e) {
            ((lpe) ((lpe) ((lpe) cdt.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/CascadeEmotionRecognizer$1", "process", (char) 237, "CascadeEmotionRecognizer.java")).s("Parse EmotionResults packet error.");
        }
    }
}
