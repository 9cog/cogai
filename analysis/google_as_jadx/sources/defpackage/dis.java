package defpackage;

import android.content.Context;
import android.widget.PopupWindow;
import android.widget.TextView;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: dis  reason: default package */
/* loaded from: classes.dex */
public abstract class dis {
    public final Context b;
    public final dki c;
    public final dir d;
    public final int e;
    public final int f;
    public final Optional h;
    public long i;
    public ftc j = null;
    public TextView g = null;

    public dis(Context context, dki dkiVar, Optional optional, dir dirVar, int i, int i2) {
        Optional.empty();
        this.i = -1L;
        this.b = context;
        this.c = dkiVar;
        this.h = optional;
        this.d = dirVar;
        this.e = i;
        this.f = i2;
    }

    private final boolean g() {
        return this.h.isPresent();
    }

    public abstract void a();

    public abstract boolean b();

    public abstract boolean c();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void d(boolean z) {
        PopupWindow popupWindow;
        ((lpe) ((lpe) dit.a.c()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner$TooltipControl", "dismissTooltipIfNecessary", 1322, "AbstractCaptionOverlayLifecycleOwner.java")).H("dismissTooltipIfNecessary(), %s, %b", this.d, z);
        if (!e()) {
            if (z) {
                z = true;
            }
            ((lpe) ((lpe) dit.a.c()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner$TooltipControl", "resetTooltipVisibilityTimeout", 1399, "AbstractCaptionOverlayLifecycleOwner.java")).v("resetTooltipVisibilityTimeout(), %s", this.d);
            this.i = -1L;
        }
        ((lpe) ((lpe) dit.a.c()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner$TooltipControl", "dismissTooltipInternal", 1387, "AbstractCaptionOverlayLifecycleOwner.java")).v("dismissTooltipInternal(), %s", this.d);
        ftc ftcVar = this.j;
        if (ftcVar != null && (popupWindow = ((eqi) ftcVar.a).d) != null) {
            popupWindow.dismiss();
        }
        if (c() && (z || System.currentTimeMillis() - this.i > dit.c.toMillis())) {
            ((lpe) ((lpe) dit.a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner$TooltipControl", "dismissTooltipIfNecessary", 1327, "AbstractCaptionOverlayLifecycleOwner.java")).v("dismissTooltipIfNecessary(), %s, call onTooltipFirstShownFinished", this.d);
            a();
        }
        ((lpe) ((lpe) dit.a.c()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner$TooltipControl", "resetTooltipVisibilityTimeout", 1399, "AbstractCaptionOverlayLifecycleOwner.java")).v("resetTooltipVisibilityTimeout(), %s", this.d);
        this.i = -1L;
    }

    public final boolean e() {
        boolean z;
        boolean z2;
        lpe lpeVar = (lpe) ((lpe) dit.a.c()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner$TooltipControl", "isTooltipShowing", 1301, "AbstractCaptionOverlayLifecycleOwner.java");
        if (this.j != null) {
            z = true;
        } else {
            z = false;
        }
        Boolean valueOf = Boolean.valueOf(z);
        ftc ftcVar = this.j;
        if (ftcVar != null && ftcVar.l()) {
            z2 = true;
        } else {
            z2 = false;
        }
        lpeVar.K("isTooltipShowing(), %b, %b, %s", valueOf, Boolean.valueOf(z2), this.d);
        ftc ftcVar2 = this.j;
        if (ftcVar2 != null && ftcVar2.l()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean f() {
        ((lpe) ((lpe) dit.a.c()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner$TooltipControl", "shouldShowTooltip", 1341, "AbstractCaptionOverlayLifecycleOwner.java")).L("shouldShowTooltip(): %s, %b, %b, %b", this.d, Boolean.valueOf(g()), Boolean.valueOf(c()), Boolean.valueOf(b()));
        if (g() && c() && b()) {
            return true;
        }
        return false;
    }
}
