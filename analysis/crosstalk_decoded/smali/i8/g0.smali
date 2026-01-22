.class public abstract Li8/g0;
.super Lq7/a;
.source "SourceFile"

# interfaces
.implements Lq7/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li8/g0$a;
    }
.end annotation


# static fields
.field public static final f:Li8/g0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Li8/g0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Li8/g0$a;-><init>(Lkotlin/jvm/internal/g;)V

    sput-object v0, Li8/g0;->f:Li8/g0$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    sget-object v0, Lq7/e;->d:Lq7/e$b;

    invoke-direct {p0, v0}, Lq7/a;-><init>(Lq7/g$c;)V

    return-void
.end method


# virtual methods
.method public final G(Lq7/d;)Lq7/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lq7/d<",
            "-TT;>;)",
            "Lq7/d<",
            "TT;>;"
        }
    .end annotation

    new-instance v0, Ln8/j;

    invoke-direct {v0, p0, p1}, Ln8/j;-><init>(Li8/g0;Lq7/d;)V

    return-object v0
.end method

.method public abstract P(Lq7/g;Ljava/lang/Runnable;)V
.end method

.method public Q(Lq7/g;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public R(I)Li8/g0;
    .locals 1

    invoke-static {p1}, Ln8/p;->a(I)V

    new-instance v0, Ln8/o;

    invoke-direct {v0, p0, p1}, Ln8/o;-><init>(Li8/g0;I)V

    return-object v0
.end method

.method public b(Lq7/g$c;)Lq7/g$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lq7/g$b;",
            ">(",
            "Lq7/g$c<",
            "TE;>;)TE;"
        }
    .end annotation

    invoke-static {p0, p1}, Lq7/e$a;->a(Lq7/e;Lq7/g$c;)Lq7/g$b;

    move-result-object p1

    return-object p1
.end method

.method public i(Lq7/g$c;)Lq7/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/g$c<",
            "*>;)",
            "Lq7/g;"
        }
    .end annotation

    invoke-static {p0, p1}, Lq7/e$a;->b(Lq7/e;Lq7/g$c;)Lq7/g;

    move-result-object p1

    return-object p1
.end method

.method public final r(Lq7/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/d<",
            "*>;)V"
        }
    .end annotation

    const-string v0, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ln8/j;

    invoke-virtual {p1}, Ln8/j;->q()V

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p0}, Li8/n0;->a(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x40

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {p0}, Li8/n0;->b(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
