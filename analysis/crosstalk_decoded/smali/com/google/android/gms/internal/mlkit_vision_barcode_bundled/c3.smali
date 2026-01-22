.class public Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c3;
.super Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u4;


# direct methods
.method protected constructor <init>(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;-><init>(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic q()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;
    .locals 1

    invoke-virtual {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c3;->u()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic s()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;
    .locals 1

    invoke-virtual {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/c3;->u()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;

    move-result-object v0

    return-object v0
.end method

.method protected final t()V
    .locals 2

    invoke-super {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;->t()V

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;

    check-cast v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;

    iget-object v0, v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;->zza:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;->d()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    move-result-object v1

    if-eq v0, v1, :cond_0

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;

    check-cast v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;

    iget-object v1, v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;->zza:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    invoke-virtual {v1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;->c()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    move-result-object v1

    iput-object v1, v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;->zza:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    :cond_0
    return-void
.end method

.method public final u()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;

    check-cast v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->E()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;

    :goto_0
    check-cast v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;

    return-object v0

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;

    check-cast v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;

    iget-object v0, v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;->zza:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;->g()V

    invoke-super {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;->q()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;

    move-result-object v0

    goto :goto_0
.end method
