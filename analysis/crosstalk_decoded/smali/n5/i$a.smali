.class Ln5/i$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk5/x;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln5/i;->f(Lk5/v;)Lk5/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic e:Ln5/i;


# direct methods
.method constructor <init>(Ln5/i;)V
    .locals 0

    iput-object p1, p0, Ln5/i$a;->e:Ln5/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public c(Lk5/e;Lr5/a;)Lk5/w;
    .locals 0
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

    move-result-object p1

    const-class p2, Ljava/lang/Number;

    if-ne p1, p2, :cond_0

    iget-object p1, p0, Ln5/i$a;->e:Ln5/i;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method
