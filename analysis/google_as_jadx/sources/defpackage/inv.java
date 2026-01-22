package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
/* compiled from: PG */
/* renamed from: inv  reason: default package */
/* loaded from: classes.dex */
public final class inv implements Parcelable {
    public static final Parcelable.Creator CREATOR = new inu();
    public final inc a;
    public final lgy b;
    private final byte[] c;
    private final lgy d;

    public inv() {
        throw null;
    }

    public static inv b(inq inqVar) {
        ArrayList arrayList = new ArrayList();
        for (String str : inqVar.f()) {
            ina.o(inqVar.b.get());
            inl inlVar = (inl) inqVar.a.get(str);
            if (inlVar != null) {
                inl a = inlVar.a();
                try {
                    arrayList.add(new ins(a.a, a.b.b().getAbsolutePath()));
                    a.close();
                } catch (Throwable th) {
                    try {
                        a.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else {
                throw new IllegalArgumentException("Pack is not in this set: ".concat(String.valueOf(str)));
            }
        }
        return c(inqVar.b(), inqVar.c, arrayList);
    }

    public static inv c(inc incVar, byte[] bArr, List list) {
        lgu lguVar = new lgu();
        HashMap hashMap = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ins insVar = (ins) it.next();
            lguVar.h(insVar.a.i(), insVar);
            String b = insVar.a.n().b("label", null);
            if (b != null && !hashMap.containsKey(b)) {
                hashMap.put(b, insVar);
            }
        }
        return new inv(incVar, bArr, lguVar.b(), lgy.h(hashMap));
    }

    public final ins a(String str) {
        return (ins) this.d.get(str);
    }

    public final lgh d() {
        return this.d.values();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final lhz e() {
        return this.d.keySet();
    }

    public final boolean equals(Object obj) {
        byte[] bArr;
        if (obj == this) {
            return true;
        }
        if (obj instanceof inv) {
            inv invVar = (inv) obj;
            inc incVar = this.a;
            if (incVar != null ? incVar.equals(invVar.a) : invVar.a == null) {
                byte[] bArr2 = this.c;
                if (invVar instanceof inv) {
                    bArr = invVar.c;
                } else {
                    bArr = invVar.c;
                }
                if (Arrays.equals(bArr2, bArr) && hie.L(this.d, invVar.d) && hie.L(this.b, invVar.b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        inc incVar = this.a;
        if (incVar == null) {
            hashCode = 0;
        } else {
            hashCode = incVar.hashCode();
        }
        int hashCode2 = ((hashCode ^ 1000003) * 1000003) ^ Arrays.hashCode(this.c);
        return this.b.hashCode() ^ (((hashCode2 * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String arrays = Arrays.toString(this.c);
        String J = hie.J(this.d);
        String obj = this.b.toString();
        return "ParcelablePackSet{superpackName=" + valueOf + ", syncMetadata=" + arrays + ", nameToPackMap=" + J + ", labelToPackMap=" + obj + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeByteArray(this.c);
        parcel.writeParcelableArray((ins[]) d().toArray(new ins[0]), i);
    }

    public inv(inc incVar, byte[] bArr, lgy lgyVar, lgy lgyVar2) {
        this.a = incVar;
        this.c = bArr;
        this.d = lgyVar;
        if (lgyVar2 == null) {
            throw new NullPointerException("Null labelToPackMap");
        }
        this.b = lgyVar2;
    }
}
