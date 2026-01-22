.class public final synthetic Lcom/google/mlkit/vision/barcode/internal/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc5/g;


# static fields
.field public static final synthetic a:Lcom/google/mlkit/vision/barcode/internal/c;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/google/mlkit/vision/barcode/internal/c;

    invoke-direct {v0}, Lcom/google/mlkit/vision/barcode/internal/c;-><init>()V

    sput-object v0, Lcom/google/mlkit/vision/barcode/internal/c;->a:Lcom/google/mlkit/vision/barcode/internal/c;

    return-void
.end method

.method private synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lc5/d;)Ljava/lang/Object;
    .locals 4

    const-class v0, Lcom/google/mlkit/vision/barcode/internal/f;

    new-instance v1, Lcom/google/mlkit/vision/barcode/internal/e;

    invoke-interface {p1, v0}, Lc5/d;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/mlkit/vision/barcode/internal/f;

    const-class v2, Lx5/d;

    invoke-interface {p1, v2}, Lc5/d;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lx5/d;

    const-class v3, Lx5/i;

    invoke-interface {p1, v3}, Lc5/d;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lx5/i;

    invoke-direct {v1, v0, v2, p1}, Lcom/google/mlkit/vision/barcode/internal/e;-><init>(Lcom/google/mlkit/vision/barcode/internal/f;Lx5/d;Lx5/i;)V

    return-object v1
.end method
