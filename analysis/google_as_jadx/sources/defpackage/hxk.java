package defpackage;
/* compiled from: PG */
/* renamed from: hxk  reason: default package */
/* loaded from: classes.dex */
public final class hxk {
    public byte a;
    private String b;
    private kzi c;
    private kzi d;

    public hxk() {
        throw null;
    }

    public final hxl a() {
        String str;
        if (this.a == 1 && (str = this.b) != null) {
            return new hxl(str, this.c, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.b == null) {
            sb.append(" groupName");
        }
        if (this.a == 0) {
            sb.append(" pendingOnly");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(String str) {
        if (str != null) {
            this.b = str;
            return;
        }
        throw new NullPointerException("Null groupName");
    }

    public hxk(byte[] bArr) {
        kyi kyiVar = kyi.a;
        this.c = kyiVar;
        this.d = kyiVar;
    }
}
