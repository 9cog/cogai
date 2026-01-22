package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: jvi  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jvi implements Consumer {
    public final /* synthetic */ String a;
    private final /* synthetic */ int b;

    public /* synthetic */ jvi(String str, int i) {
        this.b = i;
        this.a = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                ((jtr) obj).c(this.a);
                return;
            } else {
                ((jts) obj).b(this.a);
                return;
            }
        }
        ((jtr) obj).h(this.a);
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
