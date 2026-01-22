package defpackage;

import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.Locale;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cur  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cur implements Consumer {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ cur(dyz dyzVar, mzz mzzVar, int i) {
        this.c = i;
        this.b = dyzVar;
        this.a = mzzVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.c != 0) {
            lph lphVar = cux.a;
            ((dza) obj).a((dyz) this.b, (mzz) this.a);
            return;
        }
        Object obj2 = this.a;
        lph lphVar2 = cux.a;
        ((clx) obj).n(Optional.of(obj2), (dzi) this.b);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.c != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public /* synthetic */ cur(Locale locale, dzi dziVar, int i) {
        this.c = i;
        this.a = locale;
        this.b = dziVar;
    }
}
