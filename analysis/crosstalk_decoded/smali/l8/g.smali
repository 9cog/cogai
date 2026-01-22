.class final synthetic Ll8/g;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Ll8/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ll8/c<",
            "*>;)V"
        }
    .end annotation

    instance-of v0, p0, Ll8/p;

    if-nez v0, :cond_0

    return-void

    :cond_0
    check-cast p0, Ll8/p;

    iget-object p0, p0, Ll8/p;->e:Ljava/lang/Throwable;

    throw p0
.end method
