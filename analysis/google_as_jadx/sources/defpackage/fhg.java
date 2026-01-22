package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: fhg  reason: default package */
/* loaded from: classes.dex */
public final class fhg implements gcd {
    private final gcb a;

    public fhg(fhi fhiVar) {
        this.a = fhiVar;
    }

    @Override // defpackage.gcd
    public final int a() {
        return 2;
    }

    @Override // defpackage.gcd
    public final gdc b() {
        return gdc.SCREENSHOT_NOTIFICATION;
    }

    @Override // defpackage.gcd
    public final /* synthetic */ String c() {
        String name = gdc.SCREENSHOT_NOTIFICATION.name();
        String simpleName = getClass().getSimpleName();
        return name + "_" + simpleName;
    }

    @Override // defpackage.gcd
    public final List d() {
        return lgq.n(gdb.SCREEN_CONTENT, gdb.BITMAP);
    }

    @Override // defpackage.gcd
    public final List e() {
        return lgq.m(this.a);
    }

    @Override // defpackage.gcd
    public final /* synthetic */ void f() {
    }
}
