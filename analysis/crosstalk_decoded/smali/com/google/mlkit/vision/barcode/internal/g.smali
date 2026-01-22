.class public final synthetic Lcom/google/mlkit/vision/barcode/internal/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq3/qh;


# instance fields
.field public final synthetic a:Lcom/google/mlkit/vision/barcode/internal/i;

.field public final synthetic b:J

.field public final synthetic c:Lq3/dd;

.field public final synthetic d:Lq3/h1;

.field public final synthetic e:Lq3/h1;

.field public final synthetic f:Le6/a;


# direct methods
.method public synthetic constructor <init>(Lcom/google/mlkit/vision/barcode/internal/i;JLq3/dd;Lq3/h1;Lq3/h1;Le6/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/mlkit/vision/barcode/internal/g;->a:Lcom/google/mlkit/vision/barcode/internal/i;

    iput-wide p2, p0, Lcom/google/mlkit/vision/barcode/internal/g;->b:J

    iput-object p4, p0, Lcom/google/mlkit/vision/barcode/internal/g;->c:Lq3/dd;

    iput-object p5, p0, Lcom/google/mlkit/vision/barcode/internal/g;->d:Lq3/h1;

    iput-object p6, p0, Lcom/google/mlkit/vision/barcode/internal/g;->e:Lq3/h1;

    iput-object p7, p0, Lcom/google/mlkit/vision/barcode/internal/g;->f:Le6/a;

    return-void
.end method


# virtual methods
.method public final zza()Lq3/gh;
    .locals 7

    iget-object v0, p0, Lcom/google/mlkit/vision/barcode/internal/g;->a:Lcom/google/mlkit/vision/barcode/internal/i;

    iget-wide v1, p0, Lcom/google/mlkit/vision/barcode/internal/g;->b:J

    iget-object v3, p0, Lcom/google/mlkit/vision/barcode/internal/g;->c:Lq3/dd;

    iget-object v4, p0, Lcom/google/mlkit/vision/barcode/internal/g;->d:Lq3/h1;

    iget-object v5, p0, Lcom/google/mlkit/vision/barcode/internal/g;->e:Lq3/h1;

    iget-object v6, p0, Lcom/google/mlkit/vision/barcode/internal/g;->f:Le6/a;

    invoke-virtual/range {v0 .. v6}, Lcom/google/mlkit/vision/barcode/internal/i;->j(JLq3/dd;Lq3/h1;Lq3/h1;Le6/a;)Lq3/gh;

    move-result-object v0

    return-object v0
.end method
