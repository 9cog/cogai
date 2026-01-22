package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: jxk  reason: default package */
/* loaded from: classes.dex */
public final class jxk {
    private final Context a;
    private final String b;
    private String c = "files";
    private String d = "common";
    private Account e = jxl.b;
    private String f = "";
    private final lgl g;

    public jxk(Context context) {
        boolean z;
        int i = lgq.d;
        this.g = new lgl();
        if (context != null) {
            z = true;
        } else {
            z = false;
        }
        hfc.B(z, "Context cannot be null", new Object[0]);
        this.a = context;
        this.b = context.getPackageName();
    }

    private final void f(String str) {
        hfc.B(jxl.d.contains(str), "The only supported locations are %s: %s", jxl.d, str);
        this.c = str;
    }

    public final Uri a() {
        return new Uri.Builder().scheme("android").authority(this.b).path("/" + this.c + "/" + this.d + "/" + jxi.b(this.e) + "/" + this.f).encodedFragment(jyf.a(this.g.f())).build();
    }

    public final void b(String str) {
        String substring;
        boolean z;
        File g = jro.g(this.a);
        String absolutePath = new File(g, "managed").getAbsolutePath();
        if (str.startsWith(absolutePath)) {
            f("managed");
            substring = str.substring(absolutePath.length());
        } else {
            String absolutePath2 = g.getAbsolutePath();
            if (str.startsWith(absolutePath2)) {
                f("files");
                substring = str.substring(absolutePath2.length());
            } else {
                String absolutePath3 = this.a.getCacheDir().getAbsolutePath();
                if (str.startsWith(absolutePath3)) {
                    f("cache");
                    substring = str.substring(absolutePath3.length());
                } else {
                    File externalFilesDir = this.a.getExternalFilesDir(null);
                    if (externalFilesDir != null) {
                        String absolutePath4 = externalFilesDir.getAbsolutePath();
                        if (str.startsWith(absolutePath4)) {
                            f("external");
                            substring = str.substring(absolutePath4.length());
                        }
                    }
                    File f = jro.f(this.a);
                    String absolutePath5 = new File(f, "files").getAbsolutePath();
                    if (str.startsWith(absolutePath5)) {
                        f("directboot-files");
                        substring = str.substring(absolutePath5.length());
                    } else {
                        String absolutePath6 = new File(f, "cache").getAbsolutePath();
                        if (str.startsWith(absolutePath6)) {
                            f("directboot-cache");
                            substring = str.substring(absolutePath6.length());
                        } else {
                            throw new IllegalArgumentException("Path must be in app-private files dir or external files dir: ".concat(String.valueOf(str)));
                        }
                    }
                }
            }
        }
        List asList = Arrays.asList(substring.split(File.separator));
        if (asList.size() >= 3) {
            z = true;
        } else {
            z = false;
        }
        hfc.B(z, "Path must be in module and account subdirectories: %s", str);
        c((String) asList.get(1));
        String str2 = (String) asList.get(2);
        if ("managed".equals(this.c) && !jxi.d(str2)) {
            try {
                Integer.parseInt(str2);
                hfc.B(false, "AccountManager cannot be null", new Object[0]);
                try {
                    throw null;
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalArgumentException(new jxw(e));
                } catch (ExecutionException e2) {
                    throw new IllegalArgumentException(new jxw(e2.getCause()));
                }
            } catch (NumberFormatException e3) {
                throw new IllegalArgumentException(e3);
            }
        }
        Account a = jxi.a(str2);
        jxi.b(a);
        this.e = a;
        d(substring.substring(this.d.length() + str2.length() + 2));
    }

    public final void c(String str) {
        hfc.B(jxl.a.matcher(str).matches(), "Module must match [a-z]+(_[a-z]+)*: %s", str);
        hfc.B(!jxl.c.contains(str), "Module name is reserved and cannot be used: %s", str);
        this.d = str;
    }

    public final void d(String str) {
        if (str.startsWith("/")) {
            str = str.substring(1);
        }
        Pattern pattern = jxl.a;
        this.f = str;
    }

    public final void e() {
        f("directboot-files");
    }
}
