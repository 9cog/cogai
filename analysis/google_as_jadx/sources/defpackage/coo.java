package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: coo  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class coo implements Consumer {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ coo(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                egr egrVar = (egr) obj;
                lph lphVar = cor.a;
                mns createBuilder = bic.a.createBuilder();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                Object obj2 = this.a;
                bic bicVar = (bic) createBuilder.b;
                obj2.getClass();
                bicVar.b = 1 | bicVar.b;
                bicVar.c = (String) obj2;
                egrVar.p((bic) createBuilder.m());
                return;
            }
            lph lphVar2 = cor.a;
            ((egr) obj).q((bih) ((mns) this.a).m());
            return;
        }
        lph lphVar3 = cor.a;
        ((egr) obj).o((bib) ((mns) this.a).m());
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
