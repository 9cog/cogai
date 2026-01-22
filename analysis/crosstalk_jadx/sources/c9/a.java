package c9;

import java.io.Serializable;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.TreeSet;
/* loaded from: classes.dex */
public class a implements Serializable, Cloneable {

    /* renamed from: t  reason: collision with root package name */
    protected static final Integer f5916t = 99;

    /* renamed from: u  reason: collision with root package name */
    protected static final Integer f5917u = 98;

    /* renamed from: v  reason: collision with root package name */
    protected static final Map<String, Integer> f5918v;

    /* renamed from: w  reason: collision with root package name */
    protected static final Map<String, Integer> f5919w;

    /* renamed from: x  reason: collision with root package name */
    public static final int f5920x;

    /* renamed from: e  reason: collision with root package name */
    private final String f5921e;

    /* renamed from: g  reason: collision with root package name */
    protected transient TreeSet<Integer> f5923g;

    /* renamed from: h  reason: collision with root package name */
    protected transient TreeSet<Integer> f5924h;

    /* renamed from: i  reason: collision with root package name */
    protected transient TreeSet<Integer> f5925i;

    /* renamed from: j  reason: collision with root package name */
    protected transient TreeSet<Integer> f5926j;

    /* renamed from: k  reason: collision with root package name */
    protected transient TreeSet<Integer> f5927k;

    /* renamed from: l  reason: collision with root package name */
    protected transient TreeSet<Integer> f5928l;

    /* renamed from: m  reason: collision with root package name */
    protected transient TreeSet<Integer> f5929m;

    /* renamed from: f  reason: collision with root package name */
    private TimeZone f5922f = null;

    /* renamed from: n  reason: collision with root package name */
    protected transient boolean f5930n = false;

    /* renamed from: o  reason: collision with root package name */
    protected transient int f5931o = 0;

    /* renamed from: p  reason: collision with root package name */
    protected transient boolean f5932p = false;

    /* renamed from: q  reason: collision with root package name */
    protected transient boolean f5933q = false;

    /* renamed from: r  reason: collision with root package name */
    protected transient int f5934r = 0;

    /* renamed from: s  reason: collision with root package name */
    protected transient boolean f5935s = false;

    static {
        HashMap hashMap = new HashMap(20);
        f5918v = hashMap;
        HashMap hashMap2 = new HashMap(60);
        f5919w = hashMap2;
        hashMap.put("JAN", 0);
        hashMap.put("FEB", 1);
        hashMap.put("MAR", 2);
        hashMap.put("APR", 3);
        hashMap.put("MAY", 4);
        hashMap.put("JUN", 5);
        hashMap.put("JUL", 6);
        hashMap.put("AUG", 7);
        hashMap.put("SEP", 8);
        hashMap.put("OCT", 9);
        hashMap.put("NOV", 10);
        hashMap.put("DEC", 11);
        hashMap2.put("SUN", 1);
        hashMap2.put("MON", 2);
        hashMap2.put("TUE", 3);
        hashMap2.put("WED", 4);
        hashMap2.put("THU", 5);
        hashMap2.put("FRI", 6);
        hashMap2.put("SAT", 7);
        f5920x = Calendar.getInstance().get(1) + 100;
    }

    public a(a aVar) {
        String i10 = aVar.i();
        this.f5921e = i10;
        try {
            d(i10);
            if (aVar.t() != null) {
                y((TimeZone) aVar.t().clone());
            }
        } catch (ParseException unused) {
            throw new AssertionError();
        }
    }

