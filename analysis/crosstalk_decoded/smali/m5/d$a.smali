.class Lm5/d$a;
.super Lk5/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm5/d;->c(Lk5/e;Lr5/a;)Lk5/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lk5/w<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private a:Lk5/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk5/w<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic b:Z

.field final synthetic c:Z

.field final synthetic d:Lk5/e;

.field final synthetic e:Lr5/a;

.field final synthetic f:Lm5/d;


# direct methods
.method constructor <init>(Lm5/d;ZZLk5/e;Lr5/a;)V
    .locals 0

    iput-object p1, p0, Lm5/d$a;->f:Lm5/d;

    iput-boolean p2, p0, Lm5/d$a;->b:Z

    iput-boolean p3, p0, Lm5/d$a;->c:Z

    iput-object p4, p0, Lm5/d$a;->d:Lk5/e;

    iput-object p5, p0, Lm5/d$a;->e:Lr5/a;

    invoke-direct {p0}, Lk5/w;-><init>()V

    return-void
.end method

.method private e()Lk5/w;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lk5/w<",
            "TT;>;"
        }
    .end annotation

    iget-object v0, p0, Lm5/d$a;->a:Lk5/w;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lm5/d$a;->d:Lk5/e;

    iget-object v1, p0, Lm5/d$a;->f:Lm5/d;

    iget-object v2, p0, Lm5/d$a;->e:Lr5/a;

    invoke-virtual {v0, v1, v2}, Lk5/e;->m(Lk5/x;Lr5/a;)Lk5/w;

    move-result-object v0

    iput-object v0, p0, Lm5/d$a;->a:Lk5/w;

    :goto_0
    return-object v0
.end method


# virtual methods
.method public b(Ls5/a;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls5/a;",
            ")TT;"
        }
    .end annotation

    iget-boolean v0, p0, Lm5/d$a;->b:Z

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Ls5/a;->a0()V

    const/4 p1, 0x0

    return-object p1

    :cond_0
    invoke-direct {p0}, Lm5/d$a;->e()Lk5/w;

    move-result-object v0

    invoke-virtual {v0, p1}, Lk5/w;->b(Ls5/a;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public d(Ls5/c;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls5/c;",
            "TT;)V"
        }
    .end annotation

    iget-boolean v0, p0, Lm5/d$a;->c:Z

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Ls5/c;->y()Ls5/c;

    return-void

    :cond_0
    invoke-direct {p0}, Lm5/d$a;->e()Lk5/w;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lk5/w;->d(Ls5/c;Ljava/lang/Object;)V

    return-void
.end method
