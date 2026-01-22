package j$.desugar.sun.nio.fs;

import j$.util.Objects;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.PatternSyntaxException;
/* loaded from: classes2.dex */
public abstract class g {
    public static /* synthetic */ String a(Collection collection) {
        StringBuilder sb = new StringBuilder();
        Iterator it = collection.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb.append((CharSequence) "/");
            }
        }
        return sb.toString();
    }

    public static /* synthetic */ List b(Object[] objArr) {
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(Objects.requireNonNull(obj));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static /* synthetic */ Set c(Object[] objArr) {
        HashSet hashSet = new HashSet(objArr.length);
        for (Object obj : objArr) {
            if (!hashSet.add(Objects.requireNonNull(obj))) {
                throw new IllegalArgumentException("duplicate element: " + obj);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static char d(String str, int i) {
        if (i < str.length()) {
            return str.charAt(i);
        }
        return (char) 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00f1, code lost:
        r3 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0106, code lost:
        if (r7 != ']') goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0108, code lost:
        r1.append("]]");
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0117, code lost:
        throw new java.util.regex.PatternSyntaxException("Missing ']", r16, r3 - 1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String e(String str) {
        int i;
        StringBuilder sb = new StringBuilder("^");
        int i2 = 0;
        while (true) {
            boolean z = false;
            while (i2 < str.length()) {
                i = i2 + 1;
                char charAt = str.charAt(i2);
                if (charAt != '*') {
                    if (charAt != ',') {
                        char c = '/';
                        if (charAt != '/') {
                            if (charAt != '?') {
                                if (charAt != '{') {
                                    if (charAt != '}') {
                                        if (charAt != '[') {
                                            if (charAt != '\\') {
                                                if (".^$+{[]|()".indexOf(charAt) != -1) {
                                                    sb.append('\\');
                                                }
                                                sb.append(charAt);
                                            } else if (i != str.length()) {
                                                i2 += 2;
                                                char charAt2 = str.charAt(i);
                                                if ("\\*?[{".indexOf(charAt2) != -1 || ".^$+{[]|()".indexOf(charAt2) != -1) {
                                                    sb.append('\\');
                                                }
                                                sb.append(charAt2);
                                            } else {
                                                throw new PatternSyntaxException("No character to escape", str, i2);
                                            }
                                        } else {
                                            sb.append("[[^/]&&[");
                                            if (d(str, i) == '^') {
                                                sb.append("\\^");
                                                i2 += 2;
                                            } else {
                                                if (d(str, i) == '!') {
                                                    sb.append('^');
                                                    i = i2 + 2;
                                                }
                                                if (d(str, i) == '-') {
                                                    sb.append('-');
                                                    i2 = i + 1;
                                                } else {
                                                    i2 = i;
                                                }
                                            }
                                            boolean z2 = false;
                                            char c2 = 0;
                                            while (true) {
                                                if (i2 >= str.length()) {
                                                    break;
                                                }
                                                int i3 = i2 + 1;
                                                char charAt3 = str.charAt(i2);
                                                if (charAt3 == ']') {
                                                    i2 = i3;
                                                    charAt = charAt3;
                                                    break;
                                                } else if (charAt3 != c) {
                                                    if (charAt3 == '\\' || charAt3 == '[' || (charAt3 == '&' && d(str, i3) == '&')) {
                                                        sb.append('\\');
                                                    }
                                                    sb.append(charAt3);
                                                    if (charAt3 == '-') {
                                                        if (z2) {
                                                            int i4 = i2 + 2;
                                                            charAt = d(str, i3);
                                                            if (charAt == 0 || charAt == ']') {
                                                                break;
                                                            } else if (charAt >= c2) {
                                                                sb.append(charAt);
                                                                i2 = i4;
                                                                z2 = false;
                                                            } else {
                                                                throw new PatternSyntaxException("Invalid range", str, i2 - 1);
                                                            }
                                                        } else {
                                                            throw new PatternSyntaxException("Invalid range", str, i2);
                                                        }
                                                    } else {
                                                        i2 = i3;
                                                        charAt = charAt3;
                                                        c2 = charAt;
                                                        z2 = true;
                                                    }
                                                    c = '/';
                                                } else {
                                                    throw new PatternSyntaxException("Explicit 'name separator' in class", str, i2);
                                                }
                                            }
                                        }
                                    } else if (z) {
                                        break;
                                    } else {
                                        sb.append('}');
                                    }
                                } else if (!z) {
                                    sb.append("(?:(?:");
                                    i2 = i;
                                    z = true;
                                } else {
                                    throw new PatternSyntaxException("Cannot nest groups", str, i2);
                                }
                            } else {
                                sb.append("[^/]");
                            }
                        } else {
                            sb.append(charAt);
                        }
                    } else if (z) {
                        sb.append(")|(?:");
                    } else {
                        sb.append(',');
                    }
                    i2 = i;
                } else if (d(str, i) == '*') {
                    sb.append(".*");
                    i2 += 2;
                } else {
                    sb.append("[^/]*");
                    i2 = i;
                }
            }
            if (!z) {
                sb.append('$');
                return sb.toString();
            }
            throw new PatternSyntaxException("Missing '}", str, i2 - 1);
            sb.append("))");
            i2 = i;
        }
    }

    public static FileChannel f(FileChannel fileChannel) {
        return e.p(fileChannel);
    }
}
