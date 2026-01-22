package defpackage;

import android.content.Context;
import android.net.Uri;
import android.system.ErrnoException;
import android.system.Os;
import java.io.IOException;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: igo  reason: default package */
/* loaded from: classes.dex */
public final class igo {
    public static Uri a(Context context, Uri uri) {
        try {
            String readlink = Os.readlink(jro.e(uri, context).getAbsolutePath());
            if (readlink != null) {
                Pattern pattern = jxl.a;
                jxk jxkVar = new jxk(context);
                jxkVar.b(readlink);
                return jxkVar.a();
            }
            throw new IOException("Unable to read symlink");
        } catch (ErrnoException | jxw e) {
            throw new IOException("Unable to read symlink", e);
        }
    }

    public static void b(Context context, Uri uri, Uri uri2) {
        try {
            Os.symlink(jro.e(uri2, context).getAbsolutePath(), jro.e(uri, context).getAbsolutePath());
        } catch (ErrnoException | jxw e) {
            throw new IOException("Unable to create symlink", e);
        }
    }
}
