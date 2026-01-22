package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: lqn  reason: default package */
/* loaded from: classes.dex */
public abstract class lqn {
    private static String a = "lqw";
    private static String b = "com.google.common.flogger.backend.google.GooglePlatform";
    private static String c = "com.google.common.flogger.backend.system.DefaultPlatform";
    private static final String[] d = {"lqw", "com.google.common.flogger.backend.google.GooglePlatform", "com.google.common.flogger.backend.system.DefaultPlatform"};

    public static int a() {
        return lrz.a().a;
    }

    public static long b() {
        return lql.a.c();
    }

    public static lpp d(String str) {
        return lql.a.e(str);
    }

    public static lpt f() {
        return i().a();
    }

    public static lqm g() {
        return lql.a.h();
    }

    public static lre i() {
        return lql.a.j();
    }

    public static lrm k() {
        return i().b();
    }

    public static String l() {
        return lql.a.m();
    }

    public static boolean n(String str, Level level, boolean z) {
        i().c(str, level, z);
        return false;
    }

    protected long c() {
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }

    protected abstract lpp e(String str);

    protected abstract lqm h();

    protected lre j() {
        return lrg.a;
    }

    protected abstract String m();
}
