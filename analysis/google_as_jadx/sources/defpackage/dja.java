package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: dja  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dja implements Consumer {
    public final /* synthetic */ int a;
    private final /* synthetic */ int b;

    public /* synthetic */ dja(int i, int i2) {
        this.b = i2;
        this.a = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    lph lphVar = djf.B;
                    ((cxc) obj).o(this.a);
                    return;
                }
                lph lphVar2 = djf.B;
                ((dme) obj).b().Z(this.a);
                return;
            }
            lph lphVar3 = djf.B;
            ((dme) obj).h(this.a);
            return;
        }
        lph lphVar4 = djf.B;
        ((dme) obj).b().aa(this.a);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.b;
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
