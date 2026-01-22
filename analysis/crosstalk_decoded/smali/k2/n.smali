.class abstract Lk2/n;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk2/n$a;
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a()Lk2/n$a;
    .locals 1

    new-instance v0, Lk2/c$b;

    invoke-direct {v0}, Lk2/c$b;-><init>()V

    return-object v0
.end method


# virtual methods
.method public abstract b()Li2/b;
.end method

.method abstract c()Li2/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Li2/c<",
            "*>;"
        }
    .end annotation
.end method

.method public d()[B
    .locals 2

    invoke-virtual {p0}, Lk2/n;->e()Li2/e;

    move-result-object v0

    invoke-virtual {p0}, Lk2/n;->c()Li2/c;

    move-result-object v1

    invoke-virtual {v1}, Li2/c;->b()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, Li2/e;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    return-object v0
.end method

.method abstract e()Li2/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Li2/e<",
            "*[B>;"
        }
    .end annotation
.end method

.method public abstract f()Lk2/o;
.end method

.method public abstract g()Ljava/lang/String;
.end method
