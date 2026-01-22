.class public Lcom/google/mlkit/vision/common/internal/VisionCommonRegistrar;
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
    .locals 2

    const-class v0, Lcom/google/mlkit/vision/common/internal/a;

    invoke-static {v0}, Lc5/c;->a(Ljava/lang/Class;)Lc5/c$b;

    move-result-object v0

    const-class v1, Lcom/google/mlkit/vision/common/internal/a$a;

    invoke-static {v1}, Lc5/o;->i(Ljava/lang/Class;)Lc5/o;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc5/c$b;->b(Lc5/o;)Lc5/c$b;

    move-result-object v0

    sget-object v1, Lcom/google/mlkit/vision/common/internal/d;->a:Lcom/google/mlkit/vision/common/internal/d;

    invoke-virtual {v0, v1}, Lc5/c$b;->d(Lc5/g;)Lc5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Lc5/c$b;->c()Lc5/c;

    move-result-object v0

    invoke-static {v0}, Lr3/mc;->x(Ljava/lang/Object;)Lr3/mc;

    move-result-object v0

    return-object v0
.end method
