.class public final Lr3/xb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr3/ob;


# instance fields
.field private final a:Lr3/f8;

.field private b:Lr3/ja;


# direct methods
.method private constructor <init>(Lr3/f8;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p2, Lr3/ja;

    invoke-direct {p2}, Lr3/ja;-><init>()V

    iput-object p2, p0, Lr3/xb;->b:Lr3/ja;

    iput-object p1, p0, Lr3/xb;->a:Lr3/f8;

    invoke-static {}, Lr3/jc;->a()Lr3/jc;

    return-void
.end method

.method public static e(Lr3/f8;)Lr3/ob;
    .locals 2

    new-instance v0, Lr3/xb;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lr3/xb;-><init>(Lr3/f8;I)V

    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lr3/xb;->a:Lr3/f8;

    invoke-virtual {v0}, Lr3/f8;->f()Lr3/h8;

    move-result-object v0

    invoke-virtual {v0}, Lr3/h8;->c()Lr3/ma;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lr3/ma;->k()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lr3/g5;->b(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Lr3/ma;->k()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lb3/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0

    :cond_0
    const-string v0, "NA"

    return-object v0
.end method

.method public final b(Lr3/e8;)Lr3/ob;
    .locals 1

    iget-object v0, p0, Lr3/xb;->a:Lr3/f8;

    invoke-virtual {v0, p1}, Lr3/f8;->c(Lr3/e8;)Lr3/f8;

    return-object p0
.end method

.method public final c(Lr3/ja;)Lr3/ob;
    .locals 0

    iput-object p1, p0, Lr3/xb;->b:Lr3/ja;

    return-object p0
.end method

.method public final d(IZ)[B
    .locals 2

    xor-int/lit8 p2, p1, 0x1

    iget-object v0, p0, Lr3/xb;->b:Lr3/ja;

    const/4 v1, 0x1

    if-eq v1, p2, :cond_0

    const/4 p2, 0x0

    goto :goto_0

    :cond_0
    const/4 p2, 0x1

    :goto_0
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {v0, p2}, Lr3/ja;->f(Ljava/lang/Boolean;)Lr3/ja;

    iget-object p2, p0, Lr3/xb;->b:Lr3/ja;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p2, v0}, Lr3/ja;->e(Ljava/lang/Boolean;)Lr3/ja;

    iget-object p2, p0, Lr3/xb;->a:Lr3/f8;

    iget-object v0, p0, Lr3/xb;->b:Lr3/ja;

    invoke-virtual {v0}, Lr3/ja;->m()Lr3/ma;

    move-result-object v0

    invoke-virtual {p2, v0}, Lr3/f8;->e(Lr3/ma;)Lr3/f8;

    :try_start_0
    invoke-static {}, Lr3/jc;->a()Lr3/jc;

    if-nez p1, :cond_1

    iget-object p1, p0, Lr3/xb;->a:Lr3/f8;

    invoke-virtual {p1}, Lr3/f8;->f()Lr3/h8;

    move-result-object p1

    new-instance p2, Lg5/d;

    invoke-direct {p2}, Lg5/d;-><init>()V

    sget-object v0, Lr3/m6;->a:Lf5/a;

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
    iget-object p1, p0, Lr3/xb;->a:Lr3/f8;

    invoke-virtual {p1}, Lr3/f8;->f()Lr3/h8;

    move-result-object p1

    new-instance p2, Lr3/n;

    invoke-direct {p2}, Lr3/n;-><init>()V

    sget-object v0, Lr3/m6;->a:Lf5/a;

    invoke-interface {v0, p2}, Lf5/a;->a(Lf5/b;)V

    invoke-virtual {p2}, Lr3/n;->b()Lr3/o;

    move-result-object p2

    invoke-virtual {p2, p1}, Lr3/o;->a(Ljava/lang/Object;)[B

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
