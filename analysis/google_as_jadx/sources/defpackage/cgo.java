package defpackage;

import com.google.android.apps.miphone.aiai.captions.chip.CaptionsActivationBoostService;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cgo  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cgo implements Consumer {
    private final /* synthetic */ int a;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.a != 0) {
            int i = CaptionsActivationBoostService.g;
            ((man) obj).cancel(false);
            return;
        }
        int i2 = CaptionsActivationBoostService.g;
        ((man) obj).cancel(false);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.a != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
