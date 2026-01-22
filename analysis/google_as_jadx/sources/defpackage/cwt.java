package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cwt  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cwt implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((clx) obj).j();
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
