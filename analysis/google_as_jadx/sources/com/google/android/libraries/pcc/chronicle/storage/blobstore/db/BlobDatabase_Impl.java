package com.google.android.libraries.pcc.chronicle.storage.blobstore.db;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class BlobDatabase_Impl extends BlobDatabase {
    private final obx m = new ocf(new jey(this));

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.agp
    public final agc a() {
        return new agc(this, new LinkedHashMap(), new LinkedHashMap(), "blobs", "packages");
    }

    @Override // defpackage.agp
    public final /* synthetic */ agu c() {
        return new jez(this);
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
        linkedHashMap.put(new ogj(jeu.class), odc.a);
        return linkedHashMap;
    }

    @Override // defpackage.agp
    public final Set j() {
        return new LinkedHashSet();
    }

    @Override // com.google.android.libraries.pcc.chronicle.storage.blobstore.db.BlobDatabase
    public final jeu z() {
        return (jeu) this.m.a();
    }
}
