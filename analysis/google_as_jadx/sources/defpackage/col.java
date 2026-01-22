package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: col  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class col implements Consumer {
    public final /* synthetic */ int a;
    private final /* synthetic */ int b;

    public /* synthetic */ col(int i, int i2) {
        this.b = i2;
        this.a = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                int i2 = 3;
                if (i != 2) {
                    if (i != 3) {
                        ((egr) obj).f((bhv) cor.G(4, cor.J(this.a)).m());
                        return;
                    }
                    egr egrVar = (egr) obj;
                    lph lphVar = cor.a;
                    mns createBuilder = bii.a.createBuilder();
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    int i3 = this.a;
                    bii biiVar = (bii) createBuilder.b;
                    biiVar.c = i3 - 1;
                    biiVar.b |= 1;
                    egrVar.r((bii) createBuilder.m());
                    return;
                }
                egr egrVar2 = (egr) obj;
                lph lphVar2 = cor.a;
                if (this.a == 1) {
                    i2 = 2;
                }
                mns createBuilder2 = bhu.a.createBuilder();
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                bhu bhuVar = (bhu) createBuilder2.b;
                bhuVar.c = i2 - 1;
                bhuVar.b = 1 | bhuVar.b;
                egrVar2.e((bhu) createBuilder2.m());
                return;
            }
            ((egr) obj).f((bhv) cor.G(5, cor.J(this.a)).m());
            return;
        }
        ((egr) obj).q((bih) cor.I(this.a).m());
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                    return Consumer$CC.$default$andThen(this, consumer);
                }
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
