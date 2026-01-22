.class public interface abstract Li8/q1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq7/g$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li8/q1$a;,
        Li8/q1$b;
    }
.end annotation


# static fields
.field public static final b:Li8/q1$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Li8/q1$b;->e:Li8/q1$b;

    sput-object v0, Li8/q1;->b:Li8/q1$b;

    return-void
.end method


# virtual methods
.method public abstract F(Li8/t;)Li8/r;
.end method

.method public abstract I(ZZLy7/l;)Li8/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Ly7/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;)",
            "Li8/x0;"
        }
    .end annotation
.end method

.method public abstract K(Ljava/util/concurrent/CancellationException;)V
.end method

.method public abstract a()Z
.end method

.method public abstract getParent()Li8/q1;
.end method

.method public abstract h(Ly7/l;)Li8/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly7/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;)",
            "Li8/x0;"
        }
    .end annotation
.end method

.method public abstract n()Ljava/util/concurrent/CancellationException;
.end method

.method public abstract start()Z
.end method
