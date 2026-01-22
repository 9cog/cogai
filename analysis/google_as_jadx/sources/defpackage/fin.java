package defpackage;

import j$.time.Instant;
import j$.util.Collection;
import j$.util.function.Consumer$CC;
import java.util.Iterator;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: fin  reason: default package */
/* loaded from: classes.dex */
final class fin extends ofb implements ofx {
    Object a;
    int b;
    final /* synthetic */ fio c;
    final /* synthetic */ long d;
    final /* synthetic */ long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fin(fio fioVar, long j, long j2, oei oeiVar) {
        super(2, oeiVar);
        this.c = fioVar;
        this.d = j;
        this.e = j2;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fin) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.oev
    public final Object b(Object obj) {
        Iterator it;
        oeq oeqVar = oeq.a;
        if (this.b != 0) {
            Object obj2 = this.a;
            obr.k(obj);
            it = obj2;
        } else {
            obr.k(obj);
            fio fioVar = this.c;
            fioVar.a.h(this.d, this.e);
            fio fioVar2 = this.c;
            final long j = this.d;
            final long j2 = this.e;
            jzm jzmVar = fioVar2.d;
            for (fez fezVar : jzmVar.g.values()) {
                fezVar.e();
            }
            Collection.EL.stream(((fjv) jzmVar.e).a).forEach(new Consumer() { // from class: fjs
                @Override // java.util.function.Consumer
                public final void accept(Object obj3) {
                    ((ffs) obj3).f(j, j2);
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            it = this.c.c.iterator();
        }
        while (it.hasNext()) {
            Instant ofEpochMilli = Instant.ofEpochMilli(this.d);
            ogo.d(ofEpochMilli, "ofEpochMilli(...)");
            Instant ofEpochMilli2 = Instant.ofEpochMilli(this.e);
            ogo.d(ofEpochMilli2, "ofEpochMilli(...)");
            this.a = it;
            this.b = 1;
            if (((ewy) it.next()).g(ofEpochMilli, ofEpochMilli2, this) == oeqVar) {
                return oeqVar;
            }
        }
        this.c.b.a();
        return true;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new fin(this.c, this.d, this.e, oeiVar);
    }
}
