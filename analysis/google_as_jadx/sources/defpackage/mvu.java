package defpackage;
/* compiled from: PG */
/* renamed from: mvu  reason: default package */
/* loaded from: classes.dex */
final class mvu implements mog {
    private final /* synthetic */ int a;

    public mvu(int i) {
        this.a = i;
    }

    @Override // defpackage.mog
    public final /* synthetic */ Object a(int i) {
        Object obj = null;
        if (this.a != 0) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        obj = mvs.COMPLETION_STYLE_TOAST;
                    }
                } else {
                    obj = mvs.COMPLETION_STYLE_CARD;
                }
            } else {
                obj = mvs.COMPLETION_STYLE_UNKNOWN;
            }
            if (obj == null) {
                return mvs.UNRECOGNIZED;
            }
            return obj;
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    obj = mvw.PROMPT_STYLE_FIRST_CARD_MODAL;
                }
            } else {
                obj = mvw.PROMPT_STYLE_FIRST_CARD_NON_MODAL;
            }
        } else {
            obj = mvw.PROMPT_STYLE_UNKNOWN;
        }
        if (obj == null) {
            return mvw.UNRECOGNIZED;
        }
        return obj;
    }
}
