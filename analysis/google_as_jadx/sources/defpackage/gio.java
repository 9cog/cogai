package defpackage;

import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: gio  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gio implements Consumer {
    public final /* synthetic */ jut a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ gio(String str, jut jutVar, int i) {
        this.c = i;
        this.b = str;
        this.a = jutVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.c != 0) {
            int i = gir.a;
            jut jutVar = this.a;
            ((jpp) obj).e((String) this.b, jutVar.d, jutVar.b);
            return;
        }
        int i2 = gir.a;
        ((Optional) this.b).isPresent();
        ((jrf) obj).k(this.a.b);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.c != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public /* synthetic */ gio(jut jutVar, Optional optional, int i) {
        this.c = i;
        this.a = jutVar;
        this.b = optional;
    }
}
