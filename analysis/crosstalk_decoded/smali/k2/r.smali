.class final Lk2/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li2/f;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Li2/f<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final a:Lk2/o;

.field private final b:Ljava/lang/String;

.field private final c:Li2/b;

.field private final d:Li2/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li2/e<",
            "TT;[B>;"
        }
    .end annotation
.end field

.field private final e:Lk2/s;


# direct methods
.method constructor <init>(Lk2/o;Ljava/lang/String;Li2/b;Li2/e;Lk2/s;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk2/o;",
            "Ljava/lang/String;",
            "Li2/b;",
            "Li2/e<",
            "TT;[B>;",
            "Lk2/s;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk2/r;->a:Lk2/o;

    iput-object p2, p0, Lk2/r;->b:Ljava/lang/String;

    iput-object p3, p0, Lk2/r;->c:Li2/b;

    iput-object p4, p0, Lk2/r;->d:Li2/e;

    iput-object p5, p0, Lk2/r;->e:Lk2/s;

    return-void
.end method

.method public static synthetic b(Ljava/lang/Exception;)V
    .locals 0

    invoke-static {p0}, Lk2/r;->c(Ljava/lang/Exception;)V

    return-void
.end method

.method private static synthetic c(Ljava/lang/Exception;)V
    .locals 0

    return-void
.end method


# virtual methods
.method public a(Li2/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li2/c<",
            "TT;>;)V"
        }
    .end annotation

    new-instance v0, Lk2/q;

    invoke-direct {v0}, Lk2/q;-><init>()V

    invoke-virtual {p0, p1, v0}, Lk2/r;->d(Li2/c;Li2/h;)V

    return-void
.end method

.method public d(Li2/c;Li2/h;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li2/c<",
            "TT;>;",
            "Li2/h;",
            ")V"
        }
    .end annotation

    iget-object v0, p0, Lk2/r;->e:Lk2/s;

    invoke-static {}, Lk2/n;->a()Lk2/n$a;

    move-result-object v1

    iget-object v2, p0, Lk2/r;->a:Lk2/o;

    invoke-virtual {v1, v2}, Lk2/n$a;->e(Lk2/o;)Lk2/n$a;

    move-result-object v1

    invoke-virtual {v1, p1}, Lk2/n$a;->c(Li2/c;)Lk2/n$a;

    move-result-object p1

    iget-object v1, p0, Lk2/r;->b:Ljava/lang/String;

    invoke-virtual {p1, v1}, Lk2/n$a;->f(Ljava/lang/String;)Lk2/n$a;

    move-result-object p1

    iget-object v1, p0, Lk2/r;->d:Li2/e;

    invoke-virtual {p1, v1}, Lk2/n$a;->d(Li2/e;)Lk2/n$a;

    move-result-object p1

    iget-object v1, p0, Lk2/r;->c:Li2/b;

    invoke-virtual {p1, v1}, Lk2/n$a;->b(Li2/b;)Lk2/n$a;

    move-result-object p1

    invoke-virtual {p1}, Lk2/n$a;->a()Lk2/n;

    move-result-object p1

    invoke-interface {v0, p1, p2}, Lk2/s;->a(Lk2/n;Li2/h;)V

    return-void
.end method
