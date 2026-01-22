package defpackage;

import java.util.UUID;
/* compiled from: PG */
/* renamed from: kvx  reason: default package */
/* loaded from: classes.dex */
public final class kvx extends kvk {
    public static final UUID a = UUID.randomUUID();

    private kvx(kvx kvxVar, String str, kwg kwgVar, nvp nvpVar) {
        super(str, kvxVar, kwgVar, nvpVar);
    }

    @Override // defpackage.kwl
    public final kwg i() {
        return kwf.a;
    }

    @Override // defpackage.kwl
    public final kwl l(String str, kwg kwgVar, nvp nvpVar) {
        return new kvx(this, str, kwgVar, nvpVar);
    }

    public kvx(String str, UUID uuid, kwg kwgVar, nvp nvpVar) {
        super(str, uuid, kwgVar, nvpVar);
    }

    @Override // defpackage.kwl
    public final void j() {
    }

    @Override // defpackage.kwl
    public final void k() {
    }
}
