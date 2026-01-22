package y2;

import android.os.RemoteException;
import android.util.Log;
import b3.p1;
import b3.q0;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
/* loaded from: classes.dex */
abstract class r extends p1 {

    /* renamed from: f  reason: collision with root package name */
    private final int f16463f;

    /* JADX INFO: Access modifiers changed from: protected */
    public r(byte[] bArr) {
        b3.r.a(bArr.length == 25);
        this.f16463f = Arrays.hashCode(bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static byte[] j(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // b3.q0
    public final int a() {
        return this.f16463f;
    }

    @Override // b3.q0
    public final k3.a c() {
        return k3.b.G1(l());
    }

    public final boolean equals(Object obj) {
        k3.a c10;
        if (obj != null && (obj instanceof q0)) {
            try {
                q0 q0Var = (q0) obj;
                if (q0Var.a() == this.f16463f && (c10 = q0Var.c()) != null) {
                    return Arrays.equals(l(), (byte[]) k3.b.l(c10));
                }
                return false;
            } catch (RemoteException e10) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f16463f;
    }

    abstract byte[] l();
}
