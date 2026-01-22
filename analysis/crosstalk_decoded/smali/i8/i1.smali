.class public final Li8/i1;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Ljava/util/concurrent/Executor;)Li8/g0;
    .locals 1

    instance-of v0, p0, Li8/v0;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Li8/v0;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    iget-object v0, v0, Li8/v0;->e:Li8/g0;

    if-nez v0, :cond_2

    :cond_1
    new-instance v0, Li8/h1;

    invoke-direct {v0, p0}, Li8/h1;-><init>(Ljava/util/concurrent/Executor;)V

    :cond_2
    return-object v0
.end method
