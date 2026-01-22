package com.google.android.apps.miphone.aiai.actions.data;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class ActionInvocationDatabase_Impl extends ActionInvocationDatabase {
    private final obx m = new ocf(new bli(this, 0));
    private final obx n = new ocf(new bli(this, 1));

    @Override // com.google.android.apps.miphone.aiai.actions.data.ActionInvocationDatabase
    public final bll A() {
        return (bll) this.m.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.agp
    public final agc a() {
        return new agc(this, new LinkedHashMap(), new LinkedHashMap(), "action_invocations", "action_invocation_meta");
    }

    @Override // defpackage.agp
    public final /* synthetic */ agu c() {
        return new blj(this);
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
        linkedHashMap.put(new ogj(bll.class), odc.a);
        linkedHashMap.put(new ogj(blb.class), odc.a);
        return linkedHashMap;
    }

    @Override // defpackage.agp
    public final Set j() {
        return new LinkedHashSet();
    }

    @Override // com.google.android.apps.miphone.aiai.actions.data.ActionInvocationDatabase
    public final blb z() {
        return (blb) this.n.a();
    }
}
