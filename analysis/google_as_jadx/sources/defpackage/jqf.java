package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: jqf  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jqf implements Consumer {
    private final /* synthetic */ int a;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                ((bdy) obj).A();
                return;
            } else {
                ((jrf) obj).g();
                return;
            }
        }
        ((bdy) obj).z();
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
