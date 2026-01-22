package defpackage;

import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: dlh  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dlh implements Consumer {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ dlh(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, dkr] */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.b != 0) {
            this.a.c((dln) obj);
            return;
        }
        ((dmb) obj).j();
        ((dlo) this.a).h = Optional.empty();
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.b != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
