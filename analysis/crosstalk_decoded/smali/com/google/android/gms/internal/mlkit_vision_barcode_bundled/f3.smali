.class final Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w2;


# instance fields
.field final e:I

.field final f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v6;


# direct methods
.method constructor <init>(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k3;ILcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v6;ZZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f3;->e:I

    iput-object p3, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f3;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v6;

    return-void
.end method


# virtual methods
.method public final b()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w6;
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f3;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v6;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v6;->g()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w6;

    move-result-object v0

    return-object v0
.end method

.method public final c()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v6;
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f3;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v6;

    return-object v0
.end method

.method public final synthetic compareTo(Ljava/lang/Object;)I
    .locals 1

    check-cast p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f3;

    iget v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f3;->e:I

    iget p1, p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f3;->e:I

    sub-int/2addr v0, p1

    return v0
.end method

.method public final e()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final f()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final l(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y4;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y4;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y4;
    .locals 0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final w(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s4;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/s4;
    .locals 1

    check-cast p2, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;

    move-object v0, p1

    check-cast v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;

    invoke-virtual {v0, p2}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;->n(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;

    return-object p1
.end method

.method public final zza()I
    .locals 1

    iget v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f3;->e:I

    return v0
.end method
