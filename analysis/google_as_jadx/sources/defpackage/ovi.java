package defpackage;

import java.io.EOFException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: ovi  reason: default package */
/* loaded from: classes.dex */
final class ovi extends ovg {
    final /* synthetic */ ovm c;
    private final otj d;
    private long e;
    private boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ovi(ovm ovmVar, otj otjVar) {
        super(ovmVar);
        this.c = ovmVar;
        this.d = otjVar;
        this.e = -1L;
        this.f = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
        if (r5 == 0) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006e, code lost:
        r1 = java.lang.Integer.toString(r3, 16);
        defpackage.ogo.d(r1, "toString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0086, code lost:
        throw new java.lang.NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(java.lang.String.valueOf(r1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x013e, code lost:
        r1.b -= r3;
        r22.e = r5;
        r1 = defpackage.ogy.p(r22.c.c.n()).toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x015c, code lost:
        if (r22.e < 0) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0162, code lost:
        if (r1.length() <= 0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x016a, code lost:
        if (defpackage.ogy.Q(r1, ";") == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0172, code lost:
        if (r22.e != 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0174, code lost:
        r22.f = false;
        r1 = r22.c;
        r1.g = r1.f.b();
        r1 = r22.c.a;
        defpackage.ogo.b(r1);
        r2 = r22.d;
        r3 = r22.c.g;
        defpackage.ogo.b(r3);
        defpackage.ova.a(r1.i, r2, r3);
        c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x019b, code lost:
        if (r22.f == false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01c9, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ec, code lost:
        throw new java.net.ProtocolException("expected chunk size and optional extensions but was \"" + r22.e + r1 + "\"");
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cc A[Catch: NumberFormatException -> 0x01f3, LOOP:2: B:36:0x00a2->B:52:0x00cc, LOOP_END, TryCatch #0 {NumberFormatException -> 0x01f3, blocks: (B:15:0x0027, B:16:0x0034, B:19:0x004e, B:30:0x006e, B:31:0x0086, B:32:0x0087, B:35:0x0097, B:37:0x00a4, B:40:0x00aa, B:50:0x00c2, B:52:0x00cc, B:53:0x00db, B:54:0x00f5, B:44:0x00b3, B:49:0x00be, B:58:0x00fa, B:59:0x011e, B:61:0x0121, B:64:0x012f, B:68:0x013e, B:70:0x015e, B:72:0x0164, B:87:0x01cc, B:88:0x01ec, B:62:0x012b, B:89:0x01ed, B:90:0x01f2), top: B:96:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0121 A[Catch: NumberFormatException -> 0x01f3, TryCatch #0 {NumberFormatException -> 0x01f3, blocks: (B:15:0x0027, B:16:0x0034, B:19:0x004e, B:30:0x006e, B:31:0x0086, B:32:0x0087, B:35:0x0097, B:37:0x00a4, B:40:0x00aa, B:50:0x00c2, B:52:0x00cc, B:53:0x00db, B:54:0x00f5, B:44:0x00b3, B:49:0x00be, B:58:0x00fa, B:59:0x011e, B:61:0x0121, B:64:0x012f, B:68:0x013e, B:70:0x015e, B:72:0x0164, B:87:0x01cc, B:88:0x01ec, B:62:0x012b, B:89:0x01ed, B:90:0x01f2), top: B:96:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012b A[Catch: NumberFormatException -> 0x01f3, TryCatch #0 {NumberFormatException -> 0x01f3, blocks: (B:15:0x0027, B:16:0x0034, B:19:0x004e, B:30:0x006e, B:31:0x0086, B:32:0x0087, B:35:0x0097, B:37:0x00a4, B:40:0x00aa, B:50:0x00c2, B:52:0x00cc, B:53:0x00db, B:54:0x00f5, B:44:0x00b3, B:49:0x00be, B:58:0x00fa, B:59:0x011e, B:61:0x0121, B:64:0x012f, B:68:0x013e, B:70:0x015e, B:72:0x0164, B:87:0x01cc, B:88:0x01ec, B:62:0x012b, B:89:0x01ed, B:90:0x01f2), top: B:96:0x0027 }] */
    @Override // defpackage.ovg, defpackage.ozi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long b(oyj oyjVar, long j) {
        byte b;
        byte b2;
        int i;
        int i2;
        if (!this.a) {
            if (!this.f) {
                return -1L;
            }
            long j2 = this.e;
            try {
                if (j2 != 0) {
                    if (j2 == -1) {
                        j2 = -1;
                    }
                    long b3 = super.b(oyjVar, Math.min(8192L, this.e));
                    if (b3 != -1) {
                        this.e -= b3;
                        return b3;
                    }
                    this.c.b.e();
                    ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                    c();
                    throw protocolException;
                }
                oyl oylVar = this.c.c;
                ((ozc) oylVar).x(1L);
                int i3 = 0;
                while (true) {
                    int i4 = i3 + 1;
                    b = 102;
                    b2 = 48;
                    if (!((ozc) oylVar).A(i4)) {
                        break;
                    }
                    byte c = ((ozc) oylVar).b.c(i3);
                    if ((c < 48 || c > 57) && ((c < 97 || c > 102) && (c < 65 || c > 70))) {
                        break;
                    }
                    i3 = i4;
                }
                oyj oyjVar2 = ((ozc) oylVar).b;
                if (oyjVar2.b != 0) {
                    int i5 = 0;
                    long j3 = 0;
                    boolean z = false;
                    while (true) {
                        ozd ozdVar = oyjVar2.a;
                        ogo.b(ozdVar);
                        byte[] bArr = ozdVar.a;
                        int i6 = ozdVar.b;
                        int i7 = ozdVar.c;
                        while (i6 < i7) {
                            byte b4 = bArr[i6];
                            if (b4 >= b2 && b4 <= 57) {
                                i2 = b4 - 48;
                            } else if (b4 >= 97 && b4 <= b) {
                                i2 = b4 - 87;
                            } else if (b4 >= 65 && b4 <= 70) {
                                i = b4 - 55;
                                if ((j3 & (-1152921504606846976L)) != 0) {
                                    j3 = (j3 << 4) | i;
                                    i5++;
                                    i6++;
                                    b2 = 48;
                                    b = 102;
                                } else {
                                    oyj oyjVar3 = new oyj();
                                    oyjVar3.Q(j3);
                                    oyjVar3.I(b4);
                                    throw new NumberFormatException("Number too large: ".concat(oyjVar3.l()));
                                }
                            } else {
                                z = true;
                                if (i5 == 0) {
                                    throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{ozm.a[(b4 >> 4) & 15], ozm.a[b4 & 15]})));
                                }
                                if (i6 != i7) {
                                    oyjVar2.a = ozdVar.a();
                                    oze.b(ozdVar);
                                } else {
                                    ozdVar.b = i6;
                                }
                                if (!z || oyjVar2.a == null) {
                                    break;
                                }
                                b2 = 48;
                                b = 102;
                            }
                            i = i2;
                            if ((j3 & (-1152921504606846976L)) != 0) {
                            }
                        }
                        if (i6 != i7) {
                        }
                        if (!z) {
                            break;
                            break;
                        }
                        b2 = 48;
                        b = 102;
                    }
                } else {
                    throw new EOFException();
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
            if (j2 != -1) {
                this.c.c.n();
            }
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // defpackage.ozi, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.a) {
            return;
        }
        if (this.f && !oty.D(this, TimeUnit.MILLISECONDS)) {
            this.c.b.e();
            c();
        }
        d();
    }
}
