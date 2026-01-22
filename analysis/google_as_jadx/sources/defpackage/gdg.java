package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: gdg  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gdg implements Consumer {
    private final /* synthetic */ int a;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    ((egy) obj).e();
                    return;
                } else {
                    ((egy) obj).c();
                    return;
                }
            }
            ((egy) obj).c();
            return;
        }
        ((egy) obj).e();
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
