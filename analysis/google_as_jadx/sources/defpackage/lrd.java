package defpackage;

import android.util.Log;
import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: lrd  reason: default package */
/* loaded from: classes.dex */
public final class lrd extends lqq {
    public static final Set a;
    public static final lqa b;
    public static final lrb c;
    private final String d;
    private final Level e;
    private final Set f;
    private final lqa g;
    private final int h;

    static {
        Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(lof.a, lpi.a, lpj.a)));
        a = unmodifiableSet;
        lqa a2 = lqd.a(unmodifiableSet);
        b = a2;
        c = new lrb(2, Level.ALL, unmodifiableSet, a2);
    }

    public lrd(String str, int i, Level level, Set set, lqa lqaVar) {
        super(str);
        this.d = lre.e(str);
        this.h = 2;
        this.e = level;
        this.f = set;
        this.g = lqaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(lpo lpoVar, String str, int i, Level level, Set set, lqa lqaVar) {
        lqk lqjVar;
        lqk lqkVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        boolean z2;
        int i5;
        lpl lplVar;
        int i6;
        lpk lpkVar;
        int i7;
        lrp lroVar;
        int i8;
        Object[] objArr;
        int i9;
        lrq lrqVar;
        String sb;
        int d;
        Boolean bool = (Boolean) lpoVar.l().d(lpj.a);
        if (bool == null || !bool.booleanValue()) {
            lpt f = lqn.f();
            lpt l = lpoVar.l();
            lqk lqkVar2 = lqk.c;
            int b2 = l.b();
            if (b2 == 0) {
                lqkVar = lqk.c;
            } else {
                if (b2 <= 28) {
                    lqjVar = new lqi(f, l);
                } else {
                    lqjVar = new lqj(f, l);
                }
                lqkVar = lqjVar;
            }
            int i10 = 0;
            if (lpoVar.o().intValue() < level.intValue()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                int i11 = lqo.a;
                if (lpoVar.m() == null && lqkVar.a() <= set.size() && set.containsAll(lqkVar.b())) {
                    sb = lpr.b(lpoVar.n());
                    Throwable th = (Throwable) lpoVar.l().d(lof.a);
                    d = lre.d(lpoVar.o());
                    if (d == 2 && d != 3) {
                        if (d != 4) {
                            if (d != 5) {
                                Log.e(str, sb, th);
                                return;
                            } else {
                                Log.w(str, sb, th);
                                return;
                            }
                        }
                        Log.i(str, sb, th);
                        return;
                    }
                }
            }
            StringBuilder sb2 = new StringBuilder();
            if (lre.f(2, lpoVar.f(), sb2)) {
                sb2.append(" ");
            }
            if (z && lpoVar.m() != null) {
                sb2.append("(REDACTED) ");
                sb2.append(lpoVar.m().b);
            } else {
                if (lpoVar.m() != null) {
                    lrt lrtVar = new lrt(lpoVar.m(), lpoVar.U(), sb2);
                    String b3 = lrtVar.b();
                    int b4 = lrw.b(b3, 0);
                    int i12 = 0;
                    int i13 = -1;
                    while (b4 >= 0) {
                        int i14 = b4 + 1;
                        int i15 = i10;
                        int i16 = i14;
                        while (i16 < b3.length()) {
                            int i17 = i16 + 1;
                            char charAt = b3.charAt(i16);
                            char c2 = (char) (charAt - '0');
                            if (c2 < '\n') {
                                i15 = (i15 * 10) + c2;
                                if (i15 < 1000000) {
                                    i16 = i17;
                                } else {
                                    throw lrv.b("index too large", b3, b4, i17);
                                }
                            } else {
                                if (charAt == '$') {
                                    if (i16 - i14 != 0) {
                                        if (b3.charAt(i14) != '0') {
                                            int i18 = i15 - 1;
                                            if (i17 != b3.length()) {
                                                i3 = i16 + 2;
                                                b3.charAt(i17);
                                                i13 = i18;
                                            } else {
                                                throw lrv.c("unterminated parameter", b3, b4);
                                            }
                                        } else {
                                            throw lrv.b("index has leading zero", b3, b4, i17);
                                        }
                                    } else {
                                        throw lrv.b("missing index", b3, b4, i17);
                                    }
                                } else if (charAt == '<') {
                                    if (i13 != -1) {
                                        if (i17 != b3.length()) {
                                            i3 = i16 + 2;
                                            b3.charAt(i17);
                                        } else {
                                            throw lrv.c("unterminated parameter", b3, b4);
                                        }
                                    } else {
                                        throw lrv.b("invalid relative parameter", b3, b4, i17);
                                    }
                                } else {
                                    i13 = i12;
                                    i12++;
                                    i2 = -1;
                                    for (i4 = i17 + i2; i4 < b3.length(); i4++) {
                                        if (((char) ((b3.charAt(i4) & 65503) - 65)) < 26) {
                                            char charAt2 = b3.charAt(i4);
                                            int i19 = charAt2 & ' ';
                                            if (i19 == 0) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            lpl lplVar2 = lpl.a;
                                            char c3 = ' ';
                                            if (i14 == i4 && !z2) {
                                                lplVar = lpl.a;
                                            } else {
                                                if (true != z2) {
                                                    i5 = 0;
                                                } else {
                                                    i5 = 128;
                                                }
                                                while (i14 != i4) {
                                                    int i20 = i14 + 1;
                                                    char charAt3 = b3.charAt(i14);
                                                    i6 = i12;
                                                    if (charAt3 >= c3 && charAt3 <= '0') {
                                                        int a2 = lpl.a(charAt3);
                                                        if (a2 < 0) {
                                                            if (charAt3 == '.') {
                                                                lplVar = new lpl(i5, -1, lpl.b(b3, i20, i4));
                                                            } else {
                                                                throw lrv.a("invalid flag", b3, i14);
                                                            }
                                                        } else {
                                                            int i21 = 1 << a2;
                                                            if ((i5 & i21) == 0) {
                                                                i5 |= i21;
                                                                i14 = i20;
                                                                i12 = i6;
                                                                c3 = ' ';
                                                            } else {
                                                                throw lrv.a("repeated flag", b3, i14);
                                                            }
                                                        }
                                                    } else if (charAt3 > '9') {
                                                        throw lrv.a("invalid flag", b3, i14);
                                                    } else {
                                                        int i22 = charAt3 - '0';
                                                        while (true) {
                                                            if (i20 == i4) {
                                                                lplVar = new lpl(i5, i22, -1);
                                                                break;
                                                            }
                                                            int i23 = i20 + 1;
                                                            char charAt4 = b3.charAt(i20);
                                                            if (charAt4 == '.') {
                                                                lplVar = new lpl(i5, i22, lpl.b(b3, i23, i4));
                                                                break;
                                                            }
                                                            char c4 = (char) (charAt4 - '0');
                                                            if (c4 < '\n') {
                                                                i22 = (i22 * 10) + c4;
                                                                if (i22 <= 999999) {
                                                                    i20 = i23;
                                                                } else {
                                                                    throw lrv.b("width too large", b3, i14, i4);
                                                                }
                                                            } else {
                                                                throw lrv.a("invalid width character", b3, i20);
                                                            }
                                                        }
                                                    }
                                                    lpkVar = lpk.k[lpk.a(charAt2)];
                                                    if (i19 == 0 && (lpkVar == null || (lpkVar.n & 128) == 0)) {
                                                        lpkVar = null;
                                                    }
                                                    int i24 = i4 + 1;
                                                    if (lpkVar == null) {
                                                        if (lplVar.e(lpkVar.n, lpkVar.m.f)) {
                                                            Map map = lrq.c;
                                                            if (i13 < 10 && lplVar.c()) {
                                                                lrq[] lrqVarArr = (lrq[]) lrq.c.get(lpkVar);
                                                                lre.m(lrqVarArr, "default parameter");
                                                                lrqVar = lrqVarArr[i13];
                                                            } else {
                                                                lrqVar = new lrq(i13, lpkVar, lplVar);
                                                            }
                                                            lroVar = lrqVar;
                                                            i7 = 0;
                                                        } else {
                                                            throw lrv.b("invalid format specifier", b3, b4, i24);
                                                        }
                                                    } else if (charAt2 != 't' && charAt2 != 'T') {
                                                        if (charAt2 != 'h' && charAt2 != 'H') {
                                                            throw lrv.b("invalid format specification", b3, b4, i24);
                                                        }
                                                        i7 = 0;
                                                        if (lplVar.e(160, false)) {
                                                            lroVar = new lrr(lplVar, i13);
                                                        } else {
                                                            throw lrv.b("invalid format specification", b3, b4, i24);
                                                        }
                                                    } else {
                                                        i7 = 0;
                                                        if (lplVar.e(160, false)) {
                                                            int i25 = i4 + 2;
                                                            if (i25 <= b3.length()) {
                                                                lrn lrnVar = (lrn) lrn.F.get(Character.valueOf(b3.charAt(i24)));
                                                                if (lrnVar != null) {
                                                                    lroVar = new lro(lplVar, i13, lrnVar);
                                                                    i24 = i25;
                                                                } else {
                                                                    throw lrv.a("illegal date/time conversion", b3, i24);
                                                                }
                                                            } else {
                                                                throw lrv.a("truncated format specifier", b3, b4);
                                                            }
                                                        } else {
                                                            throw lrv.b("invalid format specification", b3, b4, i24);
                                                        }
                                                    }
                                                    i8 = lroVar.a;
                                                    if (i8 < 32) {
                                                        lrtVar.a |= 1 << i8;
                                                    }
                                                    lrtVar.b = Math.max(lrtVar.b, i8);
                                                    lrtVar.a().a(lrtVar.d, lrtVar.b(), lrtVar.e, b4);
                                                    objArr = lrtVar.c;
                                                    i9 = lroVar.a;
                                                    if (i9 >= objArr.length) {
                                                        Object obj = objArr[i9];
                                                        if (obj != null) {
                                                            lroVar.a(lrtVar, obj);
                                                        } else {
                                                            lrtVar.d.append("null");
                                                        }
                                                    } else {
                                                        lrtVar.d.append("[ERROR: MISSING LOG ARGUMENT]");
                                                    }
                                                    lrtVar.e = i24;
                                                    b4 = lrw.b(b3, i24);
                                                    i10 = i7;
                                                    i12 = i6;
                                                }
                                                lplVar = new lpl(i5, -1, -1);
                                            }
                                            i6 = i12;
                                            lpkVar = lpk.k[lpk.a(charAt2)];
                                            if (i19 == 0) {
                                                lpkVar = null;
                                            }
                                            int i242 = i4 + 1;
                                            if (lpkVar == null) {
                                            }
                                            i8 = lroVar.a;
                                            if (i8 < 32) {
                                            }
                                            lrtVar.b = Math.max(lrtVar.b, i8);
                                            lrtVar.a().a(lrtVar.d, lrtVar.b(), lrtVar.e, b4);
                                            objArr = lrtVar.c;
                                            i9 = lroVar.a;
                                            if (i9 >= objArr.length) {
                                            }
                                            lrtVar.e = i242;
                                            b4 = lrw.b(b3, i242);
                                            i10 = i7;
                                            i12 = i6;
                                        }
                                    }
                                    throw lrv.c("unterminated parameter", b3, b4);
                                }
                                i14 = i17;
                                i2 = -1;
                                i17 = i3;
                                while (i4 < b3.length()) {
                                }
                                throw lrv.c("unterminated parameter", b3, b4);
                            }
                        }
                        throw lrv.c("unterminated parameter", b3, b4);
                    }
                    int i26 = lrtVar.a;
                    if (((i26 + 1) & i26) == 0 && (lrtVar.b <= 31 || i26 == -1)) {
                        lrtVar.a().a(lrtVar.d, lrtVar.b(), lrtVar.e, lrtVar.b().length());
                        StringBuilder sb3 = lrtVar.d;
                        if (lpoVar.U().length > lrtVar.b + 1) {
                            sb3.append(" [ERROR: UNUSED LOG ARGUMENTS]");
                        }
                    } else {
                        throw new lrv(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i26))));
                    }
                } else {
                    sb2.append(lpr.b(lpoVar.n()));
                }
                int i27 = lqo.a;
                lpn lpnVar = new lpn(sb2);
                lqkVar.c(lqaVar, lpnVar);
                if (lpnVar.c) {
                    lpnVar.b.append(lpnVar.a);
                }
            }
            sb = sb2.toString();
            Throwable th2 = (Throwable) lpoVar.l().d(lof.a);
            d = lre.d(lpoVar.o());
            if (d == 2) {
            }
        }
    }

    @Override // defpackage.lpp
    public final void a(lpo lpoVar) {
        c(lpoVar, this.d, 2, this.e, this.f, this.g);
    }

    @Override // defpackage.lpp
    public final boolean b(Level level) {
        String str = this.d;
        int d = lre.d(level);
        if (!Log.isLoggable(str, d) && !Log.isLoggable("all", d)) {
            return false;
        }
        return true;
    }
}
