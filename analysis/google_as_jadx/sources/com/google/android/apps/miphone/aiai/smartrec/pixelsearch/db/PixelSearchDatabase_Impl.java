package com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class PixelSearchDatabase_Impl extends PixelSearchDatabase {
    private volatile ggp m;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.agp
    public final agc a() {
        return new agc(this, new HashMap(0), new HashMap(0), "screenshot", "appaction", "app_info", "device_content", "entity_info", "chrome_tab", "navigationalsite", "settings", "pixel_tip", "play_app", "appterm", "pack_indexing_status", "q2d", "media");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.agp
    public final /* synthetic */ agu c() {
        return new ghx(this);
    }

    @Override // defpackage.agp
    protected final Map i() {
        HashMap hashMap = new HashMap();
        hashMap.put(gib.class, Collections.emptyList());
        hashMap.put(ggm.class, Collections.emptyList());
        hashMap.put(ggp.class, Collections.emptyList());
        hashMap.put(ggz.class, Collections.emptyList());
        hashMap.put(gha.class, Collections.emptyList());
        hashMap.put(ggu.class, Collections.emptyList());
        hashMap.put(ghc.class, Collections.emptyList());
        hashMap.put(gic.class, Collections.emptyList());
        hashMap.put(ghy.class, Collections.emptyList());
        hashMap.put(ghz.class, Collections.emptyList());
        hashMap.put(ggt.class, Collections.emptyList());
        hashMap.put(ghd.class, Collections.emptyList());
        hashMap.put(gia.class, Collections.emptyList());
        hashMap.put(ghb.class, Collections.emptyList());
        return hashMap;
    }

    @Override // defpackage.agp
    public final Set k() {
        return new HashSet();
    }

    @Override // defpackage.agp
    public final List w() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gho());
        arrayList.add(new ghp());
        arrayList.add(new ghq());
        arrayList.add(new ghr());
        arrayList.add(new ghs());
        arrayList.add(new ght());
        arrayList.add(new ghu());
        arrayList.add(new ghv());
        arrayList.add(new ghw());
        return arrayList;
    }

    @Override // com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.PixelSearchDatabase
    public final ggp z() {
        ggp ggpVar;
        if (this.m != null) {
            return this.m;
        }
        synchronized (this) {
            if (this.m == null) {
                this.m = new ggp(this);
            }
            ggpVar = this.m;
        }
        return ggpVar;
    }
}
