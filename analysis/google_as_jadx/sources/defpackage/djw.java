package defpackage;

import android.content.Context;
import com.google.android.as.R;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: djw  reason: default package */
/* loaded from: classes.dex */
public final class djw implements djv {
    public static final lph a = flc.a;
    public final Optional b;
    public final Optional c;
    public final Optional d;
    public final cji e;
    public final cnt f;
    public final cpc g;
    public final kbj h;
    public final ndp i;

    public djw(Optional optional, Optional optional2, ndp ndpVar, kbj kbjVar, Optional optional3, cji cjiVar, cnt cntVar, cpc cpcVar) {
        this.b = optional;
        this.i = ndpVar;
        this.h = kbjVar;
        this.d = optional3;
        this.c = optional2;
        this.e = cjiVar;
        this.f = cntVar;
        this.g = cpcVar;
    }

    public static final nzn c(Context context) {
        return new nzn(context.getResources().getIntArray(R.array.captions_call_box_line_options));
    }

    @Override // defpackage.djv
    public final div a(diu diuVar) {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallUserInterfaceBridgingFactoryImpl", "createConfirmationDialogVisibilityManager", 120, "CallUserInterfaceBridgingFactoryImpl.java")).s("createConfirmationDialogVisibilityManager(): Creating a ConfirmationDialogVisibilityManager instance.");
        return new dlp(diuVar);
    }

    @Override // defpackage.djv
    public final div b(diu diuVar) {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallUserInterfaceBridgingFactoryImpl", "createVisibilityManager", 112, "CallUserInterfaceBridgingFactoryImpl.java")).s("createVisibilityManager(): Creating a CallCaptionsVisibilityManager instance.");
        return new djq(diuVar);
    }
}
