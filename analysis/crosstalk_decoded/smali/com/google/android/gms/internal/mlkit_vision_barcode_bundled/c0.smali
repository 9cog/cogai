.class public final Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final e:I

.field private final f:Ljava/lang/String;

.field private final g:Ljava/lang/String;

.field private final h:[B

.field private final i:[Landroid/graphics/Point;

.field private final j:I

.field private final k:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u;

.field private final l:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x;

.field private final m:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y;

.field private final n:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/a0;

.field private final o:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/z;

.field private final p:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v;

.field private final q:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r;

.field private final r:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;

.field private final s:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d0;

    invoke-direct {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d0;-><init>()V

    sput-object v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;[B[Landroid/graphics/Point;ILcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/a0;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/z;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t;)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput p1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->e:I

    iput-object p2, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->f:Ljava/lang/String;

    iput-object p3, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->g:Ljava/lang/String;

    iput-object p4, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->h:[B

    iput-object p5, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->i:[Landroid/graphics/Point;

    iput p6, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->j:I

    iput-object p7, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->k:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u;

    iput-object p8, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->l:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x;

    iput-object p9, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->m:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y;

    iput-object p10, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->n:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/a0;

    iput-object p11, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->o:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/z;

    iput-object p12, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->p:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v;

    iput-object p13, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->q:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r;

    iput-object p14, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->r:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;

    iput-object p15, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->s:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t;

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result v0

    iget v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->e:I

    const/4 v2, 0x1

    invoke-static {p1, v2, v1}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->f:Ljava/lang/String;

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-static {p1, v2, v1, v3}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->g:Ljava/lang/String;

    const/4 v2, 0x3

    invoke-static {p1, v2, v1, v3}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->h:[B

    const/4 v2, 0x4

    invoke-static {p1, v2, v1, v3}, Lc3/c;->e(Landroid/os/Parcel;I[BZ)V

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->i:[Landroid/graphics/Point;

    const/4 v2, 0x5

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->q(Landroid/os/Parcel;I[Landroid/os/Parcelable;IZ)V

    iget v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->j:I

    const/4 v2, 0x6

    invoke-static {p1, v2, v1}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->k:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u;

    const/4 v2, 0x7

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->l:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x;

    const/16 v2, 0x8

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->m:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y;

    const/16 v2, 0x9

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->n:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/a0;

    const/16 v2, 0xa

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->o:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/z;

    const/16 v2, 0xb

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->p:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v;

    const/16 v2, 0xc

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->q:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/r;

    const/16 v2, 0xd

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->r:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s;

    const/16 v2, 0xe

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c0;->s:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t;

    const/16 v2, 0xf

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    invoke-static {p1, v0}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
