.class final Li8/v0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Executor;


# instance fields
.field public final e:Li8/g0;


# virtual methods
.method public execute(Ljava/lang/Runnable;)V
    .locals 2

    iget-object v0, p0, Li8/v0;->e:Li8/g0;

    sget-object v1, Lq7/h;->e:Lq7/h;

    invoke-virtual {v0, v1}, Li8/g0;->Q(Lq7/g;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Li8/v0;->e:Li8/g0;

    invoke-virtual {v0, v1, p1}, Li8/g0;->P(Lq7/g;Ljava/lang/Runnable;)V

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    :goto_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Li8/v0;->e:Li8/g0;

    invoke-virtual {v0}, Li8/g0;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
