.class final Lk7/e0$b;
.super Lkotlin/coroutines/jvm/internal/k;
.source "SourceFile"

# interfaces
.implements Ly7/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk7/e0;->j(Ljava/util/List;Lk7/d0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/k;",
        "Ly7/p<",
        "Li8/j0;",
        "Lq7/d<",
        "-",
        "Li1/d;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/f;
    c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$clear$1"
    f = "SharedPreferencesPlugin.kt"
    l = {
        0x71
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field e:I

.field final synthetic f:Lk7/e0;

.field final synthetic g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lk7/e0;Ljava/util/List;Lq7/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk7/e0;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lq7/d<",
            "-",
            "Lk7/e0$b;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lk7/e0$b;->f:Lk7/e0;

    iput-object p2, p0, Lk7/e0$b;->g:Ljava/util/List;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/k;-><init>(ILq7/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lq7/d;)Lq7/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lq7/d<",
            "*>;)",
            "Lq7/d<",
            "Lo7/r;",
            ">;"
        }
    .end annotation

    new-instance p1, Lk7/e0$b;

    iget-object v0, p0, Lk7/e0$b;->f:Lk7/e0;

    iget-object v1, p0, Lk7/e0$b;->g:Ljava/util/List;

    invoke-direct {p1, v0, v1, p2}, Lk7/e0$b;-><init>(Lk7/e0;Ljava/util/List;Lq7/d;)V

    return-object p1
.end method

.method public final invoke(Li8/j0;Lq7/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li8/j0;",
            "Lq7/d<",
            "-",
            "Li1/d;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lk7/e0$b;->create(Ljava/lang/Object;Lq7/d;)Lq7/d;

    move-result-object p1

    check-cast p1, Lk7/e0$b;

    sget-object p2, Lo7/r;->a:Lo7/r;

    invoke-virtual {p1, p2}, Lk7/e0$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Li8/j0;

    check-cast p2, Lq7/d;

    invoke-virtual {p0, p1, p2}, Lk7/e0$b;->invoke(Li8/j0;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    move-result-object v0

    iget v1, p0, Lk7/e0$b;->e:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lo7/l;->b(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lo7/l;->b(Ljava/lang/Object;)V

    iget-object p1, p0, Lk7/e0$b;->f:Lk7/e0;

    invoke-static {p1}, Lk7/e0;->o(Lk7/e0;)Landroid/content/Context;

    move-result-object p1

    const/4 v1, 0x0

    if-nez p1, :cond_2

    const-string p1, "context"

    invoke-static {p1}, Lkotlin/jvm/internal/k;->o(Ljava/lang/String;)V

    move-object p1, v1

    :cond_2
    invoke-static {p1}, Lk7/f0;->a(Landroid/content/Context;)Lf1/f;

    move-result-object p1

    new-instance v3, Lk7/e0$b$a;

    iget-object v4, p0, Lk7/e0$b;->g:Ljava/util/List;

    invoke-direct {v3, v4, v1}, Lk7/e0$b$a;-><init>(Ljava/util/List;Lq7/d;)V

    iput v2, p0, Lk7/e0$b;->e:I

    invoke-static {p1, v3, p0}, Li1/g;->a(Lf1/f;Ly7/p;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    return-object p1
.end method
