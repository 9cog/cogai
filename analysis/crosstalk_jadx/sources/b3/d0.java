package b3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;
/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a  reason: collision with root package name */
    private static final l0.g f5571a = new l0.g();

    /* renamed from: b  reason: collision with root package name */
    private static Locale f5572b;

    public static String a(Context context) {
        String packageName = context.getPackageName();
        try {
            return j3.d.a(context).b(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    public static String b(Context context, int i10) {
        return context.getResources().getString(i10 != 1 ? i10 != 2 ? i10 != 3 ? 17039370 : x2.b.common_google_play_services_enable_button : x2.b.common_google_play_services_update_button : x2.b.common_google_play_services_install_button);
    }

    public static String c(Context context, int i10) {
        Resources resources = context.getResources();
        String a10 = a(context);
        if (i10 != 1) {
            if (i10 == 2) {
                return h3.e.c(context) ? resources.getString(x2.b.common_google_play_services_wear_update_text) : resources.getString(x2.b.common_google_play_services_update_text, a10);
            } else if (i10 != 3) {
                if (i10 != 5) {
                    if (i10 != 7) {
                        if (i10 != 9) {
                            if (i10 != 20) {
                                switch (i10) {
                                    case 16:
                                        return g(context, "common_google_play_services_api_unavailable_text", a10);
                                    case 17:
                                        return g(context, "common_google_play_services_sign_in_failed_text", a10);
                                    case 18:
                                        return resources.getString(x2.b.common_google_play_services_updating_text, a10);
                                    default:
                                        return resources.getString(y2.i.common_google_play_services_unknown_issue, a10);
                                }
                            }
                            return g(context, "common_google_play_services_restricted_profile_text", a10);
                        }
                        return resources.getString(x2.b.common_google_play_services_unsupported_text, a10);
                    }
                    return g(context, "common_google_play_services_network_error_text", a10);
                }
                return g(context, "common_google_play_services_invalid_account_text", a10);
            } else {
                return resources.getString(x2.b.common_google_play_services_enable_text, a10);
            }
        }
        return resources.getString(x2.b.common_google_play_services_install_text, a10);
    }

    public static String d(Context context, int i10) {
        return (i10 == 6 || i10 == 19) ? g(context, "common_google_play_services_resolution_required_text", a(context)) : c(context, i10);
    }

    public static String e(Context context, int i10) {
        String h10 = i10 == 6 ? h(context, "common_google_play_services_resolution_required_title") : f(context, i10);
        return h10 == null ? context.getResources().getString(x2.b.common_google_play_services_notification_ticker) : h10;
    }

    public static String f(Context context, int i10) {
        String str;
        Resources resources = context.getResources();
        switch (i10) {
            case 1:
                return resources.getString(x2.b.common_google_play_services_install_title);
            case 2:
                return resources.getString(x2.b.common_google_play_services_update_title);
            case 3:
                return resources.getString(x2.b.common_google_play_services_enable_title);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return h(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return h(context, "common_google_play_services_network_error_title");
            case 8:
                str = "Internal error occurred. Please see logs for detailed information";
                break;
            case 9:
                str = "Google Play services is invalid. Cannot recover.";
                break;
            case 10:
                str = "Developer error occurred. Please see logs for detailed information";
                break;
            case 11:
                str = "The application is not licensed to the user.";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                str = "Unexpected error code " + i10;
                break;
            case 16:
                str = "One of the API components you attempted to connect to is not available.";
                break;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return h(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return h(context, "common_google_play_services_restricted_profile_title");
        }
        Log.e("GoogleApiAvailability", str);
        return null;
    }

    private static String g(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String h10 = h(context, str);
        if (h10 == null) {
            h10 = resources.getString(y2.i.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, h10, str2);
    }

    private static String h(Context context, String str) {
        l0.g gVar = f5571a;
        synchronized (gVar) {
            Locale d10 = androidx.core.os.f.a(context.getResources().getConfiguration()).d(0);
            if (!d10.equals(f5572b)) {
                gVar.clear();
                f5572b = d10;
            }
            String str2 = (String) gVar.get(str);
            if (str2 != null) {
                return str2;
            }
            Resources c10 = y2.f.c(context);
            if (c10 == null) {
                return null;
            }
            int identifier = c10.getIdentifier(str, "string", "com.google.android.gms");
            if (identifier == 0) {
                Log.w("GoogleApiAvailability", "Missing resource: " + str);
                return null;
            }
            String string = c10.getString(identifier);
            if (!TextUtils.isEmpty(string)) {
                gVar.put(str, string);
                return string;
            }
            Log.w("GoogleApiAvailability", "Got empty resource: " + str);
            return null;
        }
    }
}
