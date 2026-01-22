package defpackage;

import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.Locale;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cnb  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cnb implements Consumer {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ cnb(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            ((clw) obj).aY((lgy) this.a);
                            return;
                        } else {
                            ((Consumer) obj).accept(this.a);
                            return;
                        }
                    }
                    ((clw) obj).j((Locale) this.a);
                    return;
                }
                Locale locale = (Locale) obj;
                Object obj2 = this.a;
                ((cnh) obj2).c.y(Optional.empty(), dzi.DETECTION_RESET);
                return;
            }
            lph lphVar = cnq.a;
            ((clw) obj).j((Locale) this.a);
            return;
        }
        lph lphVar2 = cnq.a;
        Locale locale2 = (Locale) ((Optional) this.a).get();
        ((dzk) obj).e();
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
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
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
