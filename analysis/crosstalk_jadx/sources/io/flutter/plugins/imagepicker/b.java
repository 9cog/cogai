package io.flutter.plugins.imagepicker;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.UUID;
/* loaded from: classes.dex */
class b {
    private static void a(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[RecognitionOptions.AZTEC];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                outputStream.flush();
                return;
            }
            outputStream.write(bArr, 0, read);
        }
    }

    private static String b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return lastIndexOf < 0 ? str : str.substring(0, lastIndexOf);
    }

    private static String c(Context context, Uri uri) {
        try {
            String extensionFromMimeType = uri.getScheme().equals("content") ? MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri)) : MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(new File(uri.getPath())).toString());
            if (extensionFromMimeType != null && !extensionFromMimeType.isEmpty()) {
                return "." + extensionFromMimeType;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private static String d(Context context, Uri uri) {
        Cursor f10 = f(context, uri);
        if (f10 != null) {
            try {
                if (f10.moveToFirst() && f10.getColumnCount() >= 1) {
                    String string = f10.getString(0);
                    f10.close();
                    return string;
                }
            } catch (Throwable th) {
                try {
                    f10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (f10 != null) {
            f10.close();
        }
        return null;
    }

    private static Cursor f(Context context, Uri uri) {
        return context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007e A[Catch: IOException | SecurityException -> 0x0098, TRY_ENTER, TRY_LEAVE, TryCatch #3 {IOException | SecurityException -> 0x0098, blocks: (B:3:0x0001, B:17:0x007e, B:4:0x0009, B:6:0x002a, B:9:0x0044, B:10:0x0051, B:13:0x0068, B:15:0x0079, B:24:0x008b, B:23:0x0088, B:12:0x0058), top: B:33:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String e(Context context, Uri uri) {
        StringBuilder sb;
        FileOutputStream fileOutputStream;
        try {
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            File file = new File(context.getCacheDir(), UUID.randomUUID().toString());
            file.mkdir();
            file.deleteOnExit();
            String d10 = d(context, uri);
            String c10 = c(context, uri);
            try {
                if (d10 != null) {
                    if (c10 != null) {
                        sb = new StringBuilder();
                        sb.append(b(d10));
                        sb.append(c10);
                    }
                    File file2 = new File(file, d10);
                    fileOutputStream = new FileOutputStream(file2);
                    a(openInputStream, fileOutputStream);
                    String path = file2.getPath();
                    fileOutputStream.close();
                    if (openInputStream != null) {
                        openInputStream.close();
                    }
                    return path;
                }
                r6.b.g("FileUtils", "Cannot get file name for " + uri);
                if (c10 == null) {
                    c10 = ".jpg";
                }
                sb = new StringBuilder();
                sb.append("image_picker");
                sb.append(c10);
                a(openInputStream, fileOutputStream);
                String path2 = file2.getPath();
                fileOutputStream.close();
                if (openInputStream != null) {
                }
                return path2;
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
            d10 = sb.toString();
            File file22 = new File(file, d10);
            fileOutputStream = new FileOutputStream(file22);
        } catch (IOException | SecurityException unused) {
            return null;
        }
    }
}
