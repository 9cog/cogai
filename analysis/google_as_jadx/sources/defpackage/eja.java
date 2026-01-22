package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: eja  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class eja implements Consumer {
    private final /* synthetic */ int a;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.a != 0) {
            egr egrVar = (egr) obj;
            mns createBuilder = bgp.a.createBuilder();
            mrz mrzVar = mrz.AIAI_SUPERPACKS_PIR_DOWNLOAD_FAILURE;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bgp bgpVar = (bgp) createBuilder.b;
            bgpVar.c = mrzVar.bu;
            bgpVar.b |= 1;
            egrVar.s((bgp) createBuilder.m());
            return;
        }
        egr egrVar2 = (egr) obj;
        mns createBuilder2 = bgp.a.createBuilder();
        mrz mrzVar2 = mrz.AIAI_SUPERPACKS_PIR_DOWNLOAD_SUCCESS;
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        bgp bgpVar2 = (bgp) createBuilder2.b;
        bgpVar2.c = mrzVar2.bu;
        bgpVar2.b |= 1;
        egrVar2.s((bgp) createBuilder2.m());
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.a != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
