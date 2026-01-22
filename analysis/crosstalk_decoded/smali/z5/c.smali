.class public Lz5/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a()Lz5/a;
    .locals 2

    invoke-static {}, Lx5/i;->c()Lx5/i;

    move-result-object v0

    const-class v1, Lcom/google/mlkit/vision/barcode/internal/e;

    invoke-virtual {v0, v1}, Lx5/i;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/mlkit/vision/barcode/internal/e;

    invoke-virtual {v0}, Lcom/google/mlkit/vision/barcode/internal/e;->a()Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;

    move-result-object v0

    return-object v0
.end method

.method public static b(Lz5/b;)Lz5/a;
    .locals 2

    const-string v0, "You must provide a valid BarcodeScannerOptions."

    invoke-static {p0, v0}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lx5/i;->c()Lx5/i;

    move-result-object v0

    const-class v1, Lcom/google/mlkit/vision/barcode/internal/e;

    invoke-virtual {v0, v1}, Lx5/i;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/mlkit/vision/barcode/internal/e;

    invoke-virtual {v0, p0}, Lcom/google/mlkit/vision/barcode/internal/e;->b(Lz5/b;)Lcom/google/mlkit/vision/barcode/internal/BarcodeScannerImpl;

    move-result-object p0

    return-object p0
.end method
