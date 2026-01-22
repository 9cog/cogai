package android.support.v4.media;

import android.annotation.SuppressLint;
import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new a();

    /* renamed from: e  reason: collision with root package name */
    private final int f132e;

    /* renamed from: f  reason: collision with root package name */
    private final float f133f;

    /* renamed from: g  reason: collision with root package name */
    private Object f134g;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<RatingCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public RatingCompat createFromParcel(Parcel parcel) {
            return new RatingCompat(parcel.readInt(), parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public RatingCompat[] newArray(int i10) {
            return new RatingCompat[i10];
        }
    }

    /* loaded from: classes.dex */
    private static class b {
        static float a(Rating rating) {
            return rating.getPercentRating();
        }

        static int b(Rating rating) {
            return rating.getRatingStyle();
        }

        static float c(Rating rating) {
            return rating.getStarRating();
        }

        static boolean d(Rating rating) {
            return rating.hasHeart();
        }

        static boolean e(Rating rating) {
            return rating.isRated();
        }

        static boolean f(Rating rating) {
            return rating.isThumbUp();
        }

        static Rating g(boolean z9) {
            return Rating.newHeartRating(z9);
        }

        static Rating h(float f10) {
            return Rating.newPercentageRating(f10);
        }

        static Rating i(int i10, float f10) {
            return Rating.newStarRating(i10, f10);
        }

        static Rating j(boolean z9) {
            return Rating.newThumbRating(z9);
        }

        static Rating k(int i10) {
            return Rating.newUnratedRating(i10);
        }
    }

    RatingCompat(int i10, float f10) {
        this.f132e = i10;
        this.f133f = f10;
    }

    public static RatingCompat a(Object obj) {
        RatingCompat ratingCompat = null;
        if (obj != null) {
            Rating rating = (Rating) obj;
            int b10 = b.b(rating);
            if (b.e(rating)) {
                switch (b10) {
                    case 1:
                        ratingCompat = b(b.d(rating));
                        break;
                    case 2:
                        ratingCompat = e(b.f(rating));
                        break;
                    case 3:
                    case 4:
                    case 5:
                        ratingCompat = d(b10, b.c(rating));
                        break;
                    case 6:
                        ratingCompat = c(b.a(rating));
                        break;
                    default:
                        return null;
                }
            } else {
                ratingCompat = f(b10);
            }
            ratingCompat.f134g = obj;
        }
        return ratingCompat;
    }

    public static RatingCompat b(boolean z9) {
        return new RatingCompat(1, z9 ? 1.0f : 0.0f);
    }

    public static RatingCompat c(float f10) {
        if (f10 < 0.0f || f10 > 100.0f) {
            Log.e("Rating", "Invalid percentage-based rating value");
            return null;
        }
        return new RatingCompat(6, f10);
    }

    public static RatingCompat d(int i10, float f10) {
        float f11;
        String str;
        if (i10 == 3) {
            f11 = 3.0f;
        } else if (i10 == 4) {
            f11 = 4.0f;
        } else if (i10 != 5) {
            str = "Invalid rating style (" + i10 + ") for a star rating";
            Log.e("Rating", str);
            return null;
        } else {
            f11 = 5.0f;
        }
        if (f10 < 0.0f || f10 > f11) {
            str = "Trying to set out of range star-based rating";
            Log.e("Rating", str);
            return null;
        }
        return new RatingCompat(i10, f10);
    }

    public static RatingCompat e(boolean z9) {
        return new RatingCompat(2, z9 ? 1.0f : 0.0f);
    }

    public static RatingCompat f(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return new RatingCompat(i10, -1.0f);
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.f132e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Rating:style=");
        sb.append(this.f132e);
        sb.append(" rating=");
        float f10 = this.f133f;
        sb.append(f10 < 0.0f ? "unrated" : String.valueOf(f10));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f132e);
        parcel.writeFloat(this.f133f);
    }
}
