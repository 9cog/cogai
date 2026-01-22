.class public abstract Lf3/g;
.super Lm3/b;
.source "SourceFile"

# interfaces
.implements Lf3/h;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks"

    invoke-direct {p0, v0}, Lm3/b;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method protected final G1(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 0

    const/4 p3, 0x1

    if-eq p1, p3, :cond_3

    const/4 p4, 0x2

    if-eq p1, p4, :cond_2

    const/4 p4, 0x3

    if-eq p1, p4, :cond_1

    const/4 p4, 0x4

    if-eq p1, p4, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lm3/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/common/api/Status;

    invoke-static {p2}, Lm3/c;->b(Landroid/os/Parcel;)V

    invoke-interface {p0, p1}, Lf3/h;->j1(Lcom/google/android/gms/common/api/Status;)V

    goto :goto_0

    :cond_1
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lm3/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/common/api/Status;

    sget-object p4, Le3/e;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p4}, Lm3/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p4

    check-cast p4, Le3/e;

    invoke-static {p2}, Lm3/c;->b(Landroid/os/Parcel;)V

    invoke-interface {p0, p1, p4}, Lf3/h;->r1(Lcom/google/android/gms/common/api/Status;Le3/e;)V

    goto :goto_0

    :cond_2
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lm3/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/common/api/Status;

    sget-object p4, Le3/g;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p4}, Lm3/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p4

    check-cast p4, Le3/g;

    invoke-static {p2}, Lm3/c;->b(Landroid/os/Parcel;)V

    invoke-interface {p0, p1, p4}, Lf3/h;->S(Lcom/google/android/gms/common/api/Status;Le3/g;)V

    goto :goto_0

    :cond_3
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lm3/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/common/api/Status;

    sget-object p4, Le3/b;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p4}, Lm3/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p4

    check-cast p4, Le3/b;

    invoke-static {p2}, Lm3/c;->b(Landroid/os/Parcel;)V

    invoke-interface {p0, p1, p4}, Lf3/h;->m(Lcom/google/android/gms/common/api/Status;Le3/b;)V

    :goto_0
    return p3
.end method
