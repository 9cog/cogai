package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: coc  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class coc implements Consumer {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ coc(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            ((cnt) obj).C((String) this.a);
                            return;
                        } else {
                            ((cnt) obj).j((cnr) this.a);
                            return;
                        }
                    }
                    ((cnt) obj).x((String) this.a);
                    return;
                }
                ((cnt) obj).u((cns) this.a);
                return;
            }
            ((cnt) obj).r((String) this.a);
            return;
        }
        ((cnt) obj).k((cnr) this.a);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                    return Consumer$CC.$default$andThen(this, consumer);
                }
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
