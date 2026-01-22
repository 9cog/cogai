.class public abstract Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;
.super Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u4;


# instance fields
.field protected zza:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;-><init>()V

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;->d()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;->zza:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    return-void
.end method


# virtual methods
.method final I()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;->zza:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;->j()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;->zza:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;->c()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;->zza:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d3;->zza:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x2;

    return-object v0
.end method
