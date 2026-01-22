package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import java.net.SocketAddress;
/* compiled from: PG */
/* renamed from: nko  reason: default package */
/* loaded from: classes.dex */
public final class nko extends SocketAddress {
    private static final long serialVersionUID = 0;
    public final Intent a;
    private final UserHandle b;

    protected nko(Intent intent) {
        boolean z = true;
        if (intent.getComponent() == null && intent.getPackage() == null) {
            z = false;
        }
        hgz.ab(z, "'bindIntent' must be explicit. Specify either a package or ComponentName.");
        this.a = intent;
        this.b = null;
    }

    public static nko a(ComponentName componentName) {
        return new nko(new Intent("grpc.io.action.BIND").setComponent(componentName));
    }

    public static nko b(Context context) {
        return c(context, context.getClass());
    }

    public static nko c(Context context, Class cls) {
        return a(new ComponentName(context, cls));
    }

    public final String d() {
        if (this.a.getPackage() != null) {
            return this.a.getPackage();
        }
        return this.a.getComponent().getPackageName();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nko) {
            nko nkoVar = (nko) obj;
            if (this.a.filterEquals(nkoVar.a)) {
                UserHandle userHandle = nkoVar.b;
                if (a.m(null, null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Intent intent = this.a;
        if (intent.getPackage() != null) {
            intent = intent.cloneFilter().setPackage(null);
        }
        return intent.filterHashCode();
    }

    public final String toString() {
        return "AndroidComponentAddress[" + this.a + "]";
    }
}
