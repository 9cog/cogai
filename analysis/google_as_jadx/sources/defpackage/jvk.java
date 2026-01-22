package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: jvk  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jvk implements Consumer {
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;
    private final /* synthetic */ int c;

    public /* synthetic */ jvk(String str, int i, int i2) {
        this.c = i2;
        this.a = str;
        this.b = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.c != 0) {
            ((jts) obj).i(this.a, this.b);
            return;
        }
        ((jts) obj).i(this.a, this.b);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.c != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
