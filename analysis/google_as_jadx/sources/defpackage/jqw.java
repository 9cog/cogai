package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: jqw  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jqw implements Consumer {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ jqw(Object obj, Object obj2, int i) {
        this.c = i;
        this.a = obj;
        this.b = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.c != 0) {
            ((jrf) obj).d((String) this.a, ((jkw) this.b).b);
            return;
        }
        nzn nznVar = (nzn) this.b;
        jpp jppVar = (jpp) obj;
        if (((lhz) nznVar.a).isEmpty() && ((lhz) nznVar.c).isEmpty()) {
            ((lhz) nznVar.b).isEmpty();
        }
        jppVar.b(((jqx) this.a).a);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.c != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
