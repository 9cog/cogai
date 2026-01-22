package defpackage;

import android.os.Handler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* compiled from: PG */
/* renamed from: ow  reason: default package */
/* loaded from: classes.dex */
public final class ow extends a {
    public final Object a;
    public final ExecutorService b;
    public volatile Handler c;

    public ow() {
        super(null, null);
        this.a = new Object();
        this.b = Executors.newFixedThreadPool(4, new ov());
    }
}
