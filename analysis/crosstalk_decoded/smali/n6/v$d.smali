.class final Ln6/v$d;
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
        "Ljava/lang/String;",
        "Lo7/r;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic e:Ln6/v;


# direct methods
.method constructor <init>(Ln6/v;)V
    .locals 0

    iput-object p1, p0, Ln6/v$d;->e:Ln6/v;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/l;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Ln6/v$d;->e:Ln6/v;

    invoke-static {v1}, Ln6/v;->b(Ln6/v;)Ln6/d;

    move-result-object v1

    const/4 v2, 0x2

    new-array v2, v2, [Lo7/j;

    const-string v3, "name"

    invoke-static {v3, v0}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object v0

    const/4 v3, 0x0

    aput-object v0, v2, v3

    const-string v0, "data"

    invoke-static {v0, p1}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object p1

    const/4 v0, 0x1

    aput-object p1, v2, v0

    invoke-static {v2}, Lp7/b0;->f([Lo7/j;)Ljava/util/Map;

    move-result-object p1

    invoke-virtual {v1, p1}, Ln6/d;->d(Ljava/util/Map;)V

    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Ln6/v$d;->a(Ljava/lang/String;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
