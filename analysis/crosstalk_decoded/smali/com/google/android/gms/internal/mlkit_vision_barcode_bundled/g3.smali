.class public final Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;
.super Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/q2;
.source "SourceFile"


# instance fields
.field final a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

.field final b:Ljava/lang/Object;

.field final c:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

.field final d:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f3;


# direct methods
.method constructor <init>(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;Ljava/lang/Object;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f3;Ljava/lang/Class;)V
    .locals 1

    invoke-direct {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/q2;-><init>()V

    if-eqz p1, :cond_2

    iget-object p5, p4, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f3;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v6;

    sget-object v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v6;->zzk:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v6;

    if-ne p5, v0, :cond_1

    if-eqz p3, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Null messageDefaultInstance"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    iput-object p1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    iput-object p2, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;->b:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;->c:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;

    iput-object p4, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;->d:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f3;

    return-void

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Null containingTypeDefaultInstance"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
