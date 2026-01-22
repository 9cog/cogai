.class final Ln6/v$c;
.super Lkotlin/jvm/internal/l;
.source "SourceFile"

# interfaces
.implements Ly7/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln6/v;-><init>(Landroid/app/Activity;Ln6/d;Lf7/c;Ln6/z;Ly7/l;Lio/flutter/view/TextureRegistry;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/l;",
        "Ly7/r<",
        "Ljava/util/List<",
        "+",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "+",
        "Ljava/lang/Object;",
        ">;>;[B",
        "Ljava/lang/Integer;",
        "Ljava/lang/Integer;",
        "Lo7/r;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic e:Ln6/v;


# direct methods
.method constructor <init>(Ln6/v;)V
    .locals 0

    iput-object p1, p0, Ln6/v$c;->e:Ln6/v;

    const/4 p1, 0x4

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/l;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;[BLjava/lang/Integer;Ljava/lang/Integer;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;>;[B",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ")V"
        }
    .end annotation

    const-string v0, "barcodes"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "data"

    const/4 v1, 0x1

    const-string v2, "barcode"

    const-string v3, "name"

    const/4 v4, 0x0

    const/4 v5, 0x2

    if-eqz p2, :cond_0

    iget-object v6, p0, Ln6/v$c;->e:Ln6/v;

    invoke-static {v6}, Ln6/v;->b(Ln6/v;)Ln6/d;

    move-result-object v6

    const/4 v7, 0x5

    new-array v7, v7, [Lo7/j;

    invoke-static {v3, v2}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object v2

    aput-object v2, v7, v4

    invoke-static {v0, p1}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object p1

    aput-object p1, v7, v1

    const-string p1, "image"

    invoke-static {p1, p2}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object p1

    aput-object p1, v7, v5

    const/4 p1, 0x3

    invoke-static {p3}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p2

    int-to-double p2, p2

    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p2

    const-string p3, "width"

    invoke-static {p3, p2}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object p2

    aput-object p2, v7, p1

    const/4 p1, 0x4

    invoke-static {p4}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result p2

    int-to-double p2, p2

    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p2

    const-string p3, "height"

    invoke-static {p3, p2}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object p2

    aput-object p2, v7, p1

    invoke-static {v7}, Lp7/b0;->f([Lo7/j;)Ljava/util/Map;

    move-result-object p1

    invoke-virtual {v6, p1}, Ln6/d;->d(Ljava/util/Map;)V

    goto :goto_0

    :cond_0
    iget-object p2, p0, Ln6/v$c;->e:Ln6/v;

    invoke-static {p2}, Ln6/v;->b(Ln6/v;)Ln6/d;

    move-result-object p2

    new-array p3, v5, [Lo7/j;

    invoke-static {v3, v2}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object p4

    aput-object p4, p3, v4

    invoke-static {v0, p1}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object p1

    aput-object p1, p3, v1

    invoke-static {p3}, Lp7/b0;->f([Lo7/j;)Ljava/util/Map;

    move-result-object p1

    invoke-virtual {p2, p1}, Ln6/d;->d(Ljava/util/Map;)V

    :goto_0
    return-void
.end method

.method public bridge synthetic f(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/util/List;

    check-cast p2, [B

    check-cast p3, Ljava/lang/Integer;

    check-cast p4, Ljava/lang/Integer;

    invoke-virtual {p0, p1, p2, p3, p4}, Ln6/v$c;->a(Ljava/util/List;[BLjava/lang/Integer;Ljava/lang/Integer;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
