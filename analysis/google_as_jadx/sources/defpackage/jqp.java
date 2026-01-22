package defpackage;

import android.speech.ModelDownloadListener;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: jqp  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jqp implements Consumer {
    private final /* synthetic */ int a;

    public /* synthetic */ jqp(int i) {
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
                            if (i != 5) {
                                ((ModelDownloadListener) obj).onScheduled();
                                return;
                            } else {
                                ((ModelDownloadListener) obj).onSuccess();
                                return;
                            }
                        }
                        ((jrf) obj).b(myf.ERRORTYPE_PACK_READ);
                        return;
                    }
                    ((jrf) obj).h();
                    return;
                }
                ((jrf) obj).b(myf.ERRORTYPE_NO_LP_SUPPORTED);
                return;
            }
            ((ModelDownloadListener) obj).onError(15);
            return;
        }
        ((bdy) obj).B(13);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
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
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
