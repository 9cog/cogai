.class public abstract Lk5/w;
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


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lk5/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lk5/w<",
            "TT;>;"
        }
    .end annotation

    new-instance v0, Lk5/w$a;

    invoke-direct {v0, p0}, Lk5/w$a;-><init>(Lk5/w;)V

    return-object v0
.end method

.method public abstract b(Ls5/a;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls5/a;",
            ")TT;"
        }
    .end annotation
.end method

.method public final c(Ljava/lang/Object;)Lk5/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lk5/j;"
        }
    .end annotation

    :try_start_0
    new-instance v0, Ln5/g;

    invoke-direct {v0}, Ln5/g;-><init>()V

    invoke-virtual {p0, v0, p1}, Lk5/w;->d(Ls5/c;Ljava/lang/Object;)V

    invoke-virtual {v0}, Ln5/g;->V()Lk5/j;

    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    new-instance v0, Lk5/k;

    invoke-direct {v0, p1}, Lk5/k;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public abstract d(Ls5/c;Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls5/c;",
            "TT;)V"
        }
    .end annotation
.end method
