package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cus  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cus implements Consumer {
    private final /* synthetic */ int a;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.a != 0) {
            ((cua) obj).a();
        } else {
            eqh eqhVar = (eqh) obj;
            throw null;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.a != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
