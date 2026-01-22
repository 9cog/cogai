package android.webkit;

import android.os.Handler;
/* loaded from: classes.dex */
public /* synthetic */ class WebMessagePort {

    /* loaded from: classes.dex */
    public /* synthetic */ class WebMessageCallback {
        static {
            throw new NoClassDefFoundError();
        }
    }

    static {
        throw new NoClassDefFoundError();
    }

    public abstract /* synthetic */ void close();

    public abstract /* synthetic */ void postMessage(WebMessage webMessage);

    public abstract /* synthetic */ void setWebMessageCallback(WebMessageCallback webMessageCallback);

    public abstract /* synthetic */ void setWebMessageCallback(WebMessageCallback webMessageCallback, Handler handler);
}
