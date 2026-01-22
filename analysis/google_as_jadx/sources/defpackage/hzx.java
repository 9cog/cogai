package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.util.Comparator;
/* compiled from: PG */
/* renamed from: hzx  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hzx implements lzc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ hzx(iac iacVar, Object obj, int i) {
        this.c = i;
        this.a = iacVar;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.Comparator] */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v42, types: [java.lang.Object, java.util.Comparator] */
    /* JADX WARN: Type inference failed for: r4v45, types: [java.util.List, java.lang.Object] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        switch (this.c) {
            case 0:
                iac iacVar = (iac) this.a;
                return knj.D(iacVar.n(iacVar.a.c()), new iaa(iacVar, (igi) obj, (Comparator) this.b, 1), iacVar.b);
            case 1:
                Object obj2 = this.b;
                return ((iac) this.a).o((igi) obj2, (igi) obj, 1087);
            case 2:
                Object obj3 = this.b;
                return ((iac) this.a).o((igi) obj3, (igi) obj, 1094);
            case 3:
                Object obj4 = this.b;
                return ((iac) this.a).o((igi) obj4, (igi) obj, 1098);
            case 4:
                Object obj5 = this.b;
                return ((iac) this.a).o((igi) obj5, (igi) obj, 1096);
            case Barcode.PRODUCT /* 5 */:
                iac iacVar2 = (iac) this.a;
                return knj.D(iacVar2.n(iacVar2.a.m(this.b)), new hzx(iacVar2, (igi) obj, 8), iacVar2.b);
            case Barcode.SMS /* 6 */:
                Object obj6 = this.b;
                return ((iac) this.a).o((igi) obj6, (igi) obj, 1095);
            case Barcode.TEXT /* 7 */:
                Object obj7 = this.b;
                return ((iac) this.a).o((igi) obj7, (igi) obj, 1088);
            case 8:
                Object obj8 = this.b;
                return ((iac) this.a).o((igi) obj8, (igi) obj, 1097);
            case Barcode.WIFI /* 9 */:
                iac iacVar3 = (iac) this.b;
                return knj.D(iacVar3.n(iacVar3.a.i((hvs) this.a)), new hzx(iacVar3, (igi) obj, 14), iacVar3.b);
            case Barcode.GEO /* 10 */:
                iac iacVar4 = (iac) this.b;
                return knj.D(iacVar4.n(iacVar4.a.h((hvs) this.a)), new hzx(iacVar4, (igi) obj, 17), iacVar4.b);
            case Barcode.CALENDAR_EVENT /* 11 */:
                Object obj9 = this.b;
                return ((iac) this.a).o((igi) obj9, (igi) obj, 1099);
            case Barcode.DRIVER_LICENSE /* 12 */:
                iac iacVar5 = (iac) this.a;
                return knj.D(iacVar5.n(iacVar5.a.d()), new iaa(iacVar5, (igi) obj, (Comparator) this.b, 2), iacVar5.b);
            case Barcode.BOARDING_PASS /* 13 */:
                iac iacVar6 = (iac) this.a;
                return knj.D(iacVar6.n(iacVar6.a.j(this.b)), new hzx(iacVar6, (igi) obj, 2), iacVar6.b);
            case 14:
                Object obj10 = this.b;
                return ((iac) this.a).o((igi) obj10, (igi) obj, 1089);
            case 15:
                iac iacVar7 = (iac) this.b;
                return knj.D(iacVar7.n(iacVar7.a.g((hvs) this.a)), new hzx(iacVar7, (igi) obj, 1), iacVar7.b);
            case 16:
                iac iacVar8 = (iac) this.b;
                return knj.D(iacVar8.n(iacVar8.a.a((hvj) this.a)), new hzx(iacVar8, (igi) obj, 4), iacVar8.b);
            default:
                Object obj11 = this.b;
                return ((iac) this.a).o((igi) obj11, (igi) obj, 1090);
        }
    }

    public /* synthetic */ hzx(iac iacVar, mnz mnzVar, int i) {
        this.c = i;
        this.b = iacVar;
        this.a = mnzVar;
    }
}
