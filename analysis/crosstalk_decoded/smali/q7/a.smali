.class public abstract Lq7/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq7/g$b;


# instance fields
.field private final e:Lq7/g$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lq7/g$c<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lq7/g$c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/g$c<",
            "*>;)V"
        }
    .end annotation

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq7/a;->e:Lq7/g$c;

    return-void
.end method


# virtual methods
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

    invoke-static {p0, p1}, Lq7/g$b$a;->b(Lq7/g$b;Lq7/g$c;)Lq7/g$b;

    move-result-object p1

    return-object p1
.end method

.method public getKey()Lq7/g$c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lq7/g$c<",
            "*>;"
        }
    .end annotation

    iget-object v0, p0, Lq7/a;->e:Lq7/g$c;

    return-object v0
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

    invoke-static {p0, p1}, Lq7/g$b$a;->c(Lq7/g$b;Lq7/g$c;)Lq7/g;

    move-result-object p1

    return-object p1
.end method

.method public l(Lq7/g;)Lq7/g;
    .locals 0

    invoke-static {p0, p1}, Lq7/g$b$a;->d(Lq7/g$b;Lq7/g;)Lq7/g;

    move-result-object p1

    return-object p1
.end method

.method public u(Ljava/lang/Object;Ly7/p;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Ly7/p<",
            "-TR;-",
            "Lq7/g$b;",
            "+TR;>;)TR;"
        }
    .end annotation

    invoke-static {p0, p1, p2}, Lq7/g$b$a;->a(Lq7/g$b;Ljava/lang/Object;Ly7/p;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
