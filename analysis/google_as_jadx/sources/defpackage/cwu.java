package defpackage;

import j$.util.function.Consumer$CC;
import java.util.Locale;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cwu  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cwu implements Consumer {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ cwu(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, clw] */
    /* JADX WARN: Type inference failed for: r2v5, types: [cuf, java.lang.Object] */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                this.a.i((Locale) obj);
                return;
            }
            clx clxVar = (clx) obj;
            clw clwVar = ((cxb) this.a).k;
            if (clwVar != null) {
                clxVar.m(clwVar);
                return;
            }
            return;
        }
        lph lphVar = cxb.a;
        ((clx) obj).t(this.a);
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
