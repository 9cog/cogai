package defpackage;

import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.WindowExtensionsProvider;
/* compiled from: PG */
/* renamed from: ame  reason: default package */
/* loaded from: classes.dex */
public final class ame {
    public static final /* synthetic */ int a = 0;

    static {
        int i = ogx.a;
        new ogj(ame.class).c();
    }

    private ame() {
    }

    public static final int a() {
        WindowExtensions windowExtensions;
        int vendorApiLevel;
        try {
            windowExtensions = WindowExtensionsProvider.getWindowExtensions();
            vendorApiLevel = windowExtensions.getVendorApiLevel();
            return vendorApiLevel;
        } catch (NoClassDefFoundError unused) {
            if (amb.a != ami.b) {
            }
            return 0;
        } catch (UnsupportedOperationException unused2) {
            return amb.a != ami.b ? 0 : 0;
        }
    }
}
