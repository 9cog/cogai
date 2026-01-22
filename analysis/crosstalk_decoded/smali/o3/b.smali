.class public abstract Lo3/b;
.super Lo3/d;
.source "SourceFile"

# interfaces
.implements Lo3/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.location.internal.ISettingsCallbacks"

    invoke-direct {p0, v0}, Lo3/d;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method protected final g(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 0

    const/4 p3, 0x1

    if-ne p1, p3, :cond_0

    sget-object p1, Lt3/i;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lo3/n;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lt3/i;

    invoke-static {p2}, Lo3/n;->d(Landroid/os/Parcel;)V

    invoke-interface {p0, p1}, Lo3/c;->N(Lt3/i;)V

    return p3

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
