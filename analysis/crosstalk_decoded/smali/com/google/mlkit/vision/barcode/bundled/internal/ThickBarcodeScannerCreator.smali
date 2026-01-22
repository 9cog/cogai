.class public Lcom/google/mlkit/vision/barcode/bundled/internal/ThickBarcodeScannerCreator;
.super Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p0;
.source "SourceFile"


# annotations
.annotation build Lcom/google/android/gms/common/util/DynamiteApi;
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p0;-><init>()V

    return-void
.end method


# virtual methods
.method public newBarcodeScanner(Lk3/a;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e0;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n0;
    .locals 1

    new-instance v0, Lcom/google/mlkit/vision/barcode/bundled/internal/a;

    invoke-static {p1}, Lk3/b;->l(Lk3/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    invoke-direct {v0, p1, p2}, Lcom/google/mlkit/vision/barcode/bundled/internal/a;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e0;)V

    return-object v0
.end method
