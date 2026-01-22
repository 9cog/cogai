.class public abstract Lf3/j;
.super Lm3/b;
.source "SourceFile"

# interfaces
.implements Lf3/k;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallStatusListener"

    invoke-direct {p0, v0}, Lm3/b;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method protected final G1(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 0

    const/4 p3, 0x1

    if-ne p1, p3, :cond_0

    sget-object p1, Le3/h;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lm3/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Le3/h;

    invoke-static {p2}, Lm3/c;->b(Landroid/os/Parcel;)V

    invoke-interface {p0, p1}, Lf3/k;->U(Le3/h;)V

    return p3

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
