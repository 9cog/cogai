package defpackage;

import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: jqa  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jqa implements Consumer {
    public final /* synthetic */ Optional a;
    private final /* synthetic */ int b;

    public /* synthetic */ jqa(Optional optional, int i) {
        this.b = i;
        this.a = optional;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                this.a.get();
                ((jpp) obj).c();
                return;
            }
            this.a.get();
            ((jpp) obj).f();
            return;
        }
        this.a.get();
        ((jpp) obj).d();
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
