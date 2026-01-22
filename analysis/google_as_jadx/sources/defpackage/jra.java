package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: jra  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jra implements Consumer {
    private final /* synthetic */ int a;

    public /* synthetic */ jra(int i) {
        this.a = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    ((bdy) obj).z();
                    return;
                } else {
                    ((bdy) obj).A();
                    return;
                }
            }
            ((jrf) obj).j();
            return;
        }
        ((jrf) obj).b(myf.ERRORTYPE_ENQUEUE_FAIL);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
