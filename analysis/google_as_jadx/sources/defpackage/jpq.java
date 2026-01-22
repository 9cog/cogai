package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: jpq  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jpq implements Consumer {
    private final /* synthetic */ int a;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            ((jrf) obj).b(myf.ERRORTYPE_GPRC_FAIL);
                            return;
                        } else {
                            ((jrf) obj).b(myf.ERRORTYPE_DIALOG_CANCELED);
                            return;
                        }
                    }
                    ((jrf) obj).c();
                    return;
                }
                ((jrf) obj).b(myf.ERRORTYPE_GPRC_FAIL);
                return;
            }
            ((jrf) obj).b(myf.ERRORTYPE_GRPC_ACTIVITY_MISSING);
            return;
        }
        ((jrf) obj).i();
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
