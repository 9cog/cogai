package defpackage;

import android.os.Bundle;
import android.os.IBinder;
/* compiled from: PG */
/* renamed from: bqp  reason: default package */
/* loaded from: classes.dex */
public final class bqp {
    public final String a;
    public final bqh b;
    public final Bundle c;
    public final long d;
    public final IBinder e;

    public bqp() {
        throw null;
    }

    public static bqo a() {
        bqo bqoVar = new bqo();
        bqoVar.c(bqh.b);
        bqoVar.b(-1L);
        return bqoVar;
    }

    public final boolean equals(Object obj) {
        Bundle bundle;
        IBinder iBinder;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bqp) {
            bqp bqpVar = (bqp) obj;
            String str = this.a;
            if (str != null ? str.equals(bqpVar.a) : bqpVar.a == null) {
                if (this.b.equals(bqpVar.b) && ((bundle = this.c) != null ? bundle.equals(bqpVar.c) : bqpVar.c == null) && this.d == bqpVar.d && ((iBinder = this.e) != null ? iBinder.equals(bqpVar.e) : bqpVar.e == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        String str = this.a;
        int i = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int hashCode3 = ((hashCode ^ 1000003) * 1000003) ^ this.b.hashCode();
        Bundle bundle = this.c;
        if (bundle == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = bundle.hashCode();
        }
        long j = this.d;
        int i2 = ((((hashCode3 * 1000003) ^ hashCode2) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        IBinder iBinder = this.e;
        if (iBinder != null) {
            i = iBinder.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        IBinder iBinder = this.e;
        Bundle bundle = this.c;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(bundle);
        String valueOf3 = String.valueOf(iBinder);
        return "ContextPropertySet{locusId=" + this.a + ", activityId=" + valueOf + ", extras=" + valueOf2 + ", lastUpdateTimestampMillis=" + this.d + ", windowToken=" + valueOf3 + "}";
    }

    public bqp(String str, bqh bqhVar, Bundle bundle, long j, IBinder iBinder) {
        this.a = str;
        this.b = bqhVar;
        this.c = bundle;
        this.d = j;
        this.e = iBinder;
    }
}
