package androidx.media;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(ali aliVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = aliVar.a(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = aliVar.a(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = aliVar.a(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = aliVar.a(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, ali aliVar) {
        aliVar.h(audioAttributesImplBase.a, 1);
        aliVar.h(audioAttributesImplBase.b, 2);
        aliVar.h(audioAttributesImplBase.c, 3);
        aliVar.h(audioAttributesImplBase.d, 4);
    }
}
