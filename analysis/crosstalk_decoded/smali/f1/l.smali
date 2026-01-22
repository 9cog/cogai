.class public final Lf1/l;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private final a:Li8/j0;

.field private final b:Ly7/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/p<",
            "TT;",
            "Lq7/d<",
            "-",
            "Lo7/r;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Lk8/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk8/d<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final d:Ljava/util/concurrent/atomic/AtomicInteger;


# direct methods
.method public constructor <init>(Li8/j0;Ly7/l;Ly7/p;Ly7/p;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li8/j0;",
            "Ly7/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;",
            "Ly7/p<",
            "-TT;-",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;",
            "Ly7/p<",
            "-TT;-",
            "Lq7/d<",
            "-",
            "Lo7/r;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const-string v0, "scope"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onComplete"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onUndeliveredElement"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "consumeMessage"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf1/l;->a:Li8/j0;

    iput-object p4, p0, Lf1/l;->b:Ly7/p;

    const p4, 0x7fffffff

    const/4 v0, 0x0

    const/4 v1, 0x6

    invoke-static {p4, v0, v0, v1, v0}, Lk8/f;->b(ILk8/a;Ly7/l;ILjava/lang/Object;)Lk8/d;

    move-result-object p4

    iput-object p4, p0, Lf1/l;->c:Lk8/d;

    new-instance p4, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v0, 0x0

    invoke-direct {p4, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    iput-object p4, p0, Lf1/l;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-interface {p1}, Li8/j0;->e()Lq7/g;

    move-result-object p1

    sget-object p4, Li8/q1;->b:Li8/q1$b;

    invoke-interface {p1, p4}, Lq7/g;->b(Lq7/g$c;)Lq7/g$b;

    move-result-object p1

    check-cast p1, Li8/q1;

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p4, Lf1/l$a;

    invoke-direct {p4, p2, p0, p3}, Lf1/l$a;-><init>(Ly7/l;Lf1/l;Ly7/p;)V

    invoke-interface {p1, p4}, Li8/q1;->h(Ly7/l;)Li8/x0;

    :goto_0
    return-void
.end method

.method public static final synthetic a(Lf1/l;)Ly7/p;
    .locals 0

    iget-object p0, p0, Lf1/l;->b:Ly7/p;

    return-object p0
.end method

.method public static final synthetic b(Lf1/l;)Lk8/d;
    .locals 0

    iget-object p0, p0, Lf1/l;->c:Lk8/d;

    return-object p0
.end method

.method public static final synthetic c(Lf1/l;)Ljava/util/concurrent/atomic/AtomicInteger;
    .locals 0

    iget-object p0, p0, Lf1/l;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    return-object p0
.end method

.method public static final synthetic d(Lf1/l;)Li8/j0;
    .locals 0

    iget-object p0, p0, Lf1/l;->a:Li8/j0;

    return-object p0
.end method


# virtual methods
.method public final e(Ljava/lang/Object;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    iget-object v0, p0, Lf1/l;->c:Lk8/d;

    invoke-interface {v0, p1}, Lk8/o;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Lk8/g$a;

    if-eqz v0, :cond_1

    invoke-static {p1}, Lk8/g;->e(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p1

    if-nez p1, :cond_0

    new-instance p1, Lk8/k;

    const-string v0, "Channel was closed normally"

    invoke-direct {p1, v0}, Lk8/k;-><init>(Ljava/lang/String;)V

    :cond_0
    throw p1

    :cond_1
    invoke-static {p1}, Lk8/g;->i(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p0, Lf1/l;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    move-result p1

    if-nez p1, :cond_2

    iget-object v0, p0, Lf1/l;->a:Li8/j0;

    const/4 v1, 0x0

    const/4 v2, 0x0

    new-instance v3, Lf1/l$b;

    const/4 p1, 0x0

    invoke-direct {v3, p0, p1}, Lf1/l$b;-><init>(Lf1/l;Lq7/d;)V

    const/4 v4, 0x3

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Li8/g;->b(Li8/j0;Lq7/g;Li8/l0;Ly7/p;ILjava/lang/Object;)Li8/q1;

    :cond_2
    return-void

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Check failed."

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
