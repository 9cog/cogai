.class public final Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w0;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w0;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final e:I

.field private final f:I

.field private final g:I

.field private final h:I

.field private final i:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x0;

    invoke-direct {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x0;-><init>()V

    sput-object v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w0;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(IIIIJ)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput p1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w0;->e:I

    iput p2, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w0;->f:I

    iput p3, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w0;->g:I

    iput p4, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w0;->h:I

    iput-wide p5, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w0;->i:J

    return-void
.end method


# virtual methods
.method public final b()I
    .locals 1

    iget v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w0;->g:I

    return v0
.end method

.method public final c()I
    .locals 1

    iget v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w0;->e:I

    return v0
.end method

.method public final d()I
    .locals 1

    iget v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w0;->h:I

    return v0
.end method

.method public final e()I
    .locals 1

    iget v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w0;->f:I

    return v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 3

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result p2

    iget v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w0;->e:I

    const/4 v1, 0x1

    invoke-static {p1, v1, v0}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w0;->f:I

    const/4 v1, 0x2

    invoke-static {p1, v1, v0}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w0;->g:I

    const/4 v1, 0x3

    invoke-static {p1, v1, v0}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w0;->h:I

    const/4 v1, 0x4

    invoke-static {p1, v1, v0}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget-wide v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w0;->i:J

    const/4 v2, 0x5

    invoke-static {p1, v2, v0, v1}, Lc3/c;->k(Landroid/os/Parcel;IJ)V

    invoke-static {p1, p2}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
