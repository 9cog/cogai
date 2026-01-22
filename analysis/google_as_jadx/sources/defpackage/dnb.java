package defpackage;

import j$.util.Objects;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: dnb  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dnb implements Consumer {
    private final /* synthetic */ int a;

    public /* synthetic */ dnb(int i) {
        this.a = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    lph lphVar = dnn.a;
                    div divVar = ((dnl) obj).d;
                    Objects.requireNonNull(divVar);
                    dor.a(new dmz(divVar, 0));
                    return;
                }
                ((Runnable) obj).run();
                return;
            }
            lph lphVar2 = dnn.a;
            ((map) obj).cancel(false);
            return;
        }
        lph lphVar3 = dnn.a;
        div divVar2 = ((dnl) obj).d;
        Objects.requireNonNull(divVar2);
        dor.a(new dmz(divVar2, 1));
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
