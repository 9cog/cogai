package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: hmz  reason: default package */
/* loaded from: classes.dex */
public final class hmz {
    public static final Object a = new Object();
    public static volatile hmz b;

    public hmz() {
        new ConcurrentHashMap();
    }

    public static void a(Context context, ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }
}
