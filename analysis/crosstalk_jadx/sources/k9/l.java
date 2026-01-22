package k9;

import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    private static String f11435a = "MapUtils";

    public static <T> y4.c<T> a(Object obj, Class<T> cls) {
        if (obj == null) {
            return y4.c.a();
        }
        try {
            if (cls.isInstance(obj)) {
                return y4.c.c(cls.cast(obj));
            }
        } catch (Exception unused) {
            String str = f11435a;
            e9.a.a(str, "Argument is not a type of " + y4.c.class.getSimpleName());
        }
        return y4.c.a();
    }

    public static <T> y4.c<T> b(Map map, String str, Class<T> cls) {
        Object obj;
        char c10;
        TimeZone b10;
        if (c(map, str).booleanValue()) {
            return y4.c.a();
        }
        try {
            obj = map.get(str);
        } catch (Exception unused) {
            String str2 = f11435a;
            e9.a.a(str2, str + " is not a type of " + y4.c.class.getSimpleName());
        }
        if (cls == TimeZone.class) {
            if (obj != null && (obj instanceof String) && (b10 = p.a().b((String) obj)) != null) {
                return y4.c.b(cls.cast(b10));
            }
            return y4.c.a();
        } else if (cls == Calendar.class) {
            return obj == null ? y4.c.a() : y4.c.b(cls.cast(d.g().a((String) obj)));
        } else {
            char c11 = 0;
            if (Number.class.isAssignableFrom(cls)) {
                if (cls == Long.class && (obj instanceof String)) {
                    Matcher matcher = Pattern.compile("(0x|#)(\\w{2})?(\\w{6})", 2).matcher((String) obj);
                    if (matcher.find()) {
                        String group = matcher.group(2);
                        StringBuilder sb = new StringBuilder();
                        if (group == null) {
                            group = "FF";
                        }
                        sb.append(group);
                        sb.append(matcher.group(3));
                        String sb2 = sb.toString();
                        return y4.c.b(cls.cast(Long.valueOf(o.c().e(sb2).booleanValue() ? 0L : 0 + Long.parseLong(sb2, 16))));
                    }
                }
                if (obj instanceof Number) {
                    String lowerCase = cls.getSimpleName().toLowerCase();
                    switch (lowerCase.hashCode()) {
                        case -1325958191:
                            if (lowerCase.equals("double")) {
                                c10 = 1;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 3039496:
                            if (lowerCase.equals("byte")) {
                                c10 = 5;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 3327612:
                            if (lowerCase.equals("long")) {
                                c10 = 3;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 97526364:
                            if (lowerCase.equals("float")) {
                                c10 = 2;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 109413500:
                            if (lowerCase.equals("short")) {
                                c10 = 4;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1958052158:
                            if (lowerCase.equals("integer")) {
                                c10 = 0;
                                break;
                            }
                            c10 = 65535;
                            break;
                        default:
                            c10 = 65535;
                            break;
                    }
                    if (c10 == 0) {
                        obj = Integer.valueOf(((Number) obj).intValue());
                    } else if (c10 == 1) {
                        obj = Double.valueOf(((Number) obj).doubleValue());
                    } else if (c10 == 2) {
                        obj = Float.valueOf(((Number) obj).floatValue());
                    } else if (c10 == 3) {
                        obj = Long.valueOf(((Number) obj).longValue());
                    } else if (c10 == 4) {
                        obj = Short.valueOf(((Number) obj).shortValue());
                    } else if (c10 == 5) {
                        obj = Byte.valueOf(((Number) obj).byteValue());
                    }
                }
            }
            if (!(obj instanceof List) || !cls.isArray()) {
                if (cls.isInstance(obj)) {
                    return y4.c.b(cls.cast(obj));
                }
                return y4.c.a();
            }
            String lowerCase2 = cls.getSimpleName().toLowerCase();
            switch (lowerCase2.hashCode()) {
                case -1374008726:
                    if (lowerCase2.equals("byte[]")) {
                        c11 = 4;
                        break;
                    }
                    c11 = 65535;
                    break;
                case -1097129250:
                    if (lowerCase2.equals("long[]")) {
                        c11 = 1;
                        break;
                    }
                    c11 = 65535;
                    break;
                case -766441794:
                    if (lowerCase2.equals("float[]")) {
                        c11 = 5;
                        break;
                    }
                    c11 = 65535;
                    break;
                case 100361105:
                    if (lowerCase2.equals("int[]")) {
                        c11 = 3;
                        break;
                    }
                    c11 = 65535;
                    break;
                case 1359468275:
                    if (lowerCase2.equals("double[]")) {
                        break;
                    }
                    c11 = 65535;
                    break;
                case 2067161310:
                    if (lowerCase2.equals("short[]")) {
                        c11 = 2;
                        break;
                    }
                    c11 = 65535;
                    break;
                default:
                    c11 = 65535;
                    break;
            }
            if (c11 == 0) {
                obj = z4.b.g((List) obj);
            } else if (c11 == 1) {
                obj = z4.h.f((List) obj);
            } else if (c11 == 2) {
                obj = z4.i.f((List) obj);
            } else if (c11 == 3) {
                obj = z4.f.f((List) obj);
            } else if (c11 == 4) {
                obj = z4.a.f((List) obj);
            } else if (c11 == 5) {
                obj = z4.d.f((List) obj);
            }
            return y4.c.b(cls.cast(obj));
        }
    }

    public static Boolean c(Map map, String str) {
        if (map == null || map.isEmpty() || !map.containsKey(str)) {
            return Boolean.TRUE;
        }
        Object obj = map.get(str);
        return obj == null ? Boolean.TRUE : ((obj instanceof String) && ((String) obj).isEmpty()) ? Boolean.TRUE : ((obj instanceof Map) && ((Map) obj).isEmpty()) ? Boolean.TRUE : obj instanceof List ? Boolean.valueOf(((List) obj).isEmpty()) : Boolean.FALSE;
    }
}
