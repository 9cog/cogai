.class Lq5/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk5/x;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq5/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public c(Lk5/e;Lr5/a;)Lk5/w;
    .locals 1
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

    const-class p2, Ljava/sql/Date;

    const/4 v0, 0x0

    if-ne p1, p2, :cond_0

    new-instance p1, Lq5/a;

    invoke-direct {p1, v0}, Lq5/a;-><init>(Lq5/a$a;)V

    move-object v0, p1

    :cond_0
    return-object v0
.end method
