package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: jmj  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jmj implements kza {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ jmj(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object, java.lang.Iterable] */
    @Override // defpackage.kza
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                lgq lgqVar = (lgq) obj;
                Object obj2 = this.a;
                ((jmn) obj2).d.a(jjc.g);
                return lgqVar;
            case 1:
                lgq lgqVar2 = (lgq) obj;
                Object obj3 = this.a;
                ((jmn) obj3).d.a(jjc.h);
                return lgqVar2;
            case 2:
                jkw jkwVar = (jkw) obj;
                Object obj4 = this.a;
                ((jmn) obj4).d.a(jjc.k);
                return jkwVar;
            case 3:
                lph lphVar = jmn.a;
                Stream filter = Collection.EL.stream((lhz) obj).filter(new Predicate() { // from class: jmk
                    public final /* synthetic */ Predicate and(Predicate predicate) {
                        return Predicate$CC.$default$and(this, predicate);
                    }

                    public final /* synthetic */ Predicate negate() {
                        return Predicate$CC.$default$negate(this);
                    }

                    public final /* synthetic */ Predicate or(Predicate predicate) {
                        return Predicate$CC.$default$or(this, predicate);
                    }

                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj5) {
                        return ((jkw) obj5).c();
                    }
                });
                int i = lgq.d;
                lgl lglVar = new lgl();
                lglVar.i((lgq) filter.collect(led.a));
                lglVar.i(this.a);
                return lglVar.f();
            case 4:
                lgq lgqVar3 = (lgq) obj;
                Object obj5 = this.a;
                ((jmn) obj5).d.a(jjc.i);
                return lgqVar3;
            case Barcode.PRODUCT /* 5 */:
                jla jlaVar = (jla) obj;
                Object obj6 = this.a;
                ((jmn) obj6).d.a(jjc.l);
                return jlaVar;
            case Barcode.SMS /* 6 */:
                jla jlaVar2 = (jla) obj;
                Object obj7 = this.a;
                ((jmn) obj7).d.a(jjc.l);
                return jlaVar2;
            default:
                jkw jkwVar2 = (jkw) obj;
                Object obj8 = this.a;
                ((jmn) obj8).d.a(jjc.j);
                return jkwVar2;
        }
    }
}
