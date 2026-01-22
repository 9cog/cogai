package defpackage;

import java.util.UUID;
import java.util.WeakHashMap;
/* compiled from: PG */
/* renamed from: kvw  reason: default package */
/* loaded from: classes.dex */
public final class kvw extends kvk implements kvj {
    private final Exception a;
    private final boolean b;

    public kvw(String str, kvj kvjVar, kwg kwgVar, boolean z, nvp nvpVar) {
        super("<missing root>:".concat(str), kvjVar, kwg.d(kwgVar, kwf.b), nvpVar);
        this.a = kvjVar.e();
        this.b = z;
    }

    @Override // defpackage.kvj
    public final Exception e() {
        return this.a;
    }

    @Override // defpackage.kvj
    public final kwl f(String str, kwg kwgVar, boolean z, nvp nvpVar) {
        boolean z2;
        if (z && !this.b) {
            WeakHashMap weakHashMap = kvr.a;
        }
        if ((z && !this.b) || this.b) {
            z2 = true;
        } else {
            z2 = false;
        }
        return new kvw(str, this, kwgVar, z2, nvpVar);
    }

    @Override // defpackage.kvk, defpackage.kwl
    public final kwd h(knj knjVar) {
        kwd h = super.h(knjVar);
        if (h.a == 3) {
            return kwd.a(2);
        }
        return h;
    }

    @Override // defpackage.kwl
    public final kwg i() {
        return kwf.a;
    }

    @Override // defpackage.kwl
    public final kwl l(String str, kwg kwgVar, nvp nvpVar) {
        return f(str, kwgVar, true, nvpVar);
    }

    public kvw(UUID uuid, String str, kwg kwgVar, Exception exc, nvp nvpVar) {
        super("<missing root>:".concat(str), uuid, kwg.d(kwgVar, kwf.b), nvpVar);
        this.a = exc;
        this.b = false;
    }

    @Override // defpackage.kwl
    public final void j() {
    }

    @Override // defpackage.kwl
    public final void k() {
    }
}
