package defpackage;

import android.view.View;
import j$.time.Instant;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: die  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class die implements Consumer {
    private final /* synthetic */ int a;

    public /* synthetic */ die(int i) {
        this.a = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.a != 0) {
            lph lphVar = dit.a;
            ((dis) obj).d(false);
            return;
        }
        dis disVar = (dis) obj;
        lph lphVar2 = dit.a;
        if (disVar.f()) {
            ((lpe) ((lpe) dit.a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner$TooltipControl", "showTooltipIfNecessary", 1309, "AbstractCaptionOverlayLifecycleOwner.java")).v("showTooltipIfNecessary(), %s", disVar.d);
            if (disVar.f()) {
                if (disVar.i == -1) {
                    disVar.i = Instant.now().toEpochMilli();
                    ((View) disVar.h.get()).postDelayed(new dif(disVar, 3), 50L);
                    return;
                }
                ((lpe) ((lpe) dit.a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner$TooltipControl", "showTooltipIfNecessary", 1315, "AbstractCaptionOverlayLifecycleOwner.java")).v("showTooltipsIfNecessary(): already set tsToTriggerTootip, %s", disVar.d);
                return;
            }
            return;
        }
        disVar.d(false);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.a != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
