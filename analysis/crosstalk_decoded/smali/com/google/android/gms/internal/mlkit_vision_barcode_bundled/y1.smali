.class final Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y1;
.super Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b2;
.source "SourceFile"


# instance fields
.field private final j:I

.field private final k:I


# direct methods
.method constructor <init>([BII)V
    .locals 1

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b2;-><init>([B)V

    add-int v0, p2, p3

    array-length p1, p1

    invoke-static {p2, v0, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;->D(III)I

    iput p2, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y1;->j:I

    iput p3, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y1;->k:I

    return-void
.end method


# virtual methods
.method protected final O()I
    .locals 1

    iget v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y1;->j:I

    return v0
.end method

.method public final g(I)B
    .locals 2

    iget v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y1;->k:I

    invoke-static {p1, v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;->K(II)V

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b2;->i:[B

    iget v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y1;->j:I

    add-int/2addr v1, p1

    aget-byte p1, v0, v1

    return p1
.end method

.method final m(I)B
    .locals 2

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b2;->i:[B

    iget v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y1;->j:I

    add-int/2addr v1, p1

    aget-byte p1, v0, v1

    return p1
.end method

.method public final s()I
    .locals 1

    iget v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y1;->k:I

    return v0
.end method

.method protected final u([BIII)V
    .locals 2

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b2;->i:[B

    iget v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y1;->j:I

    add-int/2addr v1, p2

    invoke-static {v0, v1, p1, p3, p4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-void
.end method
