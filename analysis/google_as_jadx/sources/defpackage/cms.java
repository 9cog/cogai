package defpackage;

import j$.util.function.Consumer$CC;
import java.util.Locale;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cms  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cms implements Consumer {
    public final /* synthetic */ Locale a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ cms(Object obj, Locale locale, int i) {
        this.c = i;
        this.b = obj;
        this.a = locale;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i;
        if (this.c != 0) {
            clu.c(this.a);
            man c = ((gsb) obj).c();
            Object obj2 = this.b;
            ((cmw) obj2).p.g(c, cmw.a);
            return;
        }
        clm clmVar = (clm) obj;
        if (((cmt) this.b).d.n.get(this.a) == cll.DOWNLOADED) {
            i = 1;
        } else {
            i = 2;
        }
        clmVar.a(i);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.c != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
