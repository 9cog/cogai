package defpackage;

import j$.util.Collection;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: hac  reason: default package */
/* loaded from: classes.dex */
public final class hac {
    public static final lph a = flh.a;
    public final String b;
    public final lgy c;
    public final lgy d;

    private hac(String str, lgy lgyVar, lgy lgyVar2) {
        this.b = str;
        this.c = lgyVar;
        this.d = lgyVar2;
    }

    public static hac a(mfp mfpVar) {
        String str = mfpVar.d;
        lgu lguVar = new lgu();
        for (mfc mfcVar : mfpVar.c) {
            for (String str2 : mfcVar.c) {
                mfe b = mfe.b(mfcVar.d);
                if (b == null) {
                    b = mfe.UNKNOWN_ACTIVITY;
                }
                lguVar.h(str2, b);
            }
        }
        lgy b2 = lguVar.b();
        final lgu lguVar2 = new lgu();
        Collection.EL.stream(mfpVar.c).forEach(new Consumer() { // from class: hab
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                mfc mfcVar2 = (mfc) obj;
                lph lphVar = hac.a;
                mfe b3 = mfe.b(mfcVar2.d);
                if (b3 == null) {
                    b3 = mfe.UNKNOWN_ACTIVITY;
                }
                lgu.this.h(b3, lhz.G(mfcVar2.f));
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        return new hac(str, b2, lguVar2.b());
    }
}
