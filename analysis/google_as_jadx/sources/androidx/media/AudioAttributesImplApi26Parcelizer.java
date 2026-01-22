package androidx.media;

import android.media.AudioAttributes;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(ali aliVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) aliVar.b(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = aliVar.a(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, ali aliVar) {
        aliVar.i(audioAttributesImplApi26.a, 1);
        aliVar.h(audioAttributesImplApi26.b, 2);
    }
}
