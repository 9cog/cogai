.class final Lk7/e0$h;
.super Lkotlin/coroutines/jvm/internal/k;
.source "SourceFile"

# interfaces
.implements Ly7/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk7/e0;->a(Ljava/util/List;Lk7/d0;)Ljava/util/List;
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
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "+",
        "Ljava/lang/Object;",
        ">;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/f;
    c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getKeys$prefs$1"
    f = "SharedPreferencesPlugin.kt"
    l = {
        0xc3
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
            "Lk7/e0$h;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lk7/e0$h;->f:Lk7/e0;

    iput-object p2, p0, Lk7/e0$h;->g:Ljava/util/List;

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

    new-instance p1, Lk7/e0$h;

    iget-object v0, p0, Lk7/e0$h;->f:Lk7/e0;

    iget-object v1, p0, Lk7/e0$h;->g:Ljava/util/List;

    invoke-direct {p1, v0, v1, p2}, Lk7/e0$h;-><init>(Lk7/e0;Ljava/util/List;Lq7/d;)V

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
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lk7/e0$h;->create(Ljava/lang/Object;Lq7/d;)Lq7/d;

    move-result-object p1

    check-cast p1, Lk7/e0$h;

    sget-object p2, Lo7/r;->a:Lo7/r;

    invoke-virtual {p1, p2}, Lk7/e0$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Li8/j0;

    check-cast p2, Lq7/d;

    invoke-virtual {p0, p1, p2}, Lk7/e0$h;->invoke(Li8/j0;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    move-result-object v0

    iget v1, p0, Lk7/e0$h;->e:I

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

    iget-object p1, p0, Lk7/e0$h;->f:Lk7/e0;

    iget-object v1, p0, Lk7/e0$h;->g:Ljava/util/List;

    iput v2, p0, Lk7/e0$h;->e:I

    invoke-static {p1, v1, p0}, Lk7/e0;->p(Lk7/e0;Ljava/util/List;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    return-object p1
.end method
