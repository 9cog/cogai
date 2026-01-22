package com.google.android.apps.miphone.aiai.captions.quicksetting;

import android.content.Context;
import android.content.res.Configuration;
import android.provider.Settings;
import android.service.quicksettings.Tile;
import com.google.android.apps.miphone.aiai.captions.quicksetting.CaptionsTileService;
import com.google.android.as.R;
import java.util.Set;
/* compiled from: PG */
/* loaded from: classes.dex */
public class CaptionsTileService extends crb {
    public static final lph a = flc.a;
    public Context b;
    public crk c;
    public cot d;
    public cnt e;
    public cly f;
    private final cos g = new cqy(this);
    private final crj h = new cqz(this);

    private final man g() {
        return lys.h(maf.q(this.f.a()), new lzc() { // from class: cqx
            @Override // defpackage.lzc
            public final man a(Object obj) {
                return CaptionsTileService.this.c.a((Set) obj);
            }
        }, lzj.a);
    }

    public final void a(boolean z) {
        if (z && Settings.canDrawOverlays(this.b) && this.b.checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
            Tile qsTile = getQsTile();
            if (qsTile == null) {
                ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService", "updateTileFromManager", 246, "CaptionsTileService.java")).s("updateTileFromManager(): service has no tile");
                return;
            }
            if (this.d.e()) {
                qsTile.setState(2);
            } else {
                qsTile.setState(1);
            }
            qsTile.updateTile();
            return;
        }
        d();
    }

    public final void d() {
        Tile qsTile = getQsTile();
        if (qsTile == null) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService", "setTileUnavailable", 195, "CaptionsTileService.java")).s("setTileUnavailable(): service has no tile");
            return;
        }
        qsTile.setState(0);
        qsTile.updateTile();
    }

    public final void e() {
        mgb.Q(g(), new cra(this, 0), lzj.a);
    }

    @Override // android.service.quicksettings.TileService
    public final void onClick() {
        super.onClick();
        ((lpe) ((lpe) a.c()).j("com/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService", "onClick", 147, "CaptionsTileService.java")).s("QST::onClick(): User clicked Captions tile");
        mgb.Q(g(), new cra(this, 1), lzj.a);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Tile qsTile = getQsTile();
        if (qsTile == null) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService", "refreshTileLabel", 206, "CaptionsTileService.java")).s("refreshTileLabel(): service has no tile");
            return;
        }
        qsTile.setLabel(getString(R.string.captions_live_caption_name));
        qsTile.updateTile();
    }

    @Override // android.service.quicksettings.TileService
    public final void onStartListening() {
        super.onStartListening();
        e();
        this.d.a(this.g);
        this.c.f(this.h);
    }

    @Override // android.service.quicksettings.TileService
    public final void onStopListening() {
        super.onStopListening();
        this.d.c(this.g);
        this.c.h(this.h);
    }

    @Override // android.service.quicksettings.TileService
    public final void onTileAdded() {
        super.onTileAdded();
        e();
    }
}
