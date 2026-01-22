package h6;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Log;
import android.webkit.MimeTypeMap;
import h8.d;
import h8.n;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Date;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.k;
import p7.v;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f9613a = new a();

    private a() {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String b(Context context, Uri uri, String str, String[] strArr) {
        File file;
        InputStream openInputStream;
        boolean p10;
        boolean p11;
        String str2;
        Cursor cursor = null;
        if (uri.getAuthority() != null) {
            try {
                Cursor query = context.getContentResolver().query(uri, new String[]{"_display_name"}, str, strArr, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            String string = query.getString(query.getColumnIndexOrThrow("_display_name"));
                            Log.i("FileDirectory", "File name: " + string);
                            file = new File(context.getCacheDir(), string);
                            if (query != null) {
                                query.close();
                            }
                            if (file == null) {
                                String type = context.getContentResolver().getType(uri);
                                String str3 = type == null ? "" : type;
                                p10 = n.p(str3, "image", false, 2, null);
                                if (p10) {
                                    str2 = "IMG";
                                } else {
                                    p11 = n.p(str3, "video", false, 2, null);
                                    str2 = p11 ? "VID" : "FILE";
                                }
                                String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(type);
                                file = new File(context.getCacheDir(), str2 + '_' + new Date().getTime() + '.' + extensionFromMimeType);
                            }
                            openInputStream = context.getContentResolver().openInputStream(uri);
                            if (openInputStream != null) {
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                    w7.a.b(openInputStream, fileOutputStream, 0, 2, null);
                                    w7.b.a(fileOutputStream, null);
                                    w7.b.a(openInputStream, null);
                                } finally {
                                }
                            }
                            return file.getPath();
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = query;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                file = null;
                if (query != null) {
                }
                if (file == null) {
                }
                openInputStream = context.getContentResolver().openInputStream(uri);
                if (openInputStream != null) {
                }
                return file.getPath();
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            try {
                Cursor query2 = context.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
                if (query2 != null) {
                    try {
                        if (query2.moveToFirst()) {
                            String string2 = query2.getString(query2.getColumnIndexOrThrow("_data"));
                            query2.close();
                            return string2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cursor = query2;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (query2 != null) {
                    query2.close();
                }
                return null;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    public final String a(Context context, Uri uri) {
        boolean j10;
        List d10;
        Uri uri2;
        boolean z9;
        List d11;
        String[] strArr;
        boolean j11;
        boolean z10;
        k.e(context, "context");
        k.e(uri, "uri");
        if (!DocumentsContract.isDocumentUri(context, uri)) {
            j10 = n.j("content", uri.getScheme(), true);
            if (j10) {
                return b(context, uri, null, null);
            }
        } else if (d(uri)) {
            String documentId = DocumentsContract.getDocumentId(uri);
            k.b(documentId);
            List<String> a10 = new d(":").a(documentId, 0);
            if (!a10.isEmpty()) {
                ListIterator<String> listIterator = a10.listIterator(a10.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() == 0) {
                        z10 = true;
                        continue;
                    } else {
                        z10 = false;
                        continue;
                    }
                    if (!z10) {
                        d11 = v.C(a10, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            }
            d11 = p7.n.d();
            j11 = n.j("primary", ((String[]) d11.toArray(new String[0]))[0], true);
            if (j11) {
                return Environment.getExternalStorageDirectory().toString() + '/' + strArr[1];
            }
            return b(context, uri, null, null);
        } else if (c(uri)) {
            try {
                String documentId2 = DocumentsContract.getDocumentId(uri);
                Uri parse = Uri.parse("content://downloads/public_downloads");
                Long valueOf = Long.valueOf(documentId2);
                k.d(valueOf, "valueOf(...)");
                Uri withAppendedId = ContentUris.withAppendedId(parse, valueOf.longValue());
                k.d(withAppendedId, "withAppendedId(...)");
                return b(context, withAppendedId, null, null);
            } catch (Exception unused) {
                return b(context, uri, null, null);
            }
        } else if (e(uri)) {
            String documentId3 = DocumentsContract.getDocumentId(uri);
            k.b(documentId3);
            List<String> a11 = new d(":").a(documentId3, 0);
            if (!a11.isEmpty()) {
                ListIterator<String> listIterator2 = a11.listIterator(a11.size());
                while (listIterator2.hasPrevious()) {
                    if (listIterator2.previous().length() == 0) {
                        z9 = true;
                        continue;
                    } else {
                        z9 = false;
                        continue;
                    }
                    if (!z9) {
                        d10 = v.C(a11, listIterator2.nextIndex() + 1);
                        break;
                    }
                }
            }
            d10 = p7.n.d();
            String[] strArr2 = (String[]) d10.toArray(new String[0]);
            String str = strArr2[0];
            int hashCode = str.hashCode();
            if (hashCode == 93166550) {
                if (str.equals("audio")) {
                    uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }
                uri2 = null;
            } else if (hashCode != 100313435) {
                if (hashCode == 112202875 && str.equals("video")) {
                    uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                }
                uri2 = null;
            } else {
                if (str.equals("image")) {
                    uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                }
                uri2 = null;
            }
            if (uri2 == null) {
                return null;
            }
            return b(context, uri2, "_id=?", new String[]{strArr2[1]});
        }
        return uri.getPath();
    }

    public final boolean c(Uri uri) {
        k.e(uri, "uri");
        return k.a("com.android.providers.downloads.documents", uri.getAuthority());
    }

    public final boolean d(Uri uri) {
        k.e(uri, "uri");
        return k.a("com.android.externalstorage.documents", uri.getAuthority());
    }

    public final boolean e(Uri uri) {
        k.e(uri, "uri");
        return k.a("com.android.providers.media.documents", uri.getAuthority());
    }
}
