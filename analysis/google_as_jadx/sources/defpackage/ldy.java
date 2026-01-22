package defpackage;

import j$.util.function.BiFunction$CC;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: ldy  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ldy implements BinaryOperator {
    private final /* synthetic */ int a;

    public /* synthetic */ ldy(int i) {
        this.a = i;
    }

    public final /* synthetic */ BiFunction andThen(Function function) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return BiFunction$CC.$default$andThen(this, function);
                    }
                    return BiFunction$CC.$default$andThen(this, function);
                }
                return BiFunction$CC.$default$andThen(this, function);
            }
            return BiFunction$CC.$default$andThen(this, function);
        }
        return BiFunction$CC.$default$andThen(this, function);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.lang.Iterable] */
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        lia liaVar = (lia) obj;
                        Map map = ((lia) obj2).a;
                        if (map != null) {
                            for (Map.Entry entry : map.entrySet()) {
                                liaVar.g(entry.getKey(), ((lgg) entry.getValue()).f());
                            }
                        }
                        return liaVar;
                    }
                    lgu lguVar = (lgu) obj;
                    lguVar.g((lgu) obj2);
                    return lguVar;
                }
                lhx lhxVar = (lhx) obj;
                lhxVar.k((lhx) obj2);
                return lhxVar;
            }
            bdy bdyVar = (bdy) obj;
            for (llu lluVar : ((bdy) obj2).a) {
                bdyVar.l(lluVar);
            }
            return bdyVar;
        }
        lgl lglVar = (lgl) obj;
        lgl lglVar2 = (lgl) obj2;
        lglVar.a(lglVar2.a, lglVar2.b);
        return lglVar;
    }
}
