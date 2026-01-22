package me.leolin.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;
import o9.b;
/* loaded from: classes.dex */
public class a implements m9.a {

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f11845b = {"_id", "class"};

    /* renamed from: a  reason: collision with root package name */
    private DefaultBadger f11846a = new DefaultBadger();

    private ContentValues c(ComponentName componentName, int i10, boolean z9) {
        ContentValues contentValues = new ContentValues();
        if (z9) {
            contentValues.put("package", componentName.getPackageName());
            contentValues.put("class", componentName.getClassName());
        }
        contentValues.put("badgecount", Integer.valueOf(i10));
        return contentValues;
    }

    @Override // m9.a
    public List<String> a() {
        return Arrays.asList("com.sec.android.app.launcher", "com.sec.android.app.twlauncher");
    }

    @Override // m9.a
    public void b(Context context, ComponentName componentName, int i10) {
        DefaultBadger defaultBadger = this.f11846a;
        if (defaultBadger != null && defaultBadger.c(context)) {
            this.f11846a.b(context, componentName, i10);
            return;
        }
        Uri parse = Uri.parse("content://com.sec.badge/apps?notify=true");
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursor = null;
        try {
            cursor = contentResolver.query(parse, f11845b, "package=?", new String[]{componentName.getPackageName()}, null);
            if (cursor != null) {
                String className = componentName.getClassName();
                boolean z9 = false;
                while (cursor.moveToNext()) {
                    contentResolver.update(parse, c(componentName, i10, false), "_id=?", new String[]{String.valueOf(cursor.getInt(0))});
                    if (className.equals(cursor.getString(cursor.getColumnIndex("class")))) {
                        z9 = true;
                    }
                }
                if (!z9) {
                    contentResolver.insert(parse, c(componentName, i10, true));
                }
            }
        } finally {
            b.a(cursor);
        }
    }
}
