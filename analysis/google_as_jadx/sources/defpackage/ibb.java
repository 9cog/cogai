package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.util.DesugarCollections;
import java.util.Map;
/* compiled from: PG */
/* renamed from: ibb  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ibb implements kza {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ ibb(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r5v11, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v22, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.List, java.lang.Object] */
    @Override // defpackage.kza
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                return (hvt) DesugarCollections.unmodifiableMap(((hvq) obj).c).get(this.a);
            case 1:
                mns builder = ((hvq) obj).toBuilder();
                if (!builder.b.isMutable()) {
                    builder.o();
                }
                hvq hvqVar = (hvq) builder.b;
                moo mooVar = hvqVar.d;
                if (!mooVar.c()) {
                    hvqVar.d = mnz.mutableCopy(mooVar);
                }
                mmh.addAll(this.a, hvqVar.d);
                return (hvq) builder.m();
            case 2:
                mns builder2 = ((hvq) obj).toBuilder();
                for (hvs hvsVar : this.a) {
                    String str = hvsVar.c;
                    String str2 = hvsVar.d;
                    int i = iey.a;
                    builder2.U(hjl.g(hvsVar));
                }
                return (hvq) builder2.m();
            case 3:
                hvq hvqVar2 = (hvq) obj;
                mns builder3 = hvqVar2.toBuilder();
                ?? r5 = this.a;
                for (String str3 : DesugarCollections.unmodifiableMap(hvqVar2.b).keySet()) {
                    try {
                        r5.add(hjl.e(str3));
                    } catch (igj e) {
                        iey.k(e, "Failed to deserialize groupKey:".concat(String.valueOf(str3)));
                        builder3.U(str3);
                    }
                }
                return (hvq) builder3.m();
            case 4:
                Void r6 = (Void) obj;
                return this.a;
            case Barcode.PRODUCT /* 5 */:
                return (hvj) DesugarCollections.unmodifiableMap(((hvq) obj).b).get(this.a);
            case Barcode.SMS /* 6 */:
                mns builder4 = ((hvq) obj).toBuilder();
                builder4.U((String) this.a);
                return (hvq) builder4.m();
            case Barcode.TEXT /* 7 */:
                hvq hvqVar3 = (hvq) obj;
                mns builder5 = hvqVar3.toBuilder();
                ?? r52 = this.a;
                for (Map.Entry entry : DesugarCollections.unmodifiableMap(hvqVar3.b).entrySet()) {
                    String str4 = (String) entry.getKey();
                    try {
                        r52.add(new icm(hjl.e(str4), (hvj) entry.getValue()));
                    } catch (igj e2) {
                        builder5.U(str4);
                        iey.k(e2, "Failed to deserialized file group key: ".concat(String.valueOf(str4)));
                    }
                }
                return (hvq) builder5.m();
            default:
                Void r62 = (Void) obj;
                return this.a;
        }
    }
}
