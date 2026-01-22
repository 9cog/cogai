package com.google.android.apps.miphone.aiai.actions.data.federated;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class ActionDatabase_Impl extends ActionDatabase {
    private volatile blq m;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.agp
    public final agc a() {
        return new agc(this, new HashMap(0), new HashMap(0), "actions");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.agp
    public final /* synthetic */ agu c() {
        return new blw(this);
    }

    @Override // defpackage.agp
    protected final Map i() {
        HashMap hashMap = new HashMap();
        hashMap.put(blq.class, Collections.emptyList());
        return hashMap;
    }

    @Override // defpackage.agp
    public final Set k() {
        return new HashSet();
    }

    @Override // defpackage.agp
    public final List w() {
        return new ArrayList();
    }

    @Override // com.google.android.apps.miphone.aiai.actions.data.federated.ActionDatabase
    public final blq z() {
        blq blqVar;
        if (this.m != null) {
            return this.m;
        }
        synchronized (this) {
            if (this.m == null) {
                this.m = new blt(this);
            }
            blqVar = this.m;
        }
        return blqVar;
    }
}
