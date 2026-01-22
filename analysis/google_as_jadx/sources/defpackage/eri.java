package defpackage;

import android.appwidget.AppWidgetProviderInfo;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: eri  reason: default package */
/* loaded from: classes.dex */
final class eri extends ofb implements ofx {
    int a;
    final /* synthetic */ erm b;
    final /* synthetic */ String c;
    final /* synthetic */ int d;
    private final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eri(erm ermVar, String str, int i, oei oeiVar, int i2) {
        super(2, oeiVar);
        this.e = i2;
        this.b = ermVar;
        this.c = str;
        this.d = i;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                return ((eri) c((okh) obj, (oei) obj2)).b(ocn.a);
            }
            return ((eri) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((eri) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                oeq oeqVar = oeq.a;
                int i2 = this.a;
                obr.k(obj);
                if (i2 == 0) {
                    erm ermVar = this.b;
                    String str = this.c;
                    int i3 = this.d;
                    this.a = 1;
                    synchronized (ermVar) {
                        List list = ermVar.f;
                        final erl erlVar = new erl(str, i3);
                        Collection.EL.removeIf(list, new Predicate() { // from class: erg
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
                            public final boolean test(Object obj2) {
                                boolean booleanValue;
                                booleanValue = ((Boolean) oft.this.a(obj2)).booleanValue();
                                return booleanValue;
                            }
                        });
                    }
                    if (ocn.a == oeqVar) {
                        return oeqVar;
                    }
                }
                return ocn.a;
            }
            oeq oeqVar2 = oeq.a;
            if (this.a != 0) {
                obr.k(obj);
            } else {
                obr.k(obj);
                erm ermVar2 = this.b;
                String str2 = this.c;
                int i4 = this.d;
                this.a = 1;
                synchronized (ermVar2) {
                    Instant now = Instant.now();
                    ogo.d(now, "instant(...)");
                    List list2 = ermVar2.f;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list2) {
                        erf erfVar = (erf) obj2;
                        if (ogo.i(erfVar.a, str2) && erfVar.b == i4) {
                            arrayList.add(obj2);
                        }
                    }
                    List<AppWidgetProviderInfo> d = ermVar2.h.d(str2, i4);
                    ArrayList arrayList2 = new ArrayList(obr.aC(d));
                    for (AppWidgetProviderInfo appWidgetProviderInfo : d) {
                        arrayList2.add(erm.c(appWidgetProviderInfo, now));
                    }
                    ermVar2.f.removeAll(obr.al(arrayList, arrayList2));
                    ermVar2.f.addAll(obr.al(arrayList2, arrayList));
                }
                if (ocn.a == oeqVar2) {
                    return oeqVar2;
                }
            }
            return ocn.a;
        }
        oeq oeqVar3 = oeq.a;
        if (this.a != 0) {
            obr.k(obj);
        } else {
            obr.k(obj);
            erm ermVar3 = this.b;
            String str3 = this.c;
            int i5 = this.d;
            this.a = 1;
            synchronized (ermVar3) {
                Instant now2 = Instant.now();
                ogo.d(now2, "instant(...)");
                List<AppWidgetProviderInfo> d2 = ermVar3.h.d(str3, i5);
                ArrayList arrayList3 = new ArrayList(obr.aC(d2));
                for (AppWidgetProviderInfo appWidgetProviderInfo2 : d2) {
                    arrayList3.add(erm.c(appWidgetProviderInfo2, now2));
                }
                ermVar3.f.addAll(arrayList3);
            }
            if (ocn.a == oeqVar3) {
                return oeqVar3;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                return new eri(this.b, this.c, this.d, oeiVar, 2, (char[]) null);
            }
            return new eri(this.b, this.c, this.d, oeiVar, 1, (byte[]) null);
        }
        return new eri(this.b, this.c, this.d, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eri(erm ermVar, String str, int i, oei oeiVar, int i2, byte[] bArr) {
        super(2, oeiVar);
        this.e = i2;
        this.b = ermVar;
        this.c = str;
        this.d = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eri(erm ermVar, String str, int i, oei oeiVar, int i2, char[] cArr) {
        super(2, oeiVar);
        this.e = i2;
        this.b = ermVar;
        this.c = str;
        this.d = i;
    }
}
