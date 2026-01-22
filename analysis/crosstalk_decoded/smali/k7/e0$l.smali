.class public final Lk7/e0$l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll8/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk7/e0;->v(Lq7/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ll8/b<",
        "Ljava/util/Set<",
        "+",
        "Li1/d$a<",
        "*>;>;>;"
    }
.end annotation


# instance fields
.field final synthetic e:Ll8/b;


# direct methods
.method public constructor <init>(Ll8/b;)V
    .locals 0

    iput-object p1, p0, Lk7/e0$l;->e:Ll8/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ll8/c;Lq7/d;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lk7/e0$l;->e:Ll8/b;

    new-instance v1, Lk7/e0$l$a;

    invoke-direct {v1, p1}, Lk7/e0$l$a;-><init>(Ll8/c;)V

    invoke-interface {v0, v1, p2}, Ll8/b;->a(Ll8/c;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
