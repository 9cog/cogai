package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: gmi  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gmi implements Consumer {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ gmi(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                int i2 = gmj.a;
                ((egr) obj).k((bgl) this.a);
                return;
            }
            int i3 = gmj.a;
            ((egr) obj).k((bgl) this.a);
            return;
        }
        int i4 = gmj.a;
        ((egr) obj).k((bgl) ((mns) this.a).m());
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
