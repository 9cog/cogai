package androidx.media;

import androidx.versionedparcelable.a;
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f4679a = aVar.p(audioAttributesImplBase.f4679a, 1);
        audioAttributesImplBase.f4680b = aVar.p(audioAttributesImplBase.f4680b, 2);
        audioAttributesImplBase.f4681c = aVar.p(audioAttributesImplBase.f4681c, 3);
        audioAttributesImplBase.f4682d = aVar.p(audioAttributesImplBase.f4682d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, a aVar) {
        aVar.x(false, false);
        aVar.F(audioAttributesImplBase.f4679a, 1);
        aVar.F(audioAttributesImplBase.f4680b, 2);
        aVar.F(audioAttributesImplBase.f4681c, 3);
        aVar.F(audioAttributesImplBase.f4682d, 4);
    }
}
