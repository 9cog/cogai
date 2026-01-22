package com.pichillilorenzo.flutter_inappwebview_android.pull_to_refresh;

import android.graphics.Color;
import com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl;
import f7.j;
import f7.k;
import java.util.HashMap;
/* loaded from: classes.dex */
public class PullToRefreshChannelDelegate extends ChannelDelegateImpl {
    private PullToRefreshLayout pullToRefreshView;

    public PullToRefreshChannelDelegate(PullToRefreshLayout pullToRefreshLayout, k kVar) {
        super(kVar);
        this.pullToRefreshView = pullToRefreshLayout;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, com.pichillilorenzo.flutter_inappwebview_android.types.Disposable
    public void dispose() {
        super.dispose();
        this.pullToRefreshView = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, com.pichillilorenzo.flutter_inappwebview_android.types.IChannelDelegate, f7.k.c
    public void onMethodCall(j jVar, k.d dVar) {
        char c10;
        int i10;
        String str = jVar.f8863a;
        str.hashCode();
        boolean z9 = true;
        switch (str.hashCode()) {
            case -1790841290:
                if (str.equals("setSlingshotDistance")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case 154556713:
                if (str.equals("setRefreshing")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            case 1235582893:
                if (str.equals("getDefaultSlingshotDistance")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            case 1364071551:
                if (str.equals("setEnabled")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case 1389555745:
                if (str.equals("setColor")) {
                    c10 = 4;
                    break;
                }
                c10 = 65535;
                break;
            case 1743806995:
                if (str.equals("setBackgroundColor")) {
                    c10 = 5;
                    break;
                }
                c10 = 65535;
                break;
            case 1807783361:
                if (str.equals("setDistanceToTriggerSync")) {
                    c10 = 6;
                    break;
                }
                c10 = 65535;
                break;
            case 1849446385:
                if (str.equals("isRefreshing")) {
                    c10 = 7;
                    break;
                }
                c10 = 65535;
                break;
            case 1984958339:
                if (str.equals("setSize")) {
                    c10 = '\b';
                    break;
                }
                c10 = 65535;
                break;
            case 2105594551:
                if (str.equals("isEnabled")) {
                    c10 = '\t';
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        switch (c10) {
            case 0:
                if (this.pullToRefreshView != null) {
                    this.pullToRefreshView.setSlingshotDistance(((Integer) jVar.a("slingshotDistance")).intValue());
                    i10 = Boolean.TRUE;
                    break;
                }
                i10 = Boolean.FALSE;
                break;
            case 1:
                if (this.pullToRefreshView != null) {
                    this.pullToRefreshView.setRefreshing(((Boolean) jVar.a("refreshing")).booleanValue());
                    i10 = Boolean.TRUE;
                    break;
                }
                i10 = Boolean.FALSE;
                break;
            case 2:
                i10 = -1;
                break;
            case 3:
                if (this.pullToRefreshView != null) {
                    Boolean bool = (Boolean) jVar.a("enabled");
                    PullToRefreshLayout pullToRefreshLayout = this.pullToRefreshView;
                    pullToRefreshLayout.settings.enabled = bool;
                    pullToRefreshLayout.setEnabled(bool.booleanValue());
                    i10 = Boolean.TRUE;
                    break;
                }
                i10 = Boolean.FALSE;
                break;
            case 4:
                if (this.pullToRefreshView != null) {
                    this.pullToRefreshView.setColorSchemeColors(Color.parseColor((String) jVar.a("color")));
                    i10 = Boolean.TRUE;
                    break;
                }
                i10 = Boolean.FALSE;
                break;
            case 5:
                if (this.pullToRefreshView != null) {
                    this.pullToRefreshView.setProgressBackgroundColorSchemeColor(Color.parseColor((String) jVar.a("color")));
                    i10 = Boolean.TRUE;
                    break;
                }
                i10 = Boolean.FALSE;
                break;
            case 6:
                if (this.pullToRefreshView != null) {
                    this.pullToRefreshView.setDistanceToTriggerSync(((Integer) jVar.a("distanceToTriggerSync")).intValue());
                    i10 = Boolean.TRUE;
                    break;
                }
                i10 = Boolean.FALSE;
                break;
            case 7:
                PullToRefreshLayout pullToRefreshLayout2 = this.pullToRefreshView;
                i10 = Boolean.valueOf((pullToRefreshLayout2 == null || !pullToRefreshLayout2.isRefreshing()) ? false : false);
                break;
            case '\b':
                if (this.pullToRefreshView != null) {
                    this.pullToRefreshView.setSize(((Integer) jVar.a("size")).intValue());
                    i10 = Boolean.TRUE;
                    break;
                }
                i10 = Boolean.FALSE;
                break;
            case '\t':
                PullToRefreshLayout pullToRefreshLayout3 = this.pullToRefreshView;
                if (pullToRefreshLayout3 != null) {
                    i10 = Boolean.valueOf(pullToRefreshLayout3.isEnabled());
                    break;
                }
                i10 = Boolean.FALSE;
                break;
            default:
                dVar.notImplemented();
                return;
        }
        dVar.success(i10);
    }

    public void onRefresh() {
        k channel = getChannel();
        if (channel == null) {
            return;
        }
        channel.c("onRefresh", new HashMap());
    }
}
