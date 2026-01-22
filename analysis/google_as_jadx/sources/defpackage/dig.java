package defpackage;

import j$.util.Optional;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dig  reason: default package */
/* loaded from: classes.dex */
public final class dig {
    final /* synthetic */ djx a;
    final /* synthetic */ float b;
    final /* synthetic */ float c;
    final /* synthetic */ dit d;

    public dig(dit ditVar, djx djxVar, float f, float f2) {
        this.a = djxVar;
        this.b = f;
        this.c = f2;
        this.d = ditVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(int i) {
        int i2;
        dit ditVar = this.d;
        Optional optional = ditVar.r;
        if (optional.isEmpty()) {
            ((lpe) ((lpe) dit.a.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "calculateActualYDelta", 432, "AbstractCaptionOverlayLifecycleOwner.java")).s("calculateActualYDelta(): dtrContext is null.");
            return;
        }
        dio dioVar = (dio) optional.get();
        int i3 = 0;
        int intValue = i - ((Integer) dioVar.a.orElse(0)).intValue();
        int i4 = dioVar.e;
        dioVar.e = i4 + intValue;
        if (intValue > 0) {
            if (!dioVar.a(i4) && !dioVar.c()) {
                if (dioVar.b()) {
                    i2 = dioVar.c;
                    i3 = i2 - i4;
                }
                i3 = intValue;
            }
            if (i3 != 0) {
                int i5 = i4 + i3;
                int r = ditVar.r() - dioVar.d;
                ((lpe) ((lpe) dit.a.c()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "calculateActualYDelta", 459, "AbstractCaptionOverlayLifecycleOwner.java")).x("calculateActualYDelta(): calculatedYDelta:%d, boxHeightChangedDuringDrag:%d.", i5, r);
                dki dkiVar = ditVar.g;
                Integer valueOf = Integer.valueOf(i5 - r);
                if (dkiVar.y()) {
                    ditVar.y.c();
                    ditVar.e.g.i(valueOf);
                    ditVar.y.d();
                }
            }
            dioVar.a = Optional.of(Integer.valueOf(i));
        }
        if (intValue < 0) {
            if (!dioVar.d(i4) && !dioVar.b()) {
                if (dioVar.c()) {
                    i2 = dioVar.b;
                    i3 = i2 - i4;
                }
            }
            if (i3 != 0) {
            }
            dioVar.a = Optional.of(Integer.valueOf(i));
        }
        i3 = intValue;
        if (i3 != 0) {
        }
        dioVar.a = Optional.of(Integer.valueOf(i));
    }
}
