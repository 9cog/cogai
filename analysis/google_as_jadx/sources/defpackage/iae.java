package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
/* compiled from: PG */
/* renamed from: iae  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iae implements lzc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ iae(ial ialVar, hvw hvwVar, int i) {
        this.c = i;
        this.b = ialVar;
        this.a = hvwVar;
    }

    /* JADX WARN: Type inference failed for: r4v32, types: [java.lang.Object, java.util.Comparator] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        switch (this.c) {
            case 0:
                Object obj2 = this.b;
                return ((ial) this.a).i((igi) obj2, (igi) obj, 1102);
            case 1:
                Object obj3 = this.b;
                return ((ial) this.a).i((igi) obj3, (igi) obj, 1101);
            case 2:
                ial ialVar = (ial) this.b;
                return knj.D(ialVar.b(ialVar.c.e((hvw) this.a)), new iae(ialVar, (igi) obj, 7), ialVar.d);
            case 3:
                final List list = (List) obj;
                final ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (true) {
                    Object obj4 = this.a;
                    if (it.hasNext()) {
                        arrayList.add(((ial) obj4).b.e((hvw) it.next()));
                    } else {
                        final Boolean bool = (Boolean) this.b;
                        final ial ialVar2 = (ial) obj4;
                        return gsc.H(arrayList).n(new lzb() { // from class: iak
                            @Override // defpackage.lzb
                            public final man a() {
                                man I = mgb.I(true);
                                int i = 0;
                                while (true) {
                                    List list2 = list;
                                    ial ialVar3 = ial.this;
                                    if (i < list2.size()) {
                                        I = knj.D(I, new iah(ialVar3, (hvw) list2.get(i), (hvy) mgb.P((Future) arrayList.get(i)), 1), ialVar3.d);
                                        i++;
                                    } else {
                                        return knj.C(I, new iag(bool, 0), ialVar3.d);
                                    }
                                }
                            }
                        }, ialVar2.d);
                    }
                }
            case 4:
                ial ialVar3 = (ial) this.a;
                return knj.D(ialVar3.b(ialVar3.c.f((lhz) this.b)), new iae(ialVar3, (igi) obj, 9), ialVar3.d);
            case Barcode.PRODUCT /* 5 */:
                Object obj5 = this.b;
                return ((ial) this.a).i((igi) obj5, (igi) obj, 1104);
            case Barcode.SMS /* 6 */:
                ial ialVar4 = (ial) this.b;
                return knj.D(ialVar4.b(ialVar4.c.g((hvw) this.a)), new iae(ialVar4, (igi) obj, 0), ialVar4.d);
            case Barcode.TEXT /* 7 */:
                Object obj6 = this.b;
                return ((ial) this.a).i((igi) obj6, (igi) obj, 1100);
            case 8:
                ial ialVar5 = (ial) this.a;
                return knj.D(ialVar5.b(ialVar5.c.c()), new iah(ialVar5, (igi) obj, (Comparator) this.b, 0), ialVar5.d);
            default:
                Object obj7 = this.b;
                return ((ial) this.a).i((igi) obj7, (igi) obj, 1100);
        }
    }

    public /* synthetic */ iae(ial ialVar, Object obj, int i) {
        this.c = i;
        this.a = ialVar;
        this.b = obj;
    }
}
