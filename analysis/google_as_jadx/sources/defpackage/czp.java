package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: czp  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class czp implements Consumer {
    public final /* synthetic */ oft a;
    private final /* synthetic */ int b;

    public /* synthetic */ czp(oft oftVar, int i) {
        this.b = i;
        this.a = oftVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    lph lphVar = czy.a;
                    this.a.a(obj);
                    return;
                }
                lph lphVar2 = czy.a;
                this.a.a(obj);
                return;
            }
            lph lphVar3 = czy.a;
            this.a.a(obj);
            return;
        }
        lph lphVar4 = czy.a;
        this.a.a(obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
