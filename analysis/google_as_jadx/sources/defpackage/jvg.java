package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: jvg  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jvg implements Consumer {
    public final /* synthetic */ String a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ jvg(String str, Object obj, int i) {
        this.c = i;
        this.a = str;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                ((jtr) obj).d(this.a, (jsz) this.b);
                return;
            }
            ((jts) obj).g(this.a, (jtu) this.b);
            return;
        }
        ((jtr) obj).f(this.a, (jtv) this.b);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
