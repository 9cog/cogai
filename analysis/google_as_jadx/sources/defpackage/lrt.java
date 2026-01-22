package defpackage;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Formattable;
import java.util.Formatter;
/* compiled from: PG */
/* renamed from: lrt  reason: default package */
/* loaded from: classes.dex */
public final class lrt {
    public int a = 0;
    public int b = -1;
    public final Object[] c;
    public final StringBuilder d;
    public int e;
    private final lqp f;

    public lrt(lqp lqpVar, Object[] objArr, StringBuilder sb) {
        lre.m(lqpVar, "context");
        this.f = lqpVar;
        this.e = 0;
        this.c = objArr;
        this.d = sb;
    }

    public static void c(StringBuilder sb, Object obj, String str) {
        sb.append("[INVALID: format=");
        sb.append(str);
        sb.append(", type=");
        sb.append(obj.getClass().getCanonicalName());
        sb.append(", value=");
        sb.append(lpr.b(obj));
        sb.append("]");
    }

    public final lru a() {
        return this.f.a;
    }

    public final String b() {
        return this.f.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001f, code lost:
        if ((r7 instanceof java.math.BigDecimal) == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0038, code lost:
        if ((r7 instanceof java.math.BigInteger) == false) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Object obj, lpk lpkVar, lpl lplVar) {
        int i;
        lpl lplVar2;
        boolean z;
        int ordinal = lpkVar.m.ordinal();
        int i2 = 4;
        int i3 = 1;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal == 4) {
                            if (!(obj instanceof Double)) {
                                if (!(obj instanceof Float)) {
                                }
                            }
                            z = true;
                        } else {
                            throw null;
                        }
                    } else {
                        if (!(obj instanceof Integer)) {
                            if (!(obj instanceof Long)) {
                                if (!(obj instanceof Byte)) {
                                    if (!(obj instanceof Short)) {
                                    }
                                }
                            }
                        }
                        z = true;
                    }
                } else {
                    if (!(obj instanceof Character)) {
                        if ((obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short)) {
                            z = Character.isValidCodePoint(((Number) obj).intValue());
                        }
                        z = false;
                    }
                    z = true;
                }
            } else {
                z = obj instanceof Boolean;
            }
            if (!z) {
                c(this.d, obj, lpkVar.o);
                return;
            }
        }
        StringBuilder sb = this.d;
        int ordinal2 = lpkVar.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 != 1) {
                if (ordinal2 != 2) {
                    if (ordinal2 != 3) {
                        if (ordinal2 == 5) {
                            if (!lplVar.c()) {
                                int i4 = lplVar.b;
                                int i5 = i4 & 128;
                                if (i5 == 0) {
                                    lplVar2 = lpl.a;
                                } else if (i5 != i4 || lplVar.c != -1 || lplVar.d != -1) {
                                    lplVar2 = new lpl(i5, -1, -1);
                                }
                                if (lplVar2.equals(lplVar)) {
                                    Number number = (Number) obj;
                                    boolean d = lplVar.d();
                                    long longValue = number.longValue();
                                    if (number instanceof Long) {
                                        lpr.c(sb, longValue, d);
                                        return;
                                    } else if (number instanceof Integer) {
                                        lpr.c(sb, longValue & 4294967295L, d);
                                        return;
                                    } else if (number instanceof Byte) {
                                        lpr.c(sb, longValue & 255, d);
                                        return;
                                    } else if (number instanceof Short) {
                                        lpr.c(sb, longValue & 65535, d);
                                        return;
                                    } else if (number instanceof BigInteger) {
                                        String bigInteger = ((BigInteger) number).toString(16);
                                        if (d) {
                                            bigInteger = bigInteger.toUpperCase(lpr.a);
                                        }
                                        sb.append(bigInteger);
                                        return;
                                    } else {
                                        throw new IllegalStateException("unsupported number type: ".concat(String.valueOf(String.valueOf(number.getClass()))));
                                    }
                                }
                            }
                            lplVar2 = lplVar;
                            if (lplVar2.equals(lplVar)) {
                            }
                        }
                    }
                } else if (lplVar.c()) {
                    if (obj instanceof Character) {
                        sb.append(obj);
                        return;
                    }
                    int intValue = ((Number) obj).intValue();
                    if ((intValue >>> 16) == 0) {
                        sb.append((char) intValue);
                        return;
                    } else {
                        sb.append(Character.toChars(intValue));
                        return;
                    }
                }
            }
            if (lplVar.c()) {
                sb.append(obj);
                return;
            }
        } else if (!(obj instanceof Formattable)) {
            if (lplVar.c()) {
                sb.append(lpr.b(obj));
                return;
            }
        } else {
            Formattable formattable = (Formattable) obj;
            int i6 = lplVar.b;
            int i7 = i6 & 162;
            if (i7 != 0) {
                if ((i6 & 32) == 0) {
                    i3 = 0;
                }
                if ((i6 & 128) != 0) {
                    i = 2;
                } else {
                    i = 0;
                }
                if ((i6 & 2) == 0) {
                    i2 = 0;
                }
                i7 = i3 | i | i2;
            }
            int length = sb.length();
            Formatter formatter = new Formatter(sb, lpr.a);
            try {
                formattable.formatTo(formatter, i7, lplVar.c, lplVar.d);
                return;
            } catch (RuntimeException e) {
                sb.setLength(length);
                try {
                    formatter.out().append(lpr.a(formattable, e));
                    return;
                } catch (IOException unused) {
                    return;
                }
            }
        }
        String str = lpkVar.o;
        if (!lplVar.c()) {
            int i8 = lpkVar.l;
            if (lplVar.d()) {
                i8 &= 65503;
            }
            StringBuilder sb2 = new StringBuilder("%");
            lplVar.f(sb2);
            sb2.append((char) i8);
            str = sb2.toString();
        }
        sb.append(String.format(lpr.a, str, obj));
    }
}
