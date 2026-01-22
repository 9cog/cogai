package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cgf  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cgf implements Consumer {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ cgf(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.b != 0) {
            Object obj2 = this.a;
            cgj cgjVar = (cgj) ((cgk) obj2).c.get(cfe.VOICE_CALL);
            hgz.at(cgjVar);
            ((cfc) obj).g(cgjVar);
            return;
        }
        Object obj3 = this.a;
        cgj cgjVar2 = (cgj) ((cgg) obj3).a.c.get(cfe.VOICE_CALL);
        hgz.at(cgjVar2);
        ((cfc) obj).g(cgjVar2);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.b != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
