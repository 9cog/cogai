package defpackage;

import j$.util.Collection;
import j$.util.function.Consumer$CC;
import java.util.Locale;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cts  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cts implements Consumer {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ cts(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, clv] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, clv] */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    this.a.l((Locale) obj, cll.AVAILABLE_FOR_DOWNLOAD);
                    return;
                }
                Collection.EL.stream(this.a).forEach(new cts((clv) obj, 3));
                return;
            }
            lph lphVar = ctx.a;
            this.a.l((Locale) obj, cll.DOWNLOADED);
            return;
        }
        ?? r2 = this.a;
        lph lphVar2 = ctx.a;
        Collection.EL.stream(r2).forEach(new cts((clv) obj, 1));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
