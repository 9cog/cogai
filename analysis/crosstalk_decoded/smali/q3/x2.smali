.class final Lq3/x2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le5/g;


# instance fields
.field private a:Z

.field private b:Z

.field private c:Le5/c;

.field private final d:Lq3/t2;


# direct methods
.method constructor <init>(Lq3/t2;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lq3/x2;->a:Z

    iput-boolean v0, p0, Lq3/x2;->b:Z

    iput-object p1, p0, Lq3/x2;->d:Lq3/t2;

    return-void
.end method

.method private final b()V
    .locals 2

    iget-boolean v0, p0, Lq3/x2;->a:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Lq3/x2;->a:Z

    return-void

    :cond_0
    new-instance v0, Le5/b;

    const-string v1, "Cannot encode a second value in the ValueEncoderContext"

    invoke-direct {v0, v1}, Le5/b;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method final a(Le5/c;Z)V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lq3/x2;->a:Z

    iput-object p1, p0, Lq3/x2;->c:Le5/c;

    iput-boolean p2, p0, Lq3/x2;->b:Z

    return-void
.end method

.method public final c(Ljava/lang/String;)Le5/g;
    .locals 3

    invoke-direct {p0}, Lq3/x2;->b()V

    iget-object v0, p0, Lq3/x2;->d:Lq3/t2;

    iget-object v1, p0, Lq3/x2;->c:Le5/c;

    iget-boolean v2, p0, Lq3/x2;->b:Z

    invoke-virtual {v0, v1, p1, v2}, Lq3/t2;->e(Le5/c;Ljava/lang/Object;Z)Le5/e;

    return-object p0
.end method

.method public final d(Z)Le5/g;
    .locals 3

    invoke-direct {p0}, Lq3/x2;->b()V

    iget-object v0, p0, Lq3/x2;->d:Lq3/t2;

    iget-object v1, p0, Lq3/x2;->c:Le5/c;

    iget-boolean v2, p0, Lq3/x2;->b:Z

    invoke-virtual {v0, v1, p1, v2}, Lq3/t2;->f(Le5/c;IZ)Lq3/t2;

    return-object p0
.end method
