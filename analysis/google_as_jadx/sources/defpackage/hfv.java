package defpackage;

import j$.util.function.Function$CC;
import java.util.function.Function;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hfv  reason: default package */
/* loaded from: classes.dex */
public class hfv implements Function {
    @Override // java.util.function.Function
    /* renamed from: a */
    public final bgp apply(hfr hfrVar) {
        mns createBuilder = bgp.a.createBuilder();
        if ((hfrVar.b & 1) != 0) {
            Function function = hgn.a;
            hft b = hft.b(hfrVar.c);
            if (b == null) {
                b = hft.UNKNOWN_COUNT;
            }
            mrz mrzVar = (mrz) function.apply(b);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bgp bgpVar = (bgp) createBuilder.b;
            bgpVar.c = mrzVar.bu;
            bgpVar.b |= 1;
        }
        return (bgp) createBuilder.m();
    }

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        return Function$CC.$default$andThen(this, function);
    }

    public final /* synthetic */ Function compose(Function function) {
        return Function$CC.$default$compose(this, function);
    }
}
