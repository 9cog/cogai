package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.util.function.Function$CC;
import j$.util.stream.Collector;
import java.io.File;
import java.io.IOException;
import java.util.Comparator;
import java.util.SortedSet;
import java.util.function.Function;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: lre  reason: default package */
/* loaded from: classes.dex */
public class lre {
    public static int d(Level level) {
        int intValue = level.intValue();
        if (intValue >= Level.SEVERE.intValue()) {
            return 6;
        }
        if (intValue >= Level.WARNING.intValue()) {
            return 5;
        }
        if (intValue >= Level.INFO.intValue()) {
            return 4;
        }
        if (intValue >= Level.FINE.intValue()) {
            return 3;
        }
        return 2;
    }

    public static String e(String str) {
        if (str.length() > 23) {
            int i = -1;
            for (int length = str.length() - 1; length >= 0; length--) {
                char charAt = str.charAt(length);
                if (charAt == '.' || charAt == '$') {
                    i = length;
                    break;
                }
            }
            str = str.substring(i + 1);
        }
        String concat = "".concat(String.valueOf(str));
        return concat.substring(0, Math.min(concat.length(), 23));
    }

    public static /* synthetic */ boolean f(int i, lok lokVar, StringBuilder sb) {
        if (i - 1 != 0 || lokVar == lok.a) {
            return false;
        }
        sb.append(lokVar.b());
        sb.append('.');
        sb.append(lokVar.d());
        sb.append(':');
        sb.append(lokVar.a());
        return true;
    }

    public static boolean g(Comparator comparator, Iterable iterable) {
        Comparator comparator2;
        hgz.at(comparator);
        hgz.at(iterable);
        if (iterable instanceof SortedSet) {
            comparator2 = ((SortedSet) iterable).comparator();
            if (comparator2 == null) {
                comparator2 = llr.a;
            }
        } else if (iterable instanceof lna) {
            comparator2 = ((lna) iterable).comparator();
        } else {
            return false;
        }
        return comparator.equals(comparator2);
    }

    public static Collector h(Function function) {
        return led.a(function, Function$CC.identity());
    }

