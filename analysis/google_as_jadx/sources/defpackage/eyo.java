package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: eyo  reason: default package */
/* loaded from: classes.dex */
public final class eyo implements ewl {
    public static final eyn a = new eyn();
    public final ewi b;
    private final Instant c;
    private final ews d;

    public eyo(ewi ewiVar, Instant instant) {
        ogo.e(instant, "triggerTime");
        this.b = ewiVar;
        this.c = instant;
        this.d = ews.BLOCKED_APP;
    }

    @Override // defpackage.ewl
    public final ews a() {
        return this.d;
    }

    @Override // defpackage.ewl
    public final Instant b() {
        return this.c;
    }

    @Override // defpackage.ewl
    public final boolean c(String str, int i) {
        ogo.e(str, "packageName");
        if (ogo.i(str, this.b.b) && i == this.b.d) {
            return true;
        }
        return false;
    }

    @Override // defpackage.ewl
    public final byte[] d() {
        mns createBuilder = fgo.a.createBuilder();
        fgl c = this.b.c();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fgo fgoVar = (fgo) createBuilder.b;
        c.getClass();
        fgoVar.c = c;
        fgoVar.b |= 1;
        long epochMilli = this.c.toEpochMilli();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fgo fgoVar2 = (fgo) createBuilder.b;
        fgoVar2.b |= 2;
        fgoVar2.d = epochMilli;
        mnz m = createBuilder.m();
        ogo.d(m, "build(...)");
        return ((fgo) m).toByteArray();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!ogo.i(cls2, cls)) {
            return false;
        }
        ogo.c(obj, "null cannot be cast to non-null type com.google.android.apps.miphone.aiai.echo.dismissedappsmanager.BlockedAppEvent");
        eyo eyoVar = (eyo) obj;
        ewi ewiVar = this.b;
        if (!ogo.i(ewiVar.b, eyoVar.b.b)) {
            return false;
        }
        ewi ewiVar2 = this.b;
        if (ewiVar2.d == eyoVar.b.d && this.d == eyoVar.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((this.b.b.hashCode() * 31) + this.b.d) * 31) + this.d.hashCode();
    }

    public final String toString() {
        return "BlockedAppEvent(echoAppTarget=" + this.b + ", triggerTime=" + this.c + ")";
    }
}
