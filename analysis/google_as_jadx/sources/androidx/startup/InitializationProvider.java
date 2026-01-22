package androidx.startup;

import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Trace;
import com.google.android.as.R;
import java.util.HashSet;
/* compiled from: PG */
/* loaded from: classes.dex */
public class InitializationProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context context = getContext();
        if (context != null) {
            if (context.getApplicationContext() != null) {
                if (aki.a == null) {
                    synchronized (aki.b) {
                        if (aki.a == null) {
                            aki.a = new aki(context);
                        }
                    }
                }
                Class<?> cls = getClass();
                aki akiVar = aki.a;
                try {
                    try {
                        wr.l("Startup");
                        Bundle bundle = akiVar.e.getPackageManager().getProviderInfo(new ComponentName(akiVar.e, cls), 128).metaData;
                        String string = akiVar.e.getString(R.string.androidx_startup);
                        if (bundle != null) {
                            try {
                                HashSet hashSet = new HashSet();
                                for (String str : bundle.keySet()) {
                                    if (string.equals(bundle.getString(str, null))) {
                                        Class<?> cls2 = Class.forName(str);
                                        if (akj.class.isAssignableFrom(cls2)) {
                                            akiVar.d.add(cls2);
                                        }
                                    }
                                }
                                for (Class cls3 : akiVar.d) {
                                    akiVar.a(cls3, hashSet);
                                }
                            } catch (ClassNotFoundException e) {
                                throw new akk(e);
                            }
                        }
                        return true;
                    } catch (PackageManager.NameNotFoundException e2) {
                        throw new akk(e2);
                    }
                } finally {
                    Trace.endSection();
                }
            }
            return true;
        }
        throw new akk();
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }
}
