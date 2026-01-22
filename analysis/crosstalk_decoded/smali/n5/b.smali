.class public final Ln5/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk5/x;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ln5/b$a;
    }
.end annotation


# instance fields
.field private final e:Lm5/c;


# direct methods
.method public constructor <init>(Lm5/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln5/b;->e:Lm5/c;

    return-void
.end method


# virtual methods
.method public c(Lk5/e;Lr5/a;)Lk5/w;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lk5/e;",
            "Lr5/a<",
            "TT;>;)",
            "Lk5/w<",
            "TT;>;"
        }
    .end annotation

    invoke-virtual {p2}, Lr5/a;->d()Ljava/lang/reflect/Type;

    move-result-object v0

    invoke-virtual {p2}, Lr5/a;->c()Ljava/lang/Class;

    move-result-object v1

    const-class v2, Ljava/util/Collection;

    invoke-virtual {v2, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v2

    if-nez v2, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    invoke-static {v0, v1}, Lm5/b;->h(Ljava/lang/reflect/Type;Ljava/lang/Class;)Ljava/lang/reflect/Type;

    move-result-object v0

    invoke-static {v0}, Lr5/a;->b(Ljava/lang/reflect/Type;)Lr5/a;

    move-result-object v1

    invoke-virtual {p1, v1}, Lk5/e;->l(Lr5/a;)Lk5/w;

    move-result-object v1

    iget-object v2, p0, Ln5/b;->e:Lm5/c;

    invoke-virtual {v2, p2}, Lm5/c;->b(Lr5/a;)Lm5/i;

    move-result-object p2

    new-instance v2, Ln5/b$a;

    invoke-direct {v2, p1, v0, v1, p2}, Ln5/b$a;-><init>(Lk5/e;Ljava/lang/reflect/Type;Lk5/w;Lm5/i;)V

    return-object v2
.end method
