package defpackage;

import android.os.IBinder;
import androidx.window.extensions.embedding.SplitInfo;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: aog  reason: default package */
/* loaded from: classes.dex */
public final class aog {
    private final amk a;
    private final amk b;
    private final aof c;
    private final IBinder d;
    private final SplitInfo.Token e;

    public aog(amk amkVar, amk amkVar2, aof aofVar, IBinder iBinder, SplitInfo.Token token) {
        this.a = amkVar;
        this.b = amkVar2;
        this.c = aofVar;
        this.d = iBinder;
        this.e = token;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aog)) {
            return false;
        }
        aog aogVar = (aog) obj;
        if (ogo.i(this.a, aogVar.a) && ogo.i(this.b, aogVar.b) && ogo.i(this.c, aogVar.c) && ogo.i(this.e, aogVar.e) && ogo.i(this.d, aogVar.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
        SplitInfo.Token token = this.e;
        int i2 = 0;
        if (token != null) {
            i = token.hashCode();
        } else {
            i = 0;
        }
        int i3 = ((hashCode * 31) + i) * 31;
        IBinder iBinder = this.d;
        if (iBinder != null) {
            i2 = iBinder.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SplitInfo:{");
        sb.append("primaryActivityStack=" + this.a + ", ");
        sb.append("secondaryActivityStack=" + this.b + ", ");
        sb.append("splitAttributes=" + this.c + ", ");
        if (this.e != null) {
            SplitInfo.Token token = this.e;
            Objects.toString(token);
            sb.append("token=".concat(String.valueOf(token)));
        }
        if (this.d != null) {
            IBinder iBinder = this.d;
            Objects.toString(iBinder);
            sb.append("binder=".concat(String.valueOf(iBinder)));
        }
        sb.append("}");
        return sb.toString();
    }

    public aog(amk amkVar, amk amkVar2, aof aofVar) {
        this(amkVar, amkVar2, aofVar, null, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public aog(amk amkVar, amk amkVar2, aof aofVar, IBinder iBinder) {
        this(amkVar, amkVar2, aofVar, iBinder, null);
        ogo.e(iBinder, "binder");
        aly alyVar = new aly();
        ohj ohjVar = new ohj(3, 4);
        int i = ohjVar.a;
        int i2 = ohjVar.b;
        int i3 = alyVar.a;
        if (i > i3 || i3 > i2) {
            throw new UnsupportedOperationException("This API requires extension version " + ohjVar + ", but the device is on " + alyVar.a);
        }
    }
}
