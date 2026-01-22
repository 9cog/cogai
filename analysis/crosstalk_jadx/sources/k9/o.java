package k9;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.Objects;
/* loaded from: classes.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    protected static o f11442a;

    protected o() {
    }

    public static o c() {
        if (f11442a == null) {
            f11442a = new o();
        }
        return f11442a;
    }

    public String a(String str) {
        if (str == null) {
            str = "";
        }
        try {
            byte[] bytes = str.replaceAll("\\W+", "").getBytes(StandardCharsets.UTF_8);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bytes);
            return String.format("%032x", new BigInteger(1, messageDigest.digest()));
        } catch (Exception unused) {
            return str;
        }
    }

    public <T extends Enum<T>> T b(Class<T> cls, String str) {
        if (cls == null || str == null) {
            return null;
        }
        try {
            return (T) Enum.valueOf(cls, str.trim());
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public String d(String str, String str2) {
        return e(str).booleanValue() ? str2 : str;
    }

    public Boolean e(String str) {
        return Boolean.valueOf(str == null || str.trim().isEmpty());
    }

    public String f(Iterator<?> it, String str) {
        if (it == null) {
            return null;
        }
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                StringBuilder sb = new StringBuilder((int) RecognitionOptions.QR_CODE);
                if (next != null) {
                    sb.append(next);
                }
                while (it.hasNext()) {
                    if (str != null) {
                        sb.append(str);
                    }
                    Object next2 = it.next();
                    if (next2 != null) {
                        sb.append(next2);
                    }
                }
                return sb.toString();
            }
            return Objects.toString(next, "");
        }
        return "";
    }
}
