package com.google.android.apps.miphone.aiai.echo.cell.room.helpers;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class CellDatabase_Impl extends CellDatabase {
    private final obx s = new ocf(new evv(this, 3));
    private final obx t = new ocf(new evv(this, 5));
    private final obx u = new ocf(new evv(this, 4));
    private final obx v = new ocf(new evv(this, 1));
    private final obx w = new ocf(new evv(this, 0));
    private final obx x = new ocf(new evv(this, 2));

    @Override // com.google.android.apps.miphone.aiai.echo.cell.room.helpers.CellDatabase
    public final etn A() {
        return (etn) this.w.a();
    }

    @Override // com.google.android.apps.miphone.aiai.echo.cell.room.helpers.CellDatabase
    public final etu B() {
        return (etu) this.x.a();
    }

    @Override // com.google.android.apps.miphone.aiai.echo.cell.room.helpers.CellDatabase
    public final euc C() {
        return (euc) this.s.a();
    }

    @Override // com.google.android.apps.miphone.aiai.echo.cell.room.helpers.CellDatabase
    public final eum D() {
        return (eum) this.u.a();
    }

    @Override // com.google.android.apps.miphone.aiai.echo.cell.room.helpers.CellDatabase
    public final euw E() {
        return (euw) this.t.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.agp
    public final agc a() {
        return new agc(this, new LinkedHashMap(), new LinkedHashMap(), "echo_app_target", "conversation_id_entity", "shortcut_metadata", "echo_app_target_event", "echo_blocked_app_event", "echo_notification_event", "echo_priority_suggestion_event", "echo_priority_suggestion_opt_out_event", "echo_screenshot_event", "echo_search_event", "echo_sharesheet_event", "echo_smartspace_event", "pnb_aggregation_event", "fa_score_p_corpus", "fa_score_p_query", "echo_in_app_interaction_event", "zero_state_blocked_target", "chat_message_event");
    }

    @Override // defpackage.agp
    public final /* synthetic */ agu c() {
        return new evw(this);
    }

    @Override // defpackage.agp
    public final List g(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new evt());
        arrayList.add(new evu());
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.agp
    public final Map h() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = ogx.a;
        linkedHashMap.put(new ogj(etd.class), odc.a);
        linkedHashMap.put(new ogj(etc.class), odc.a);
        linkedHashMap.put(new ogj(eve.class), odc.a);
        linkedHashMap.put(new ogj(esz.class), odc.a);
        linkedHashMap.put(new ogj(eta.class), odc.a);
        linkedHashMap.put(new ogj(euc.class), odc.a);
        linkedHashMap.put(new ogj(eus.class), odc.a);
        linkedHashMap.put(new ogj(eut.class), odc.a);
        linkedHashMap.put(new ogj(euu.class), odc.a);
        linkedHashMap.put(new ogj(euw.class), odc.a);
        linkedHashMap.put(new ogj(evd.class), odc.a);
        linkedHashMap.put(new ogj(evg.class), odc.a);
        linkedHashMap.put(new ogj(eum.class), odc.a);
        linkedHashMap.put(new ogj(etg.class), odc.a);
        linkedHashMap.put(new ogj(etn.class), odc.a);
        linkedHashMap.put(new ogj(etu.class), odc.a);
        linkedHashMap.put(new ogj(evc.class), odc.a);
        linkedHashMap.put(new ogj(etb.class), odc.a);
        return linkedHashMap;
    }

    @Override // defpackage.agp
    public final Set j() {
        return new LinkedHashSet();
    }

    @Override // com.google.android.apps.miphone.aiai.echo.cell.room.helpers.CellDatabase
    public final etg z() {
        return (etg) this.v.a();
    }
}
