.class public final Lm8/f;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Lm8/a;Ll8/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm8/a;",
            "Ll8/c<",
            "*>;)V"
        }
    .end annotation

    iget-object v0, p0, Lm8/a;->e:Ll8/c;

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    throw p0
.end method
