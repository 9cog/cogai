package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: iow  reason: default package */
/* loaded from: classes.dex */
public final class iow {
    public final lgq a;
    public final byte[] b;
    private final String c;

    public iow() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof iow) {
            iow iowVar = (iow) obj;
            if (this.c.equals(iowVar.c) && hie.T(this.a, iowVar.a)) {
                boolean z = iowVar instanceof iow;
                if (Arrays.equals(this.b, iowVar.b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) ^ ((((this.c.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode()) * 1000003);
    }

    public final String toString() {
        byte[] bArr = this.b;
        String obj = this.a.toString();
        String arrays = Arrays.toString(bArr);
        return "SelectedPacks{superpackName=" + this.c + ", names=" + obj + ", syncMetadata=" + arrays + "}";
    }

    public iow(String str, lgq lgqVar, byte[] bArr) {
        if (str == null) {
            throw new NullPointerException("Null superpackName");
        }
        this.c = str;
        if (lgqVar != null) {
            this.a = lgqVar;
            this.b = bArr;
            return;
        }
        throw new NullPointerException("Null names");
    }
}
