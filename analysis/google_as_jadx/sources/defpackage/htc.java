package defpackage;
/* compiled from: PG */
/* renamed from: htc  reason: default package */
/* loaded from: classes.dex */
public final class htc {
    public htb a;
    public hsz b;
    private int c;
    private byte d;

    public final htd a() {
        htb htbVar;
        hsz hszVar;
        if (this.d == 1 && (htbVar = this.a) != null && (hszVar = this.b) != null) {
            return new htd(htbVar, hszVar, this.c);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" margin");
        }
        if (this.b == null) {
            sb.append(" calibration");
        }
        if (this.d == 0) {
            sb.append(" maxYawAllowedDegrees");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(int i) {
        this.c = i;
        this.d = (byte) 1;
    }
}