    public a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("cronExpression cannot be null");
        }
        String upperCase = str.toUpperCase(Locale.US);
        this.f5921e = upperCase;
        d(upperCase);
    }

    private void e(int i10, int i11, int i12) {
        if (i10 > 59 && (i11 == 0 || i11 == 1)) {
            throw new ParseException("Increment > 60 : " + i10, i12);
        } else if (i10 > 23 && i11 == 2) {
            throw new ParseException("Increment > 24 : " + i10, i12);
        } else if (i10 > 31 && i11 == 3) {
            throw new ParseException("Increment > 31 : " + i10, i12);
        } else if (i10 > 7 && i11 == 5) {
            throw new ParseException("Increment > 7 : " + i10, i12);
        } else if (i10 <= 12 || i11 != 4) {
        } else {
            throw new ParseException("Increment > 12 : " + i10, i12);
        }
    }

    public static boolean w(String str) {
        try {
            new a(str);
            return true;
        } catch (ParseException unused) {
            return false;
        }
    }

    protected int A(int i10, String str, int i11) {
        int i12;
        int i13;
        int i14;
        int j10;
        int z9 = z(i10, str);
        if (z9 >= str.length()) {
            return z9;
        }
        char charAt = str.charAt(z9);
        int i15 = 1;
        if (charAt >= 'A' && charAt <= 'Z' && !str.equals("L") && !str.equals("LW") && !str.matches("^L-[0-9]*[W]?")) {
            int i16 = z9 + 3;
            String substring = str.substring(z9, i16);
            if (i11 == 4) {
                i14 = l(substring) + 1;
                if (i14 <= 0) {
                    throw new ParseException("Invalid Month value: '" + substring + "'", z9);
                }
                if (str.length() > i16 && str.charAt(i16) == '-') {
                    z9 += 4;
                    String substring2 = str.substring(z9, z9 + 3);
                    j10 = l(substring2) + 1;
                    if (j10 <= 0) {
                        throw new ParseException("Invalid Month value: '" + substring2 + "'", z9);
                    }
                }
                j10 = -1;
            } else if (i11 != 5) {
                throw new ParseException("Illegal characters for this position: '" + substring + "'", z9);
            } else {
                int j11 = j(substring);
                if (j11 < 0) {
                    throw new ParseException("Invalid Day-of-Week value: '" + substring + "'", z9);
                }
                if (str.length() > i16) {
                    char charAt2 = str.charAt(i16);
                    if (charAt2 == '-') {
                        z9 += 4;
                        String substring3 = str.substring(z9, z9 + 3);
                        j10 = j(substring3);
                        if (j10 < 0) {
                            throw new ParseException("Invalid Day-of-Week value: '" + substring3 + "'", z9);
                        }
                        i14 = j11;
                    } else if (charAt2 == '#') {
                        z9 += 4;
                        try {
                            int parseInt = Integer.parseInt(str.substring(z9));
                            this.f5931o = parseInt;
                            if (parseInt < 1 || parseInt > 5) {
                                throw new Exception();
                            }
                        } catch (Exception unused) {
                            throw new ParseException("A numeric value between 1 and 5 must follow the '#' option", z9);
                        }
                    } else if (charAt2 == 'L') {
                        this.f5930n = true;
                        z9++;
                    }
                }
                i14 = j11;
                j10 = -1;
            }
            c(i14, j10, j10 != -1 ? 1 : 0, i11);
            return z9 + 3;
        } else if (charAt == '?') {
            int i17 = z9 + 1;
            int i18 = i17 + 1;
            if (i18 < str.length() && str.charAt(i17) != ' ' && str.charAt(i18) != '\t') {
                throw new ParseException("Illegal character after '?': " + str.charAt(i17), i17);
            } else if (i11 == 5 || i11 == 3) {
                if (i11 == 5 && !this.f5932p && this.f5926j.last().intValue() == 98) {
                    throw new ParseException("'?' can only be specified for Day-of-Month -OR- Day-of-Week.", i17);
                }
                c(98, -1, 0, i11);
                return i17;
            } else {
                throw new ParseException("'?' can only be specified for Day-of-Month or Day-of-Week.", i17);
            }
        } else if (charAt == '*' || charAt == '/') {
            if (charAt == '*' && (i13 = z9 + 1) >= str.length()) {
                c(99, -1, 0, i11);
                return i13;
            } else if (charAt == '/' && ((i12 = z9 + 1) >= str.length() || str.charAt(i12) == ' ' || str.charAt(i12) == '\t')) {
                throw new ParseException("'/' must be followed by an integer.", z9);
            } else {
                if (charAt == '*') {
                    z9++;
                }
                if (str.charAt(z9) == '/') {
                    int i19 = z9 + 1;
                    if (i19 >= str.length()) {
                        throw new ParseException("Unexpected end of string.", i19);
                    }
                    int p10 = p(str, i19);
                    z9 = i19 + 1;
                    if (p10 > 10) {
                        z9++;
                    }
                    e(p10, i11, z9);
                    i15 = p10;
                }
                c(99, -1, i15, i11);
                return z9;
            }
        } else if (charAt != 'L') {
            if (charAt < '0' || charAt > '9') {
                throw new ParseException("Unexpected character: " + charAt, z9);
            }
            int parseInt2 = Integer.parseInt(String.valueOf(charAt));
            int i20 = z9 + 1;
            if (i20 >= str.length()) {
                c(parseInt2, -1, -1, i11);
                return i20;
            }
            char charAt3 = str.charAt(i20);
            if (charAt3 >= '0' && charAt3 <= '9') {
                b u9 = u(parseInt2, str, i20);
                parseInt2 = u9.f5936a;
                i20 = u9.f5937b;
            }
            return f(i20, str, parseInt2, i11);
        } else {
            int i21 = z9 + 1;
            if (i11 == 3) {
                this.f5932p = true;
            }
            if (i11 == 5) {
                c(7, 7, 0, i11);
            }
            if (i11 != 3 || str.length() <= i21) {
                return i21;
            }
            if (str.charAt(i21) == '-') {
                int i22 = i21 + 1;
                b u10 = u(0, str, i22);
                int i23 = u10.f5936a;
                this.f5934r = i23;
                if (i23 > 30) {
                    throw new ParseException("Offset from last day must be <= 30", i22);
                }
                i21 = u10.f5937b;
            }
            if (str.length() <= i21 || str.charAt(i21) != 'W') {
                return i21;
            }
            this.f5933q = true;
            return i21 + 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b1, code lost:
        if (r0 != 99) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00bc, code lost:
        if (r0 != 99) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00c8, code lost:
        if (r0 != 99) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00d2, code lost:
        if (r0 != 99) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x00e9, code lost:
        if (r0 != 99) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void c(int i10, int i11, int i12, int i13) {
        int i14;
        Integer valueOf;
        int i15 = i10;
        int i16 = i11;
        int i17 = i12;
        TreeSet<Integer> q10 = q(i13);
        if (i13 == 0 || i13 == 1) {
            if ((i15 < 0 || i15 > 59 || i16 > 59) && i15 != 99) {
                throw new ParseException("Minute and Second values must be between 0 and 59", -1);
            }
        } else if (i13 == 2) {
            if ((i15 < 0 || i15 > 23 || i16 > 23) && i15 != 99) {
                throw new ParseException("Hour values must be between 0 and 23", -1);
            }
        } else if (i13 == 3) {
            if ((i15 < 1 || i15 > 31 || i16 > 31) && i15 != 99 && i15 != 98) {
                throw new ParseException("Day of month values must be between 1 and 31", -1);
            }
        } else if (i13 == 4) {
            if ((i15 < 1 || i15 > 12 || i16 > 12) && i15 != 99) {
                throw new ParseException("Month values must be between 1 and 12", -1);
            }
        } else if (i13 == 5 && ((i15 == 0 || i15 > 7 || i16 > 7) && i15 != 99 && i15 != 98)) {
            throw new ParseException("Day-of-Week values must be between 1 and 7", -1);
        }
        if ((i17 == 0 || i17 == -1) && i15 != 99) {
            q10.add(i15 != -1 ? Integer.valueOf(i10) : f5917u);
            return;
        }
        if (i15 == 99 && i17 <= 0) {
            q10.add(f5916t);
            i17 = 1;
        }
        if (i13 == 0 || i13 == 1) {
            if (i16 == -1) {
                i16 = 59;
            }
            if (i15 != -1) {
            }
            i15 = 0;
        } else if (i13 == 2) {
            if (i16 == -1) {
                i16 = 23;
            }
            if (i15 != -1) {
            }
            i15 = 0;
        } else if (i13 == 3) {
            if (i16 == -1) {
                i16 = 31;
            }
            if (i15 != -1) {
            }
            i15 = 1;
        } else if (i13 == 4) {
            if (i16 == -1) {
                i16 = 12;
            }
            if (i15 != -1) {
            }
            i15 = 1;
        } else if (i13 == 5) {
            if (i16 == -1) {
                i16 = 7;
            }
            if (i15 != -1) {
            }
            i15 = 1;
        } else if (i13 == 6) {
            if (i16 == -1) {
                i16 = f5920x;
            }
            if (i15 == -1 || i15 == 99) {
                i15 = 1970;
            }
        }
        if (i16 < i15) {
            i14 = 60;
            switch (i13) {
                case 0:
                case 1:
                    break;
                case 2:
                    i14 = 24;
                    break;
                case 3:
                    i14 = 31;
                    break;
                case 4:
                    i14 = 12;
                    break;
                case 5:
                    i14 = 7;
                    break;
                case 6:
                    throw new IllegalArgumentException("Start year must be less than stop year");
                default:
                    throw new IllegalArgumentException("Unexpected type encountered");
            }
            i16 += i14;
        } else {
            i14 = -1;
        }
        while (i15 <= i16) {
            if (i14 == -1) {
                valueOf = Integer.valueOf(i15);
            } else {
                int i18 = i15 % i14;
                if (i18 == 0 && (i13 == 4 || i13 == 5 || i13 == 3)) {
                    i18 = i14;
                }
                valueOf = Integer.valueOf(i18);
            }
            q10.add(valueOf);
            i15 += i17;
        }
    }

    @Deprecated
    public Object clone() {
        return new a(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0094, code lost:
        if (r4.indexOf(76) == (-1)) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009a, code lost:
        if (r4.length() <= 1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a0, code lost:
        if (r4.contains(",") != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00aa, code lost:
        throw new java.text.ParseException("Support for specifying 'L' with other days of the week is not implemented", -1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void d(String str) {
        this.f5935s = true;
        try {
            if (this.f5923g == null) {
                this.f5923g = new TreeSet<>();
            }
            if (this.f5924h == null) {
                this.f5924h = new TreeSet<>();
            }
            if (this.f5925i == null) {
                this.f5925i = new TreeSet<>();
            }
            if (this.f5926j == null) {
                this.f5926j = new TreeSet<>();
            }
            if (this.f5927k == null) {
                this.f5927k = new TreeSet<>();
            }
            if (this.f5928l == null) {
                this.f5928l = new TreeSet<>();
            }
            if (this.f5929m == null) {
                this.f5929m = new TreeSet<>();
            }
            StringTokenizer stringTokenizer = new StringTokenizer(str, " \t", false);
            int i10 = 0;
            while (stringTokenizer.hasMoreTokens() && i10 <= 6) {
                String trim = stringTokenizer.nextToken().trim();
                if (i10 == 3 && trim.indexOf(76) != -1 && trim.length() > 1 && trim.contains(",")) {
                    throw new ParseException("Support for specifying 'L' and 'LW' with other days of the month is not implemented", -1);
                }
                if (i10 == 5 && trim.indexOf(35) != -1 && trim.indexOf(35, trim.indexOf(35) + 1) != -1) {
                    throw new ParseException("Support for specifying multiple \"nth\" days is not implemented.", -1);
                }
                StringTokenizer stringTokenizer2 = new StringTokenizer(trim, ",");
                while (stringTokenizer2.hasMoreTokens()) {
                    A(0, stringTokenizer2.nextToken(), i10);
                }
                i10++;
            }
            if (i10 <= 5) {
                throw new ParseException("Unexpected end of expression.", str.length());
            }
            if (i10 <= 6) {
                A(0, "*", 6);
            }
            TreeSet<Integer> q10 = q(5);
            TreeSet<Integer> q11 = q(3);
            Integer num = f5917u;
            boolean z9 = !q11.contains(num);
            boolean z10 = !q10.contains(num);
            if (!z9 || z10) {
                if (!z10 || z9) {
                    throw new ParseException("Support for specifying both a day-of-week AND a day-of-month parameter is not implemented.", 0);
                }
            }
        } catch (ParseException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new ParseException("Illegal cron expression format (" + e11.toString() + ")", 0);
        }
    }

    protected int f(int i10, String str, int i11, int i12) {
        if (i10 >= str.length()) {
            c(i11, -1, -1, i12);
            return i10;
        }
        char charAt = str.charAt(i10);
        if (charAt == 'L') {
            if (i12 != 5) {
                throw new ParseException("'L' option is not valid here. (pos=" + i10 + ")", i10);
            } else if (i11 < 1 || i11 > 7) {
                throw new ParseException("Day-of-Week values must be between 1 and 7", -1);
            } else {
                this.f5930n = true;
                q(i12).add(Integer.valueOf(i11));
                return i10 + 1;
            }
        } else if (charAt == 'W') {
            if (i12 == 3) {
                this.f5933q = true;
                if (i11 <= 31) {
                    q(i12).add(Integer.valueOf(i11));
                    return i10 + 1;
                }
                throw new ParseException("The 'W' option does not make sense with values larger than 31 (max number of days in a month)", i10);
            }
            throw new ParseException("'W' option is not valid here. (pos=" + i10 + ")", i10);
        } else if (charAt == '#') {
            if (i12 != 5) {
                throw new ParseException("'#' option is not valid here. (pos=" + i10 + ")", i10);
            }
            int i13 = i10 + 1;
            try {
                int parseInt = Integer.parseInt(str.substring(i13));
                this.f5931o = parseInt;
                if (parseInt < 1 || parseInt > 5) {
                    throw new Exception();
                }
                q(i12).add(Integer.valueOf(i11));
                return i13 + 1;
            } catch (Exception unused) {
                throw new ParseException("A numeric value between 1 and 5 must follow the '#' option", i13);
            }
        } else if (charAt != '-') {
            if (charAt != '/') {
                c(i11, -1, 0, i12);
                return i10 + 1;
            }
            int i14 = i10 + 1;
            if (i14 >= str.length() || str.charAt(i14) == ' ' || str.charAt(i14) == '\t') {
                throw new ParseException("'/' must be followed by an integer.", i10);
            }
            int parseInt2 = Integer.parseInt(String.valueOf(str.charAt(i14)));
            int i15 = i14 + 1;
            if (i15 >= str.length()) {
                e(parseInt2, i12, i15);
                c(i11, -1, parseInt2, i12);
                return i15;
            }
            char charAt2 = str.charAt(i15);
            if (charAt2 < '0' || charAt2 > '9') {
                throw new ParseException("Unexpected character '" + charAt2 + "' after '/'", i15);
            }
            b u9 = u(parseInt2, str, i15);
            int i16 = u9.f5936a;
            e(i16, i12, i15);
            c(i11, -1, i16, i12);
            return u9.f5937b;
        } else {
            int i17 = i10 + 1;
            int parseInt3 = Integer.parseInt(String.valueOf(str.charAt(i17)));
            int i18 = i17 + 1;
            if (i18 >= str.length()) {
                c(i11, parseInt3, 1, i12);
                return i18;
            }
            char charAt3 = str.charAt(i18);
            if (charAt3 >= '0' && charAt3 <= '9') {
                b u10 = u(parseInt3, str, i18);
                parseInt3 = u10.f5936a;
                i18 = u10.f5937b;
            }
            if (i18 >= str.length() || str.charAt(i18) != '/') {
                c(i11, parseInt3, 1, i12);
                return i18;
            }
            int i19 = i18 + 1;
            int parseInt4 = Integer.parseInt(String.valueOf(str.charAt(i19)));
            int i20 = i19 + 1;
            if (i20 >= str.length()) {
                c(i11, parseInt3, parseInt4, i12);
                return i20;
            }
            char charAt4 = str.charAt(i20);
            if (charAt4 < '0' || charAt4 > '9') {
                c(i11, parseInt3, parseInt4, i12);
                return i20;
            }
            b u11 = u(parseInt4, str, i20);
            c(i11, parseInt3, u11.f5936a, i12);
            return u11.f5937b;
        }
    }

    protected int h(int i10, String str) {
        while (i10 < str.length() && (str.charAt(i10) != ' ' || str.charAt(i10) != '\t')) {
            i10++;
        }
        return i10;
    }

    public String i() {
        return this.f5921e;
    }

    protected int j(String str) {
        Integer num = f5919w.get(str);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    protected int k(int i10, int i11) {
        switch (i10) {
            case 1:
                return 31;
            case 2:
                return v(i11) ? 29 : 28;
            case 3:
                return 31;
            case 4:
                return 30;
            case 5:
                return 31;
            case 6:
                return 30;
            case 7:
            case 8:
                return 31;
            case 9:
                return 30;
            case 10:
                return 31;
            case 11:
                return 30;
            case 12:
                return 31;
            default:
                throw new IllegalArgumentException("Illegal month number: " + i10);
        }
    }

    protected int l(String str) {
        Integer num = f5918v.get(str);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public Date n(Date date) {
        return r(date);
    }

    protected int p(String str, int i10) {
        return Integer.parseInt(str.substring(i10, h(i10, str)));
    }

    TreeSet<Integer> q(int i10) {
        switch (i10) {
            case 0:
                return this.f5923g;
            case 1:
                return this.f5924h;
            case 2:
                return this.f5925i;
            case 3:
                return this.f5926j;
            case 4:
                return this.f5927k;
            case 5:
                return this.f5928l;
            case 6:
                return this.f5929m;
            default:
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x024c, code lost:
        if (r6.getTime().before(r2) != false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0269, code lost:
        if (r4 > k(r15, r1.get(1))) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x026b, code lost:
        r4 = r17.f5926j.first().intValue();
        r6 = r15 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x027a, code lost:
        r6 = r15;
     */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0420 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Date r(Date date) {
        int intValue;
        int intValue2;
        int intValue3;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int intValue4;
        int i15;
        int i16;
        int i17;
        int intValue5;
        int i18;
        int i19;
        GregorianCalendar gregorianCalendar = new GregorianCalendar(t());
        Date date2 = new Date(date.getTime() + 1000);
        gregorianCalendar.setTime(date2);
        int i20 = 0;
        gregorianCalendar.set(14, 0);
        boolean z9 = false;
        while (!z9) {
            if (gregorianCalendar.get(1) > 2999) {
                return null;
            }
            int i21 = gregorianCalendar.get(13);
            int i22 = gregorianCalendar.get(12);
            SortedSet<Integer> tailSet = this.f5923g.tailSet(Integer.valueOf(i21));
            if (tailSet == null || tailSet.size() == 0) {
                intValue = this.f5923g.first().intValue();
                gregorianCalendar.set(12, i22 + 1);
            } else {
                intValue = tailSet.first().intValue();
            }
            gregorianCalendar.set(13, intValue);
            int i23 = gregorianCalendar.get(12);
            int i24 = gregorianCalendar.get(11);
            SortedSet<Integer> tailSet2 = this.f5924h.tailSet(Integer.valueOf(i23));
            if (tailSet2 == null || tailSet2.size() == 0) {
                intValue2 = this.f5924h.first().intValue();
                i24++;
                i23 = -1;
            } else {
                intValue2 = tailSet2.first().intValue();
            }
            if (intValue2 != i23) {
                gregorianCalendar.set(13, i20);
                gregorianCalendar.set(12, intValue2);
                x(gregorianCalendar, i24);
            } else {
                gregorianCalendar.set(12, intValue2);
                int i25 = gregorianCalendar.get(11);
                int i26 = gregorianCalendar.get(5);
                SortedSet<Integer> tailSet3 = this.f5925i.tailSet(Integer.valueOf(i25));
                if (tailSet3 == null || tailSet3.size() == 0) {
                    intValue3 = this.f5925i.first().intValue();
                    i26++;
                    i25 = -1;
                } else {
                    intValue3 = tailSet3.first().intValue();
                }
                if (intValue3 != i25) {
                    gregorianCalendar.set(13, i20);
                    gregorianCalendar.set(12, i20);
                    gregorianCalendar.set(5, i26);
                    x(gregorianCalendar, intValue3);
                } else {
                    gregorianCalendar.set(11, intValue3);
                    int i27 = gregorianCalendar.get(5);
                    int i28 = gregorianCalendar.get(2) + 1;
                    TreeSet<Integer> treeSet = this.f5926j;
                    Integer num = f5917u;
                    boolean z10 = !treeSet.contains(num);
                    boolean z11 = !this.f5928l.contains(num);
                    if (z10 && !z11) {
                        SortedSet<Integer> tailSet4 = this.f5926j.tailSet(Integer.valueOf(i27));
                        if (!this.f5932p) {
                            if (this.f5933q) {
                                intValue5 = this.f5926j.first().intValue();
                                Calendar calendar = Calendar.getInstance(t());
                                calendar.set(13, 0);
                                calendar.set(12, 0);
                                calendar.set(11, 0);
                                calendar.set(5, intValue5);
                                int i29 = i28 - 1;
                                calendar.set(2, i29);
                                calendar.set(1, gregorianCalendar.get(1));
                                int k10 = k(i28, gregorianCalendar.get(1));
                                int i30 = calendar.get(7);
                                if (i30 == 7 && intValue5 == 1) {
                                    intValue5 += 2;
                                } else if (i30 == 7) {
                                    intValue5--;
                                } else if (i30 == 1 && intValue5 == k10) {
                                    intValue5 -= 2;
                                } else if (i30 == 1) {
                                    intValue5++;
                                }
                                calendar.set(13, intValue);
                                calendar.set(12, intValue2);
                                calendar.set(11, intValue3);
                                calendar.set(5, intValue5);
                                calendar.set(2, i29);
                            } else if (tailSet4 == null || tailSet4.size() == 0) {
                                i27 = this.f5926j.first().intValue();
                                i16 = i28;
                                i17 = -1;
                                i28++;
                            } else {
                                intValue5 = tailSet4.first().intValue();
                            }
                            i16 = i28;
                            i28 = i18;
                            i27 = intValue5;
                            i17 = i27;
                        } else if (this.f5933q) {
                            int k11 = k(i28, gregorianCalendar.get(1)) - this.f5934r;
                            Calendar calendar2 = Calendar.getInstance(t());
                            calendar2.set(13, i20);
                            calendar2.set(12, i20);
                            calendar2.set(11, i20);
                            calendar2.set(5, k11);
                            int i31 = i28 - 1;
                            calendar2.set(2, i31);
                            calendar2.set(1, gregorianCalendar.get(1));
                            int k12 = k(i28, gregorianCalendar.get(1));
                            int i32 = calendar2.get(7);
                            if (i32 == 7 && k11 == 1) {
                                k11 += 2;
                            } else if (i32 == 7) {
                                k11--;
                            } else if (i32 == 1 && k11 == k12) {
                                k11 -= 2;
                            } else if (i32 == 1) {
                                k11++;
                            }
                            calendar2.set(13, intValue);
                            calendar2.set(12, intValue2);
                            calendar2.set(11, intValue3);
                            calendar2.set(5, k11);
                            calendar2.set(2, i31);
                            if (calendar2.getTime().before(date2)) {
                                i19 = i28 + 1;
                                k11 = 1;
                            } else {
                                i19 = i28;
                            }
                            i16 = i28;
                            i28 = i19;
                            i17 = i27;
                            i27 = k11;
                        } else {
                            int k13 = k(i28, gregorianCalendar.get(1)) - this.f5934r;
                            if (i27 > k13) {
                                int i33 = i28 + 1;
                                if (i33 > 12) {
                                    gregorianCalendar.add(1, 1);
                                    i16 = 3333;
                                    i28 = 1;
                                } else {
                                    i28 = i33;
                                    i16 = i28;
                                }
                                i17 = i27;
                                i27 = 1;
                            } else {
                                i17 = i27;
                                i27 = k13;
                                i16 = i28;
                            }
                        }
                        if (i27 != i17 || i28 != i16) {
                            gregorianCalendar.set(13, 0);
                            gregorianCalendar.set(12, 0);
                            gregorianCalendar.set(11, 0);
                            gregorianCalendar.set(5, i27);
                            i28--;
                            gregorianCalendar.set(2, i28);
                        }
                        i11 = 5;
                        i10 = 2;
                        gregorianCalendar.set(i11, i27);
                        int i34 = gregorianCalendar.get(i10) + 1;
                        i14 = gregorianCalendar.get(1);
                        if (i14 > f5920x) {
                        }
                    } else if (!z11 || z10) {
                        throw new UnsupportedOperationException("Support for specifying both a day-of-week AND a day-of-month parameter is not implemented.");
                    } else {
                        if (this.f5930n) {
                            int intValue6 = this.f5928l.first().intValue();
                            int i35 = gregorianCalendar.get(7);
                            int i36 = i35 < intValue6 ? intValue6 - i35 : 0;
                            if (i35 > intValue6) {
                                i36 = intValue6 + (7 - i35);
                            }
                            int k14 = k(i28, gregorianCalendar.get(1));
                            if (i27 + i36 > k14) {
                                gregorianCalendar.set(13, 0);
                                gregorianCalendar.set(12, 0);
                                gregorianCalendar.set(11, 0);
                                gregorianCalendar.set(5, 1);
                                gregorianCalendar.set(2, i28);
                            } else {
                                while (true) {
                                    i13 = i27 + i36;
                                    if (i13 + 7 > k14) {
                                        break;
                                    }
                                    i36 += 7;
                                }
                                if (i36 > 0) {
                                    gregorianCalendar.set(13, 0);
                                    gregorianCalendar.set(12, 0);
                                    gregorianCalendar.set(11, 0);
                                    gregorianCalendar.set(5, i13);
                                    i28--;
                                    gregorianCalendar.set(2, i28);
                                } else {
                                    i27 = i13;
                                }
                            }
                        } else if (this.f5931o != 0) {
                            int intValue7 = this.f5928l.first().intValue();
                            int i37 = gregorianCalendar.get(7);
                            int i38 = i37 < intValue7 ? intValue7 - i37 : i37 > intValue7 ? intValue7 + (7 - i37) : 0;
                            boolean z12 = i38 > 0;
                            int i39 = i27 + i38;
                            int i40 = i39 / 7;
                            if (i39 % 7 > 0) {
                                i40++;
                            }
                            int i41 = (this.f5931o - i40) * 7;
                            i27 = i39 + i41;
                            if (i41 < 0 || i27 > k(i28, gregorianCalendar.get(1))) {
                                i12 = 2;
                                gregorianCalendar.set(13, 0);
                                gregorianCalendar.set(12, 0);
                                gregorianCalendar.set(11, 0);
                                gregorianCalendar.set(5, 1);
                            } else if (i41 > 0 || z12) {
                                gregorianCalendar.set(13, 0);
                                gregorianCalendar.set(12, 0);
                                gregorianCalendar.set(11, 0);
                                gregorianCalendar.set(5, i27);
                                i28--;
                                i12 = 2;
                            }
                            gregorianCalendar.set(i12, i28);
                        } else {
                            int i42 = gregorianCalendar.get(7);
                            int intValue8 = this.f5928l.first().intValue();
                            SortedSet<Integer> tailSet5 = this.f5928l.tailSet(Integer.valueOf(i42));
                            if (tailSet5 != null && tailSet5.size() > 0) {
                                intValue8 = tailSet5.first().intValue();
                            }
                            int i43 = i42 < intValue8 ? intValue8 - i42 : 0;
                            if (i42 > intValue8) {
                                i43 = intValue8 + (7 - i42);
                            }
                            int i44 = i27 + i43;
                            if (i44 > k(i28, gregorianCalendar.get(1))) {
                                gregorianCalendar.set(13, 0);
                                gregorianCalendar.set(12, 0);
                                gregorianCalendar.set(11, 0);
                                gregorianCalendar.set(5, 1);
                                i10 = 2;
                            } else {
                                i11 = 5;
                                i10 = 2;
                                if (i43 > 0) {
                                    gregorianCalendar.set(13, 0);
                                    gregorianCalendar.set(12, 0);
                                    gregorianCalendar.set(11, 0);
                                    gregorianCalendar.set(5, i44);
                                    i28--;
                                }
                                gregorianCalendar.set(i11, i27);
                                int i342 = gregorianCalendar.get(i10) + 1;
                                i14 = gregorianCalendar.get(1);
                                if (i14 > f5920x) {
                                    return null;
                                }
                                SortedSet<Integer> tailSet6 = this.f5927k.tailSet(Integer.valueOf(i342));
                                if (tailSet6 == null || tailSet6.size() == 0) {
                                    intValue4 = this.f5927k.first().intValue();
                                    i14++;
                                    i15 = -1;
                                } else {
                                    intValue4 = tailSet6.first().intValue();
                                    i15 = i342;
                                }
                                if (intValue4 != i15) {
                                    gregorianCalendar.set(13, 0);
                                    gregorianCalendar.set(12, 0);
                                    gregorianCalendar.set(11, 0);
                                    gregorianCalendar.set(5, 1);
                                    gregorianCalendar.set(2, intValue4 - 1);
                                    gregorianCalendar.set(1, i14);
                                } else {
                                    gregorianCalendar.set(2, intValue4 - 1);
                                    int i45 = gregorianCalendar.get(1);
                                    SortedSet<Integer> tailSet7 = this.f5929m.tailSet(Integer.valueOf(i45));
                                    if (tailSet7 == null || tailSet7.size() == 0) {
                                        return null;
                                    }
                                    int intValue9 = tailSet7.first().intValue();
                                    if (intValue9 != i45) {
                                        gregorianCalendar.set(13, 0);
                                        gregorianCalendar.set(12, 0);
                                        gregorianCalendar.set(11, 0);
                                        gregorianCalendar.set(5, 1);
                                        gregorianCalendar.set(2, 0);
                                        gregorianCalendar.set(1, intValue9);
                                        i20 = 0;
                                    } else {
                                        gregorianCalendar.set(1, intValue9);
                                        i20 = 0;
                                        z9 = true;
                                    }
                                }
                            }
                            gregorianCalendar.set(i10, i28);
                        }
                        i11 = 5;
                        i10 = 2;
                        gregorianCalendar.set(i11, i27);
                        int i3422 = gregorianCalendar.get(i10) + 1;
                        i14 = gregorianCalendar.get(1);
                        if (i14 > f5920x) {
                        }
                    }
                }
            }
            i20 = 0;
        }
        return gregorianCalendar.getTime();
    }

    public TimeZone t() {
        if (this.f5922f == null) {
            this.f5922f = TimeZone.getDefault();
        }
        return this.f5922f;
    }

    public String toString() {
        return this.f5921e;
    }

    protected b u(int i10, String str, int i11) {
        char charAt = str.charAt(i11);
        StringBuilder sb = new StringBuilder(String.valueOf(i10));
        while (charAt >= '0' && charAt <= '9') {
            sb.append(charAt);
            i11++;
            if (i11 >= str.length()) {
                break;
            }
            charAt = str.charAt(i11);
        }
        b bVar = new b();
        if (i11 >= str.length()) {
            i11++;
        }
        bVar.f5937b = i11;
        bVar.f5936a = Integer.parseInt(sb.toString());
        return bVar;
    }

    protected boolean v(int i10) {
        return (i10 % 4 == 0 && i10 % 100 != 0) || i10 % 400 == 0;
    }

    protected void x(Calendar calendar, int i10) {
        calendar.set(11, i10);
        if (calendar.get(11) == i10 || i10 == 24) {
            return;
        }
        calendar.set(11, i10 + 1);
    }

    public void y(TimeZone timeZone) {
        this.f5922f = timeZone;
    }

    protected int z(int i10, String str) {
        while (i10 < str.length() && (str.charAt(i10) == ' ' || str.charAt(i10) == '\t')) {
            i10++;
        }
        return i10;
    }
}
