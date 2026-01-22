package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: lkr  reason: default package */
/* loaded from: classes.dex */
final class lkr implements kza {
    final /* synthetic */ pac a;

    public lkr(pac pacVar) {
        this.a = pacVar;
    }

    @Override // defpackage.kza
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        pac pacVar = this.a;
        hgz.at(pacVar);
        hgz.at(entry);
        return new lkq(entry, pacVar);
    }
}
