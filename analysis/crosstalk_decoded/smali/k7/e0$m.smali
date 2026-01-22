.class final Lk7/e0$m;
.super Lkotlin/coroutines/jvm/internal/k;
.source "SourceFile"

# interfaces
.implements Ly7/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk7/e0;->c(Ljava/lang/String;ZLk7/d0;)V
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
        "Lo7/r;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/f;
    c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setBool$1"
    f = "SharedPreferencesPlugin.kt"
    l = {
        0x46
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field e:I

.field final synthetic f:Ljava/lang/String;

.field final synthetic g:Lk7/e0;

.field final synthetic h:Z


# direct methods
.method constructor <init>(Ljava/lang/String;Lk7/e0;ZLq7/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lk7/e0;",
            "Z",
            "Lq7/d<",
            "-",
            "Lk7/e0$m;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lk7/e0$m;->f:Ljava/lang/String;

    iput-object p2, p0, Lk7/e0$m;->g:Lk7/e0;

    iput-boolean p3, p0, Lk7/e0$m;->h:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/k;-><init>(ILq7/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lq7/d;)Lq7/d;
    .locals 3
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

    new-instance p1, Lk7/e0$m;

    iget-object v0, p0, Lk7/e0$m;->f:Ljava/lang/String;

    iget-object v1, p0, Lk7/e0$m;->g:Lk7/e0;

    iget-boolean v2, p0, Lk7/e0$m;->h:Z

    invoke-direct {p1, v0, v1, v2, p2}, Lk7/e0$m;-><init>(Ljava/lang/String;Lk7/e0;ZLq7/d;)V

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
            "Lo7/r;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lk7/e0$m;->create(Ljava/lang/Object;Lq7/d;)Lq7/d;

    move-result-object p1

    check-cast p1, Lk7/e0$m;

    sget-object p2, Lo7/r;->a:Lo7/r;

    invoke-virtual {p1, p2}, Lk7/e0$m;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Li8/j0;

    check-cast p2, Lq7/d;

    invoke-virtual {p0, p1, p2}, Lk7/e0$m;->invoke(Li8/j0;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    move-result-object v0

    iget v1, p0, Lk7/e0$m;->e:I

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

    iget-object p1, p0, Lk7/e0$m;->f:Ljava/lang/String;

    invoke-static {p1}, Li1/f;->a(Ljava/lang/String;)Li1/d$a;

    move-result-object p1

    iget-object v1, p0, Lk7/e0$m;->g:Lk7/e0;

    invoke-static {v1}, Lk7/e0;->o(Lk7/e0;)Landroid/content/Context;

    move-result-object v1

    const/4 v3, 0x0

    if-nez v1, :cond_2

    const-string v1, "context"

    invoke-static {v1}, Lkotlin/jvm/internal/k;->o(Ljava/lang/String;)V

    move-object v1, v3

    :cond_2
    invoke-static {v1}, Lk7/f0;->a(Landroid/content/Context;)Lf1/f;

    move-result-object v1

    new-instance v4, Lk7/e0$m$a;

    iget-boolean v5, p0, Lk7/e0$m;->h:Z

    invoke-direct {v4, p1, v5, v3}, Lk7/e0$m$a;-><init>(Li1/d$a;ZLq7/d;)V

    iput v2, p0, Lk7/e0$m;->e:I

    invoke-static {v1, v4, p0}, Li1/g;->a(Lf1/f;Ly7/p;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
