.class public Lcom/google/mlkit/vision/barcode/internal/BarcodeRegistrar;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc5/h;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 4

    const-class v0, Lx5/i;

    const-class v1, Lcom/google/mlkit/vision/barcode/internal/f;

    invoke-static {v1}, Lc5/c;->a(Ljava/lang/Class;)Lc5/c$b;

    move-result-object v2

    invoke-static {v0}, Lc5/o;->g(Ljava/lang/Class;)Lc5/o;

    move-result-object v3

    invoke-virtual {v2, v3}, Lc5/c$b;->b(Lc5/o;)Lc5/c$b;

    move-result-object v2

    sget-object v3, Ld6/a;->a:Ld6/a;

    invoke-virtual {v2, v3}, Lc5/c$b;->d(Lc5/g;)Lc5/c$b;

    move-result-object v2

    invoke-virtual {v2}, Lc5/c$b;->c()Lc5/c;

    move-result-object v2

    const-class v3, Lcom/google/mlkit/vision/barcode/internal/e;

    invoke-static {v3}, Lc5/c;->a(Ljava/lang/Class;)Lc5/c$b;

    move-result-object v3

    invoke-static {v1}, Lc5/o;->g(Ljava/lang/Class;)Lc5/o;

    move-result-object v1

    invoke-virtual {v3, v1}, Lc5/c$b;->b(Lc5/o;)Lc5/c$b;

    move-result-object v1

    const-class v3, Lx5/d;

    invoke-static {v3}, Lc5/o;->g(Ljava/lang/Class;)Lc5/o;

    move-result-object v3

    invoke-virtual {v1, v3}, Lc5/c$b;->b(Lc5/o;)Lc5/c$b;

    move-result-object v1

    invoke-static {v0}, Lc5/o;->g(Ljava/lang/Class;)Lc5/o;

    move-result-object v0

    invoke-virtual {v1, v0}, Lc5/c$b;->b(Lc5/o;)Lc5/c$b;

    move-result-object v0

    sget-object v1, Lcom/google/mlkit/vision/barcode/internal/c;->a:Lcom/google/mlkit/vision/barcode/internal/c;

    invoke-virtual {v0, v1}, Lc5/c$b;->d(Lc5/g;)Lc5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Lc5/c$b;->c()Lc5/c;

    move-result-object v0

    invoke-static {v2, v0}, Lq3/k1;->x(Ljava/lang/Object;Ljava/lang/Object;)Lq3/k1;

    move-result-object v0

    return-object v0
.end method
