package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: dfk  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dfk implements Consumer {
    public final /* synthetic */ clw a;
    private final /* synthetic */ int b;

    public /* synthetic */ dfk(clw clwVar, int i) {
        this.b = i;
        this.a = clwVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.b != 0) {
            lph lphVar = dfr.a;
            ((clx) obj).m(this.a);
            return;
        }
        lph lphVar2 = dfr.a;
        ((clx) obj).t(this.a);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.b != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
