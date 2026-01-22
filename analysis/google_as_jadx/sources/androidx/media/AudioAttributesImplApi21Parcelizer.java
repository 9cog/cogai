package androidx.media;

import android.media.AudioAttributes;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(ali aliVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) aliVar.b(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = aliVar.a(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, ali aliVar) {
        aliVar.i(audioAttributesImplApi21.a, 1);
        aliVar.h(audioAttributesImplApi21.b, 2);
    }
}