    public static void i(File file) {
        hgz.at(file);
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (parentFile.isDirectory()) {
                return;
            }
            throw new IOException("Unable to create parent directories of ".concat(String.valueOf(String.valueOf(file))));
        }
    }

    public static void j(boolean z, String str) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(str);
    }

    public static void k(boolean z, String str) {
        if (z) {
            return;
        }
        throw new IllegalStateException(str);
    }

    public static boolean l(char c) {
        if (c >= 'a' && c <= 'z') {
            return true;
        }
        if (c >= 'A' && c <= 'Z') {
            return true;
        }
        return false;
    }

    public static void m(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new NullPointerException(str.concat(" must not be null"));
    }

    public static int n(int i) {
        if (i != 1) {
            return i - 2;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static int o(int i) {
        switch (i) {
            case 0:
                return 2;
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 5;
            case 4:
                return 6;
            case Barcode.PRODUCT /* 5 */:
                return 7;
            case Barcode.SMS /* 6 */:
                return 8;
            case Barcode.TEXT /* 7 */:
                return 9;
            case 8:
                return 10;
            case Barcode.WIFI /* 9 */:
                return 11;
            case Barcode.GEO /* 10 */:
                return 12;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return 13;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return 14;
            case Barcode.BOARDING_PASS /* 13 */:
                return 15;
            case 14:
                return 16;
            case 15:
                return 17;
            case 16:
                return 18;
            case 17:
                return 19;
            case 18:
                return 20;
            case 19:
                return 21;
            case 20:
                return 22;
            case 21:
                return 23;
            case 22:
                return 24;
            default:
                return 0;
        }
    }

    public static int p(int i) {
        if (i != 1) {
            return i - 2;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static int q(int i) {
        if (i == 0) {
            return 2;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 200) {
                    if (i != 4000) {
                        switch (i) {
                            case 100:
                                return 102;
                            case 101:
                                return 103;
                            case 102:
                                return 104;
                            case 103:
                                return 105;
                            case 104:
                                return 106;
                            case 105:
                                return 107;
                            case 106:
                                return 108;
                            case 107:
                                return 109;
                            case 108:
                                return 110;
                            case 109:
                                return 111;
                            case 110:
                                return 112;
                            case 111:
                                return 113;
                            default:
                                switch (i) {
                                    case 300:
                                        return 302;
                                    case 301:
                                        return 303;
                                    case 302:
                                        return 304;
                                    case 303:
                                        return 305;
                                    case 304:
                                        return 306;
                                    case 305:
                                        return 307;
                                    case 306:
                                        return 308;
                                    case 307:
                                        return 309;
                                    case 308:
                                        return 310;
                                    case 309:
                                        return 311;
                                    case 310:
                                        return 312;
                                    case 311:
                                        return 313;
                                    case 312:
                                        return 314;
                                    case 313:
                                        return 315;
                                    case 314:
                                        return 316;
                                    case 315:
                                        return 317;
                                    case 316:
                                        return 318;
                                    case 317:
                                        return 319;
                                    case 318:
                                        return 320;
                                    case 319:
                                        return 321;
                                    case 320:
                                        return 322;
                                    case 321:
                                        return 323;
                                    case 322:
                                        return 324;
                                    case 323:
                                        return 325;
                                    case 324:
                                        return 326;
                                    case 325:
                                        return 327;
                                    case 326:
                                        return 328;
                                    case 327:
                                        return 329;
                                    case 328:
                                        return 330;
                                    case 329:
                                        return 331;
                                    case 330:
                                        return 332;
                                    case 331:
                                        return 333;
                                    default:
                                        switch (i) {
                                            case 400:
                                                return 402;
                                            case 401:
                                                return 403;
                                            case 402:
                                                return 404;
                                            case 403:
                                                return 405;
                                            case 404:
                                                return 406;
                                            default:
                                                switch (i) {
                                                    case 500:
                                                        return 502;
                                                    case 501:
                                                        return 503;
                                                    case 502:
                                                        return 504;
                                                    case 503:
                                                        return 505;
                                                    case 504:
                                                        return 506;
                                                    case 505:
                                                        return 507;
                                                    case 506:
                                                        return 508;
                                                    default:
                                                        switch (i) {
                                                            case 1000:
                                                                return 1002;
                                                            case 1001:
                                                                return 1003;
                                                            case 1002:
                                                                return 1004;
                                                            case 1003:
                                                                return 1005;
                                                            case 1004:
                                                                return 1006;
                                                            case 1005:
                                                                return 1007;
                                                            case 1006:
                                                                return 1008;
                                                            case 1007:
                                                                return 1009;
                                                            case 1008:
                                                                return 1010;
                                                            case 1009:
                                                                return 1011;
                                                            case 1010:
                                                                return 1012;
                                                            case 1011:
                                                                return 1013;
                                                            default:
                                                                switch (i) {
                                                                    case 2000:
                                                                        return 2002;
                                                                    case 2001:
                                                                        return 2003;
                                                                    case 2002:
                                                                        return 2004;
                                                                    case 2003:
                                                                        return 2005;
                                                                    case 2004:
                                                                        return 2006;
                                                                    case 2005:
                                                                        return 2007;
                                                                    case 2006:
                                                                        return 2008;
                                                                    case 2007:
                                                                        return 2009;
                                                                    case 2008:
                                                                        return 2010;
                                                                    case 2009:
                                                                        return 2011;
                                                                    case 2010:
                                                                        return 2012;
                                                                    case 2011:
                                                                        return 2013;
                                                                    case 2012:
                                                                        return 2014;
                                                                    case 2013:
                                                                        return 2015;
                                                                    case 2014:
                                                                        return 2016;
                                                                    default:
                                                                        switch (i) {
                                                                            case 3000:
                                                                                return 3002;
                                                                            case 3001:
                                                                                return 3003;
                                                                            case 3002:
                                                                                return 3004;
                                                                            case 3003:
                                                                                return 3005;
                                                                            case 3004:
                                                                                return 3006;
                                                                            default:
                                                                                switch (i) {
                                                                                    case 4100:
                                                                                        return 4102;
                                                                                    case 4101:
                                                                                        return 4103;
                                                                                    case 4102:
                                                                                        return 4104;
                                                                                    case 4103:
                                                                                        return 4105;
                                                                                    case 4104:
                                                                                        return 4106;
                                                                                    case 4105:
                                                                                        return 4107;
                                                                                    case 4106:
                                                                                        return 4108;
                                                                                    default:
                                                                                        return 0;
                                                                                }
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                    }
                    return 4002;
                }
                return 202;
            }
            return 4;
        }
        return 3;
    }

    public static int r(int i) {
        if (i != 1) {
            return i - 2;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static /* synthetic */ int s(int i) {
        switch (i) {
            case 0:
                return 2;
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 5;
            case 4:
                return 6;
            case Barcode.PRODUCT /* 5 */:
                return 7;
            case Barcode.SMS /* 6 */:
                return 8;
            case Barcode.TEXT /* 7 */:
                return 9;
            default:
                return 0;
        }
    }

    public static int t(int i) {
        if (i != 0) {
            switch (i) {
                case Barcode.SMS /* 6 */:
                    return 1;
                case Barcode.TEXT /* 7 */:
                    return 2;
                case 8:
                    return 3;
                case Barcode.WIFI /* 9 */:
                    return 4;
                case Barcode.GEO /* 10 */:
                    return 5;
                default:
                    return 0;
            }
        }
        return 6;
    }

    public static int u(int i) {
        if (i == 0) {
            return 4;
        }
        if (i != 3) {
            if (i != 4) {
                if (i == 5) {
                    return 3;
                }
                return 0;
            }
            return 2;
        }
        return 1;
    }

    public static int v(int i) {
        if (i == 0) {
            return 4;
        }
        if (i != 2) {
            if (i == 3) {
                return 2;
            }
            if (i == 4) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    public static int w(int i) {
        if (i != 0) {
            int i2 = 1;
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                    i2 = 3;
                    if (i != 3) {
                        return 0;
                    }
                }
            }
            return i2;
        }
        return 4;
    }

    public lpt a() {
        return lps.a;
    }

    public lrm b() {
        return lrm.b;
    }

    public void c(String str, Level level, boolean z) {
    }
}
