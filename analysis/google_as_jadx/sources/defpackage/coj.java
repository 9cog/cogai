package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: coj  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class coj implements Consumer {
    private final /* synthetic */ int a;

    public /* synthetic */ coj(int i) {
        this.a = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            ((egr) obj).g((bhw) cor.H(2).m());
                            return;
                        } else {
                            ((egr) obj).g((bhw) cor.H(4).m());
                            return;
                        }
                    }
                    ((egr) obj).g((bhw) cor.H(6).m());
                    return;
                }
                ((egr) obj).g((bhw) cor.H(7).m());
                return;
            }
            ((egr) obj).g((bhw) cor.H(8).m());
            return;
        }
        lph lphVar = cor.a;
        ((egr) obj).i((bhy) cor.E(mry.SUGGEST_DETECTED_LANGUAGES_DISMISSAL_COUNT, 0).m());
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                    return Consumer$CC.$default$andThen(this, consumer);
                }
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
