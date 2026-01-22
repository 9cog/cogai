package defpackage;

import j$.time.Instant;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: gmp  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gmp implements Consumer {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ gmp(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.b != 0) {
            String str = (String) obj;
            Object obj2 = this.a;
            synchronized (((gmv) obj2).b) {
                gms gmsVar = ((gmv) obj2).f;
                gmq e = gmr.e();
                ((gmc) e).b = 6;
                e.c(Instant.now().toEpochMilli());
                e.b(str);
                gmsVar.a(e.a());
            }
            return;
        }
        lph lphVar = gmv.a;
        ((egr) obj).c((bgi) this.a);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.b != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
