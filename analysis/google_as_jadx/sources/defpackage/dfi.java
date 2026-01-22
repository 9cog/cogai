package defpackage;

import android.content.Context;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: dfi  reason: default package */
/* loaded from: classes.dex */
public final class dfi implements cuc {
    private static final lph a = flc.a;
    private final ddx b;
    private final cji c;
    private final Optional d;
    private final ndp e;

    public dfi(ddx ddxVar, cji cjiVar, ndp ndpVar, Optional optional) {
        this.b = ddxVar;
        this.c = cjiVar;
        this.e = ndpVar;
        this.d = optional;
    }

    @Override // defpackage.cuc
    public final cul a(cuh cuhVar, cub cubVar, Context context, cxl cxlVar) {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionFactoryImpl", "getCallSession", 47, "CallSessionFactoryImpl.java")).s("getCallSession(): Creating a call session instance.");
        lph lphVar = dwy.a;
        return new dfr(cuhVar, this.b, cubVar, cxlVar, dvg.a, context, this.c, this.e, this.d);
    }
}
