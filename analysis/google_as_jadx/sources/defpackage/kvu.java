package defpackage;

import java.util.UUID;
import java.util.WeakHashMap;
/* compiled from: PG */
/* renamed from: kvu  reason: default package */
/* loaded from: classes.dex */
public final class kvu extends kvf implements kvj {
    public static final kvh a = new kvi();
    private final Exception b;

    public kvu(UUID uuid, Exception exc, nvp nvpVar) {
        super("<missing root>", uuid, nvpVar);
        this.b = exc;
    }

    @Override // defpackage.kvj
    public final Exception e() {
        return this.b;
    }

    @Override // defpackage.kvj
    public final kwl f(String str, kwg kwgVar, boolean z, nvp nvpVar) {
        if (z) {
            WeakHashMap weakHashMap = kvr.a;
        }
        return new kvw(str, this, kwgVar, z, nvpVar);
    }

    @Override // defpackage.kwl
    public final kwg g() {
        return kwf.a;
    }

    @Override // defpackage.kwl
    public final kwd h(knj knjVar) {
        return kwd.a(2);
    }

    @Override // defpackage.kwl
    public final kwg i() {
        throw null;
    }

    @Override // defpackage.kwl
    public final kwl l(String str, kwg kwgVar, nvp nvpVar) {
        WeakHashMap weakHashMap = kvr.a;
        return f(str, kwgVar, true, nvpVar);
    }

    @Override // defpackage.kwl
    public final void j() {
    }

    @Override // defpackage.kwl
    public final void k() {
    }
}
