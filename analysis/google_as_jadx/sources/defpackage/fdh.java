package defpackage;

import j$.util.Collection;
import j$.util.function.Predicate$CC;
import java.util.List;
import java.util.ListIterator;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: fdh  reason: default package */
/* loaded from: classes.dex */
public final class fdh implements fdc {
    public static final List a = obr.P("com.google.android.googlequicksearchbox", "com.google.android.inputmethod.latin");
    public final hdy b;
    private final eyu c;

    public fdh(eyu eyuVar, hdy hdyVar) {
        ogo.e(eyuVar, "eventBuffer");
        ogo.e(hdyVar, "configReader");
        this.c = eyuVar;
        this.b = hdyVar;
    }

    @Override // defpackage.fdc
    public final ewx e(ewx ewxVar) {
        Object obj;
        ogo.e(ewxVar, "predictionUpdate");
        final fdf fdfVar = new fdf(this);
        Collection.EL.removeIf(ewxVar.b, new Predicate() { // from class: fde
            public final /* synthetic */ Predicate and(Predicate predicate) {
                if (r2 != 0) {
                    return Predicate$CC.$default$and(this, predicate);
                }
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                if (r2 != 0) {
                    return Predicate$CC.$default$negate(this);
                }
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                if (r2 != 0) {
                    return Predicate$CC.$default$or(this, predicate);
                }
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj2) {
                boolean booleanValue;
                boolean booleanValue2;
                if (r2 != 0) {
                    oft oftVar = fdfVar;
                    List list = fdh.a;
                    booleanValue2 = ((Boolean) oftVar.a(obj2)).booleanValue();
                    return booleanValue2;
                }
                oft oftVar2 = fdfVar;
                List list2 = fdh.a;
                booleanValue = ((Boolean) oftVar2.a(obj2)).booleanValue();
                return booleanValue;
            }
        });
        if (!this.c.c().isEmpty()) {
            List c = this.c.c();
            ListIterator listIterator = c.listIterator(c.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    obj = listIterator.previous();
                    if (((ewl) obj) instanceof ewk) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            ewk ewkVar = (ewk) obj;
            if (ewkVar != null && !ogo.i(ewkVar.c.b, "com.android.settings")) {
                List list = ewxVar.b;
                final fdg fdgVar = fdg.a;
                Collection.EL.removeIf(list, new Predicate() { // from class: fde
                    public final /* synthetic */ Predicate and(Predicate predicate) {
                        if (r2 != 0) {
                            return Predicate$CC.$default$and(this, predicate);
                        }
                        return Predicate$CC.$default$and(this, predicate);
                    }

                    public final /* synthetic */ Predicate negate() {
                        if (r2 != 0) {
                            return Predicate$CC.$default$negate(this);
                        }
                        return Predicate$CC.$default$negate(this);
                    }

                    public final /* synthetic */ Predicate or(Predicate predicate) {
                        if (r2 != 0) {
                            return Predicate$CC.$default$or(this, predicate);
                        }
                        return Predicate$CC.$default$or(this, predicate);
                    }

                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        boolean booleanValue;
                        boolean booleanValue2;
                        if (r2 != 0) {
                            oft oftVar = fdgVar;
                            List list2 = fdh.a;
                            booleanValue2 = ((Boolean) oftVar.a(obj2)).booleanValue();
                            return booleanValue2;
                        }
                        oft oftVar2 = fdgVar;
                        List list22 = fdh.a;
                        booleanValue = ((Boolean) oftVar2.a(obj2)).booleanValue();
                        return booleanValue;
                    }
                });
            }
        }
        return ewxVar;
    }
}
