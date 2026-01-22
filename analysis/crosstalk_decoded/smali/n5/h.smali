.class public final Ln5/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk5/x;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ln5/h$a;
    }
.end annotation


# instance fields
.field private final e:Lm5/c;

.field final f:Z


# direct methods
.method public constructor <init>(Lm5/c;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln5/h;->e:Lm5/c;

    iput-boolean p2, p0, Ln5/h;->f:Z

    return-void
.end method

.method private a(Lk5/e;Ljava/lang/reflect/Type;)Lk5/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk5/e;",
            "Ljava/lang/reflect/Type;",
            ")",
            "Lk5/w<",
            "*>;"
        }
    .end annotation

    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    if-eq p2, v0, :cond_1

    const-class v0, Ljava/lang/Boolean;

    if-ne p2, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p2}, Lr5/a;->b(Ljava/lang/reflect/Type;)Lr5/a;

    move-result-object p2

    invoke-virtual {p1, p2}, Lk5/e;->l(Lr5/a;)Lk5/w;

    move-result-object p1

    goto :goto_1

    :cond_1
    :goto_0
    sget-object p1, Ln5/o;->f:Lk5/w;

    :goto_1
    return-object p1
.end method


# virtual methods
.method public c(Lk5/e;Lr5/a;)Lk5/w;
    .locals 11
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

    const-class v2, Ljava/util/Map;

    invoke-virtual {v2, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v2

    if-nez v2, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    invoke-static {v0, v1}, Lm5/b;->j(Ljava/lang/reflect/Type;Ljava/lang/Class;)[Ljava/lang/reflect/Type;

    move-result-object v0

    const/4 v1, 0x0

    aget-object v2, v0, v1

    invoke-direct {p0, p1, v2}, Ln5/h;->a(Lk5/e;Ljava/lang/reflect/Type;)Lk5/w;

    move-result-object v7

    const/4 v2, 0x1

    aget-object v3, v0, v2

    invoke-static {v3}, Lr5/a;->b(Ljava/lang/reflect/Type;)Lr5/a;

    move-result-object v3

    invoke-virtual {p1, v3}, Lk5/e;->l(Lr5/a;)Lk5/w;

    move-result-object v9

    iget-object v3, p0, Ln5/h;->e:Lm5/c;

    invoke-virtual {v3, p2}, Lm5/c;->b(Lr5/a;)Lm5/i;

    move-result-object v10

    new-instance p2, Ln5/h$a;

    aget-object v6, v0, v1

    aget-object v8, v0, v2

    move-object v3, p2

    move-object v4, p0

    move-object v5, p1

    invoke-direct/range {v3 .. v10}, Ln5/h$a;-><init>(Ln5/h;Lk5/e;Ljava/lang/reflect/Type;Lk5/w;Ljava/lang/reflect/Type;Lk5/w;Lm5/i;)V

    return-object p2
.end method
