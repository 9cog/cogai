package com.pichillilorenzo.flutter_inappwebview_android.service_worker;

import b2.i;
import b2.t;
import com.pichillilorenzo.flutter_inappwebview_android.Util;
import com.pichillilorenzo.flutter_inappwebview_android.types.BaseCallbackResultImpl;
import com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl;
import com.pichillilorenzo.flutter_inappwebview_android.types.SyncBaseCallbackResultImpl;
import com.pichillilorenzo.flutter_inappwebview_android.types.WebResourceRequestExt;
import com.pichillilorenzo.flutter_inappwebview_android.types.WebResourceResponseExt;
import f7.j;
import f7.k;
import java.util.Map;
/* loaded from: classes.dex */
public class ServiceWorkerChannelDelegate extends ChannelDelegateImpl {
    private ServiceWorkerManager serviceWorkerManager;

    /* loaded from: classes.dex */
    public static class ShouldInterceptRequestCallback extends BaseCallbackResultImpl<WebResourceResponseExt> {
        @Override // com.pichillilorenzo.flutter_inappwebview_android.types.BaseCallbackResultImpl, com.pichillilorenzo.flutter_inappwebview_android.types.ICallbackResult
        public WebResourceResponseExt decodeResult(Object obj) {
            return WebResourceResponseExt.fromMap((Map) obj);
        }
    }

    /* loaded from: classes.dex */
    public static class SyncShouldInterceptRequestCallback extends SyncBaseCallbackResultImpl<WebResourceResponseExt> {
        @Override // com.pichillilorenzo.flutter_inappwebview_android.types.BaseCallbackResultImpl, com.pichillilorenzo.flutter_inappwebview_android.types.ICallbackResult
        public WebResourceResponseExt decodeResult(Object obj) {
            return new ShouldInterceptRequestCallback().decodeResult(obj);
        }
    }

    public ServiceWorkerChannelDelegate(ServiceWorkerManager serviceWorkerManager, k kVar) {
        super(kVar);
        this.serviceWorkerManager = serviceWorkerManager;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, com.pichillilorenzo.flutter_inappwebview_android.types.Disposable
    public void dispose() {
        super.dispose();
        this.serviceWorkerManager = null;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, com.pichillilorenzo.flutter_inappwebview_android.types.IChannelDelegate, f7.k.c
    public void onMethodCall(j jVar, k.d dVar) {
        boolean a10;
        Object valueOf;
        ServiceWorkerManager.init();
        i iVar = ServiceWorkerManager.serviceWorkerController;
        b2.j b10 = iVar != null ? iVar.b() : null;
        String str = jVar.f8863a;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1332730774:
                if (str.equals("getAllowContentAccess")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1165005700:
                if (str.equals("setServiceWorkerClient")) {
                    c10 = 1;
                    break;
                }
                break;
            case -563397233:
                if (str.equals("getCacheMode")) {
                    c10 = 2;
                    break;
                }
                break;
            case 674894835:
                if (str.equals("getAllowFileAccess")) {
                    c10 = 3;
                    break;
                }
                break;
            case 985595395:
                if (str.equals("setCacheMode")) {
                    c10 = 4;
                    break;
                }
                break;
            case 1083898794:
                if (str.equals("setBlockNetworkLoads")) {
                    c10 = 5;
                    break;
                }
                break;
            case 1203480182:
                if (str.equals("setAllowContentAccess")) {
                    c10 = 6;
                    break;
                }
                break;
            case 1594928487:
                if (str.equals("setAllowFileAccess")) {
                    c10 = 7;
                    break;
                }
                break;
            case 1694822198:
                if (str.equals("getBlockNetworkLoads")) {
                    c10 = '\b';
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                if (b10 != null && t.a("SERVICE_WORKER_CONTENT_ACCESS")) {
                    a10 = b10.a();
                    valueOf = Boolean.valueOf(a10);
                    break;
                }
                valueOf = Boolean.FALSE;
                break;
            case 1:
                if (this.serviceWorkerManager != null) {
                    this.serviceWorkerManager.setServiceWorkerClient((Boolean) jVar.a("isNull"));
                    valueOf = Boolean.TRUE;
                    break;
                }
                valueOf = Boolean.FALSE;
                break;
            case 2:
                if (b10 != null && t.a("SERVICE_WORKER_CACHE_MODE")) {
                    valueOf = Integer.valueOf(b10.d());
                    break;
                } else {
                    dVar.success(null);
                    return;
                }
            case 3:
                if (b10 != null && t.a("SERVICE_WORKER_FILE_ACCESS")) {
                    a10 = b10.b();
                    valueOf = Boolean.valueOf(a10);
                    break;
                }
                valueOf = Boolean.FALSE;
                break;
            case 4:
                if (b10 != null && t.a("SERVICE_WORKER_CACHE_MODE")) {
                    b10.h(((Integer) jVar.a("mode")).intValue());
                }
                valueOf = Boolean.TRUE;
                break;
            case 5:
                if (b10 != null && t.a("SERVICE_WORKER_BLOCK_NETWORK_LOADS")) {
                    b10.g(((Boolean) jVar.a("flag")).booleanValue());
                }
                valueOf = Boolean.TRUE;
                break;
            case 6:
                if (b10 != null && t.a("SERVICE_WORKER_CONTENT_ACCESS")) {
                    b10.e(((Boolean) jVar.a("allow")).booleanValue());
                }
                valueOf = Boolean.TRUE;
                break;
            case 7:
                if (b10 != null && t.a("SERVICE_WORKER_FILE_ACCESS")) {
                    b10.f(((Boolean) jVar.a("allow")).booleanValue());
                }
                valueOf = Boolean.TRUE;
                break;
            case '\b':
                if (b10 != null && t.a("SERVICE_WORKER_BLOCK_NETWORK_LOADS")) {
                    a10 = b10.c();
                    valueOf = Boolean.valueOf(a10);
                    break;
                }
                valueOf = Boolean.FALSE;
                break;
            default:
                dVar.notImplemented();
                return;
        }
        dVar.success(valueOf);
    }

    public WebResourceResponseExt shouldInterceptRequest(WebResourceRequestExt webResourceRequestExt) {
        k channel = getChannel();
        if (channel == null) {
            return null;
        }
        return (WebResourceResponseExt) Util.invokeMethodAndWaitResult(channel, "shouldInterceptRequest", webResourceRequestExt.toMap(), new SyncShouldInterceptRequestCallback());
    }

    public void shouldInterceptRequest(WebResourceRequestExt webResourceRequestExt, ShouldInterceptRequestCallback shouldInterceptRequestCallback) {
        k channel = getChannel();
        if (channel == null) {
            return;
        }
        channel.d("shouldInterceptRequest", webResourceRequestExt.toMap(), shouldInterceptRequestCallback);
    }
}
