package defpackage;

import java.nio.charset.Charset;
/* compiled from: PG */
/* renamed from: oin  reason: default package */
/* loaded from: classes.dex */
public final class oin {
    public static final Charset a;

    static {
        Charset forName = Charset.forName("UTF-8");
        ogo.d(forName, "forName(...)");
        a = forName;
        ogo.d(Charset.forName("UTF-16"), "forName(...)");
        ogo.d(Charset.forName("UTF-16BE"), "forName(...)");
        ogo.d(Charset.forName("UTF-16LE"), "forName(...)");
        ogo.d(Charset.forName("US-ASCII"), "forName(...)");
        ogo.d(Charset.forName("ISO-8859-1"), "forName(...)");
    }
}
