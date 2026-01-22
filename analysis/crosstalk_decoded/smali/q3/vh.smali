.class public final Lq3/vh;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq3/gh;


# instance fields
.field private final a:Lq3/fd;

.field private b:Lq3/cg;

.field private final c:I


# direct methods
.method private constructor <init>(Lq3/fd;I)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lq3/cg;

    invoke-direct {v0}, Lq3/cg;-><init>()V

    iput-object v0, p0, Lq3/vh;->b:Lq3/cg;

    iput-object p1, p0, Lq3/vh;->a:Lq3/fd;

    invoke-static {}, Lq3/ei;->a()Lq3/ei;

    iput p2, p0, Lq3/vh;->c:I

    return-void
.end method

.method public static e(Lq3/fd;)Lq3/gh;
    .locals 2

    new-instance v0, Lq3/vh;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lq3/vh;-><init>(Lq3/fd;I)V

    return-object v0
.end method

.method public static f(Lq3/fd;I)Lq3/gh;
    .locals 1

    new-instance p1, Lq3/vh;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, Lq3/vh;-><init>(Lq3/fd;I)V

    return-object p1
.end method


# virtual methods
.method public final a(Lq3/ed;)Lq3/gh;
    .locals 1

    iget-object v0, p0, Lq3/vh;->a:Lq3/fd;

    invoke-virtual {v0, p1}, Lq3/fd;->f(Lq3/ed;)Lq3/fd;

    return-object p0
.end method

.method public final b(Lq3/cg;)Lq3/gh;
    .locals 0

    iput-object p1, p0, Lq3/vh;->b:Lq3/cg;

    return-object p0
.end method

.method public final c()Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lq3/vh;->a:Lq3/fd;

    invoke-virtual {v0}, Lq3/fd;->j()Lq3/hd;

    move-result-object v0

    invoke-virtual {v0}, Lq3/hd;->g()Lq3/eg;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lq3/eg;->k()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lq3/x;->b(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Lq3/eg;->k()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lb3/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0

    :cond_0
    const-string v0, "NA"

    return-object v0
.end method

.method public final d(IZ)[B
    .locals 2

    xor-int/lit8 p2, p1, 0x1

    iget-object v0, p0, Lq3/vh;->b:Lq3/cg;

    const/4 v1, 0x1

    if-eq v1, p2, :cond_0

    const/4 p2, 0x0

    goto :goto_0

    :cond_0
    const/4 p2, 0x1

    :goto_0
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {v0, p2}, Lq3/cg;->f(Ljava/lang/Boolean;)Lq3/cg;

    iget-object p2, p0, Lq3/vh;->b:Lq3/cg;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p2, v0}, Lq3/cg;->e(Ljava/lang/Boolean;)Lq3/cg;

    iget-object p2, p0, Lq3/vh;->a:Lq3/fd;

    iget-object v0, p0, Lq3/vh;->b:Lq3/cg;

    invoke-virtual {v0}, Lq3/cg;->m()Lq3/eg;

    move-result-object v0

    invoke-virtual {p2, v0}, Lq3/fd;->i(Lq3/eg;)Lq3/fd;

    :try_start_0
    invoke-static {}, Lq3/ei;->a()Lq3/ei;

    if-nez p1, :cond_1

    iget-object p1, p0, Lq3/vh;->a:Lq3/fd;

    invoke-virtual {p1}, Lq3/fd;->j()Lq3/hd;

    move-result-object p1

    new-instance p2, Lg5/d;

    invoke-direct {p2}, Lg5/d;-><init>()V

    sget-object v0, Lq3/bb;->a:Lf5/a;

    invoke-virtual {p2, v0}, Lg5/d;->j(Lf5/a;)Lg5/d;

    move-result-object p2

    invoke-virtual {p2, v1}, Lg5/d;->k(Z)Lg5/d;

    move-result-object p2

    invoke-virtual {p2}, Lg5/d;->i()Le5/a;

    move-result-object p2

    invoke-interface {p2, p1}, Le5/a;->b(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "utf-8"

    invoke-virtual {p1, p2}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p1

    return-object p1

    :cond_1
    iget-object p1, p0, Lq3/vh;->a:Lq3/fd;

    invoke-virtual {p1}, Lq3/fd;->j()Lq3/hd;

    move-result-object p1

    new-instance p2, Lq3/v2;

    invoke-direct {p2}, Lq3/v2;-><init>()V

    sget-object v0, Lq3/bb;->a:Lf5/a;

    invoke-interface {v0, p2}, Lf5/a;->a(Lf5/b;)V

    invoke-virtual {p2}, Lq3/v2;->b()Lq3/w2;

    move-result-object p2

    invoke-virtual {p2, p1}, Lq3/w2;->a(Ljava/lang/Object;)[B

    move-result-object p1
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    new-instance p2, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Failed to covert logging to UTF-8 byte array"

    invoke-direct {p2, v0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2
.end method

.method public final zza()I
    .locals 1

    iget v0, p0, Lq3/vh;->c:I

    return v0
.end method
