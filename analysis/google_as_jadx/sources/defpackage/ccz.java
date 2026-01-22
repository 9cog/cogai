package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: ccz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ccz implements Consumer {
    private final /* synthetic */ int a;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                lph lphVar = cdi.a;
                ((man) obj).cancel(false);
                return;
            }
            lph lphVar2 = cdi.a;
            ((man) obj).cancel(false);
            return;
        }
        lph lphVar3 = cdi.a;
        ((man) obj).cancel(false);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
