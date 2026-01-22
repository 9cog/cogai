package defpackage;

import com.google.android.apps.miphone.aiai.echo.scheduler.EchoJobService;
/* compiled from: PG */
/* renamed from: fhc  reason: default package */
/* loaded from: classes.dex */
public final class fhc extends oex {
    public Object a;
    public /* synthetic */ Object b;
    final /* synthetic */ EchoJobService c;
    public int d;
    public EchoJobService e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fhc(EchoJobService echoJobService, oei oeiVar) {
        super(oeiVar);
        this.c = echoJobService;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.g(this);
    }
}
