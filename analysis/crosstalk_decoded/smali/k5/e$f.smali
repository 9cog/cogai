.class Lk5/e$f;
.super Ln5/l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk5/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "f"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ln5/l<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private a:Lk5/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk5/w<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ln5/l;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lk5/e$f;->a:Lk5/w;

    return-void
.end method

.method private f()Lk5/w;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lk5/w<",
            "TT;>;"
        }
    .end annotation

    iget-object v0, p0, Lk5/e$f;->a:Lk5/w;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Adapter for type with cyclic dependency has been used before dependency has been resolved"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public b(Ls5/a;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls5/a;",
            ")TT;"
        }
    .end annotation

    invoke-direct {p0}, Lk5/e$f;->f()Lk5/w;

    move-result-object v0

    invoke-virtual {v0, p1}, Lk5/w;->b(Ls5/a;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public d(Ls5/c;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls5/c;",
            "TT;)V"
        }
    .end annotation

    invoke-direct {p0}, Lk5/e$f;->f()Lk5/w;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lk5/w;->d(Ls5/c;Ljava/lang/Object;)V

    return-void
.end method

.method public e()Lk5/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lk5/w<",
            "TT;>;"
        }
    .end annotation

    invoke-direct {p0}, Lk5/e$f;->f()Lk5/w;

    move-result-object v0

    return-object v0
.end method

.method public g(Lk5/w;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk5/w<",
            "TT;>;)V"
        }
    .end annotation

    iget-object v0, p0, Lk5/e$f;->a:Lk5/w;

    if-nez v0, :cond_0

    iput-object p1, p0, Lk5/e$f;->a:Lk5/w;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    const-string v0, "Delegate is already set"

    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p1
.end method
