.class public final Lq3/gj;
.super Lq3/a;
.source "SourceFile"


# direct methods
.method constructor <init>(Landroid/os/IBinder;)V
    .locals 1

    const-string v0, "com.google.mlkit.vision.barcode.aidls.IBarcodeScanner"

    invoke-direct {p0, p1, v0}, Lq3/a;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final G1(Lk3/a;Lq3/qj;)Ljava/util/List;
    .locals 1

    invoke-virtual {p0}, Lq3/a;->g()Landroid/os/Parcel;

    move-result-object v0

    invoke-static {v0, p1}, Lq3/o0;->b(Landroid/os/Parcel;Landroid/os/IInterface;)V

    invoke-static {v0, p2}, Lq3/o0;->a(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    const/4 p1, 0x3

    invoke-virtual {p0, p1, v0}, Lq3/a;->j(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object p1

    sget-object p2, Lq3/wi;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->createTypedArrayList(Landroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    move-result-object p2

    invoke-virtual {p1}, Landroid/os/Parcel;->recycle()V

    return-object p2
.end method

.method public final b()V
    .locals 2

    invoke-virtual {p0}, Lq3/a;->g()Landroid/os/Parcel;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p0, v1, v0}, Lq3/a;->l(ILandroid/os/Parcel;)V

    return-void
.end method

.method public final e()V
    .locals 2

    invoke-virtual {p0}, Lq3/a;->g()Landroid/os/Parcel;

    move-result-object v0

    const/4 v1, 0x2

    invoke-virtual {p0, v1, v0}, Lq3/a;->l(ILandroid/os/Parcel;)V

    return-void
.end method
