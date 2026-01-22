package defpackage;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: otj  reason: default package */
/* loaded from: classes.dex */
public final class otj {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String b;
    public final String c;
    public final int d;
    public final boolean e;
    private final String f;
    private final String g;
    private final List h;
    private final String i;
    private final String j;

    public otj(String str, String str2, String str3, String str4, int i, List list, String str5, String str6) {
        ogo.e(str2, "username");
        ogo.e(str3, "password");
        this.b = str;
        this.f = str2;
        this.g = str3;
        this.c = str4;
        this.d = i;
        this.h = list;
        this.i = str5;
        this.j = str6;
        this.e = ogo.i(str, "https");
    }

    public final String a() {
        if (this.g.length() == 0) {
            return "";
        }
        String str = this.j;
        String substring = str.substring(ogy.E(this.j, ':', this.b.length() + 3, 4) + 1, ogy.E(str, '@', 0, 6));
        ogo.d(substring, "substring(...)");
        return substring;
    }

    public final String b() {
        int length = this.b.length();
        String str = this.j;
        int E = ogy.E(str, '/', length + 3, 4);
        String substring = this.j.substring(E, oty.b(str, "?#", E, str.length()));
        ogo.d(substring, "substring(...)");
        return substring;
    }

    public final String c() {
        if (this.h == null) {
            return null;
        }
        int E = ogy.E(this.j, '?', 0, 6) + 1;
        String str = this.j;
        String substring = str.substring(E, oty.a(str, '#', E, str.length()));
        ogo.d(substring, "substring(...)");
        return substring;
    }

    public final String d() {
        if (this.f.length() == 0) {
            return "";
        }
        String str = this.b;
        String str2 = this.j;
        int length = str.length() + 3;
        String substring = str2.substring(length, oty.b(str2, ":@", length, str2.length()));
        ogo.d(substring, "substring(...)");
        return substring;
    }

    public final String e() {
        oti i = i("/...");
        ogo.b(i);
        i.b = nxl.O("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
        i.c = nxl.O("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
        return i.a().j;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof otj) && ogo.i(((otj) obj).j, this.j)) {
            return true;
        }
        return false;
    }

    public final URI f() {
        String substring;
        String str;
        String str2;
        oti otiVar = new oti();
        otiVar.a = this.b;
        String d = d();
        ogo.e(d, "<set-?>");
        otiVar.b = d;
        String a2 = a();
        ogo.e(a2, "<set-?>");
        otiVar.c = a2;
        otiVar.d = this.c;
        int i = this.d;
        if (i == nxl.L(this.b)) {
            i = -1;
        }
        otiVar.e = i;
        otiVar.f.clear();
        otiVar.f.addAll(h());
        otiVar.b(c());
        String str3 = null;
        if (this.i == null) {
            substring = null;
        } else {
            substring = this.j.substring(ogy.E(this.j, '#', 0, 6) + 1);
            ogo.d(substring, "substring(...)");
        }
        otiVar.h = substring;
        String str4 = otiVar.d;
        if (str4 != null) {
            str = new oir("[\"<>^`{|}]").b(str4);
        } else {
            str = null;
        }
        otiVar.d = str;
        int size = otiVar.f.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list = otiVar.f;
            list.set(i2, nxl.O((String) list.get(i2), 0, 0, "[]", true, true, false, false, 227));
        }
        List list2 = otiVar.g;
        if (list2 != null) {
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                String str5 = (String) list2.get(i3);
                if (str5 != null) {
                    str2 = nxl.O(str5, 0, 0, "\\^`{|}", true, true, true, false, 195);
                } else {
                    str2 = null;
                }
                list2.set(i3, str2);
            }
        }
        String str6 = otiVar.h;
        if (str6 != null) {
            str3 = nxl.O(str6, 0, 0, " \"#<>\\^`{|}", true, true, false, true, 163);
        }
        otiVar.h = str3;
        String otiVar2 = otiVar.toString();
        try {
            return new URI(otiVar2);
        } catch (URISyntaxException e) {
            try {
                return URI.create(new oir("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").b(otiVar2));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final URL g() {
        try {
            return new URL(this.j);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public final List h() {
        int length = this.b.length();
        String str = this.j;
        int E = ogy.E(str, '/', length + 3, 4);
        int b = oty.b(str, "?#", E, str.length());
        ArrayList arrayList = new ArrayList();
        while (E < b) {
            int i = E + 1;
            int a2 = oty.a(this.j, '/', i, b);
            String substring = this.j.substring(i, a2);
            ogo.d(substring, "substring(...)");
            arrayList.add(substring);
            E = a2;
        }
        return arrayList;
    }

    public final int hashCode() {
        return this.j.hashCode();
    }

    public final oti i(String str) {
        try {
            oti otiVar = new oti();
            otiVar.c(this, str);
            return otiVar;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final String toString() {
        return this.j;
    }
}
