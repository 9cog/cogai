package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: hmi  reason: default package */
/* loaded from: classes.dex */
public abstract class hmi extends bjp implements hmj {
    private int a;

    /* JADX INFO: Access modifiers changed from: protected */
    public hmi(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData");
        grx.i(bArr.length == 25);
        this.a = Arrays.hashCode(bArr);
    }

    public static byte[] d(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    @Override // defpackage.hmj
    public final int c() {
        return this.a;
    }

    @Override // defpackage.hmj
    public final bjp e() {
        return new hnf(w());
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof hmj)) {
            try {
                hmj hmjVar = (hmj) obj;
                if (hmjVar.c() != this.a) {
                    return false;
                }
                return Arrays.equals(w(), (byte[]) ((hnf) hmjVar.e()).a);
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }

    public abstract byte[] w();

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            int i2 = this.a;
            parcel2.writeNoException();
            parcel2.writeInt(i2);
        } else {
            bjp e = e();
            parcel2.writeNoException();
            bjq.e(parcel2, e);
        }
        return true;
    }

    public hmi() {
        super("com.google.android.gms.common.internal.ICertData");
    }
}
