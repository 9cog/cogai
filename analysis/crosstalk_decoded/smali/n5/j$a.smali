.class Ln5/j$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk5/x;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln5/j;->f(Lk5/v;)Lk5/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic e:Lk5/v;


# direct methods
.method constructor <init>(Lk5/v;)V
    .locals 0

    iput-object p1, p0, Ln5/j$a;->e:Lk5/v;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public c(Lk5/e;Lr5/a;)Lk5/w;
    .locals 2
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

    invoke-virtual {p2}, Lr5/a;->c()Ljava/lang/Class;

    move-result-object p2

    const-class v0, Ljava/lang/Object;

    const/4 v1, 0x0

    if-ne p2, v0, :cond_0

    new-instance p2, Ln5/j;

    iget-object v0, p0, Ln5/j$a;->e:Lk5/v;

    invoke-direct {p2, p1, v0, v1}, Ln5/j;-><init>(Lk5/e;Lk5/v;Ln5/j$a;)V

    return-object p2

    :cond_0
    return-object v1
.end method
