package com.google.android.apps.miphone.aiai.echo.persistence;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class EchoDatabase_Impl extends EchoDatabase {
    private final obx m = new ocf(new fch(this));

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.agp
    public final agc a() {
        return new agc(this, new LinkedHashMap(), new LinkedHashMap(), "echo_events");
    }

    @Override // defpackage.agp
    public final /* synthetic */ agu c() {
        return new fci(this);
    }

    @Override // defpackage.agp
    public final List g(Map map) {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.agp
    public final Map h() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = ogx.a;
        linkedHashMap.put(new ogj(fck.class), odc.a);
        return linkedHashMap;
    }

    @Override // defpackage.agp
    public final Set j() {
        return new LinkedHashSet();
    }

    @Override // com.google.android.apps.miphone.aiai.echo.persistence.EchoDatabase
    public final fck z() {
        return (fck) this.m.a();
    }
}
