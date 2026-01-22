.class public final Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final e:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w;

.field private final f:Ljava/lang/String;

.field private final g:Ljava/lang/String;

.field private final h:[Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x;

.field private final i:[Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u;

.field private final j:[Ljava/lang/String;

.field private final k:[Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/i0;

    invoke-direct {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/i0;-><init>()V

    sput-object v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w;Ljava/lang/String;Ljava/lang/String;[Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x;[Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u;[Ljava/lang/String;[Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p;)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;->e:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w;

    iput-object p2, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;->f:Ljava/lang/String;

    iput-object p3, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;->g:Ljava/lang/String;

    iput-object p4, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;->h:[Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x;

    iput-object p5, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;->i:[Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u;

    iput-object p6, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;->j:[Ljava/lang/String;

    iput-object p7, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;->k:[Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p;

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result v0

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;->e:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w;

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;->f:Ljava/lang/String;

    const/4 v2, 0x2

    invoke-static {p1, v2, v1, v3}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;->g:Ljava/lang/String;

    const/4 v2, 0x3

    invoke-static {p1, v2, v1, v3}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;->h:[Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x;

    const/4 v2, 0x4

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->q(Landroid/os/Parcel;I[Landroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;->i:[Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u;

    const/4 v2, 0x5

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->q(Landroid/os/Parcel;I[Landroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;->j:[Ljava/lang/String;

    const/4 v2, 0x6

    invoke-static {p1, v2, v1, v3}, Lc3/c;->o(Landroid/os/Parcel;I[Ljava/lang/String;Z)V

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;->k:[Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p;

    const/4 v2, 0x7

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->q(Landroid/os/Parcel;I[Landroid/os/Parcelable;IZ)V

    invoke-static {p1, v0}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
