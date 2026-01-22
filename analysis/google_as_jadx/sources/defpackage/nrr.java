package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: nrr  reason: default package */
/* loaded from: classes.dex */
final class nrr extends nhf {
    private final Map a;

    public nrr(Map map) {
        this.a = map;
    }

    @Override // defpackage.nhf
    public final par a(String str) {
        return (par) this.a.get(str);
    }
}
