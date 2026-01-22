package defpackage;

import android.media.AudioAttributes;
import android.media.audiopolicy.AudioMixingRule;
/* compiled from: PG */
/* renamed from: dcm  reason: default package */
/* loaded from: classes.dex */
final class dcm {
    private static final lhz a = lhz.J(1, 0);
    private static final lhz b = new lmy(2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(chv chvVar, AudioMixingRule.Builder builder) {
        lhz lhzVar;
        chv chvVar2 = chv.AUDIO_SOURCE_MEDIA;
        int ordinal = chvVar.ordinal();
        if (ordinal != 0) {
            if (ordinal == 2) {
                lhzVar = b;
            } else {
                throw new IllegalArgumentException("Illegal audio source: ".concat(String.valueOf(String.valueOf(chvVar))));
            }
        } else {
            lhzVar = a;
        }
        lnq it = lhzVar.iterator();
        while (it.hasNext()) {
            builder.addRule(new AudioAttributes.Builder().setUsage(((Integer) it.next()).intValue()).build(), 1);
        }
    }
}
