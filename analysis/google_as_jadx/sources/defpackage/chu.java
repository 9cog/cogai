package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: chu  reason: default package */
/* loaded from: classes.dex */
public abstract class chu {
    public static chc f(chq chqVar) {
        chc choVar;
        int ordinal = chqVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal == 4) {
                            choVar = new chr();
                        } else {
                            throw new IllegalArgumentException("newBuilderOfType(): Unexpected caption type: ".concat(String.valueOf(String.valueOf(chqVar))));
                        }
                    } else {
                        choVar = new chk();
                    }
                } else {
                    choVar = new chg(null);
                }
            } else {
                choVar = new chi(null);
            }
        } else {
            choVar = new cho(null);
        }
        choVar.a(chqVar);
        return choVar;
    }

    public static chi g() {
        return (chi) f(chq.SOUND_EVENT);
    }

    public static cho h() {
        cho choVar = (cho) f(chq.TRANSCRIPTION);
        choVar.g(Optional.empty());
        choVar.c(Optional.empty());
        return choVar;
    }

    public static boolean i(chu chuVar) {
        if (chuVar.j() == chq.TRANSCRIPTION && !((chp) chuVar).c) {
            return true;
        }
        return false;
    }

    public abstract chq j();
}
