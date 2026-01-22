.class final Ln6/v$i;
.super Lkotlin/jvm/internal/l;
.source "SourceFile"

# interfaces
.implements Ly7/l;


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
        "Ly7/l<",
        "Ljava/lang/Double;",
        "Lo7/r;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic e:Ln6/v;


# direct methods
.method constructor <init>(Ln6/v;)V
    .locals 0

    iput-object p1, p0, Ln6/v$i;->e:Ln6/v;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/l;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(D)V
    .locals 4

    iget-object v0, p0, Ln6/v$i;->e:Ln6/v;

    invoke-static {v0}, Ln6/v;->b(Ln6/v;)Ln6/d;

    move-result-object v0

    const/4 v1, 0x2

    new-array v1, v1, [Lo7/j;

    const-string v2, "name"

    const-string v3, "zoomScaleState"

    invoke-static {v2, v3}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object v2

    const/4 v3, 0x0

    aput-object v2, v1, v3

    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    const-string p2, "data"

    invoke-static {p2, p1}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object p1

    const/4 p2, 0x1

    aput-object p1, v1, p2

    invoke-static {v1}, Lp7/b0;->f([Lo7/j;)Ljava/util/Map;

    move-result-object p1

    invoke-virtual {v0, p1}, Ln6/d;->d(Ljava/util/Map;)V

    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Ln6/v$i;->a(D)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
