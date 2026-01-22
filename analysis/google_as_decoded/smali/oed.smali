.class public final Loed;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Loem;


# instance fields
.field private final a:Loft;

.field private final b:Loem;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 2
    sget-object v0, Loek;->b:Loej;

    sget-object v1, Lokc;->a:Lokc;

    invoke-direct {p0, v0, v1}, Loed;-><init>(Loem;Loft;)V

    return-void
.end method

.method public constructor <init>(Loem;Loft;)V
    .locals 1

    const-string v0, "baseKey"

    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Loed;->a:Loft;

    instance-of p2, p1, Loed;

    if-eqz p2, :cond_0

    check-cast p1, Loed;

    iget-object p1, p1, Loed;->b:Loem;

    :cond_0
    iput-object p1, p0, Loed;->b:Loem;

    return-void
.end method


# virtual methods
.method public final a(Loel;)Loel;
    .locals 0

    .line 1
    iget-object p0, p0, Loed;->a:Loft;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Loel;

    .line 8
    .line 9
    return-object p0
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final b(Loem;)Z
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eq p1, p0, :cond_1

    .line 7
    .line 8
    iget-object p0, p0, Loed;->b:Loem;

    .line 9
    .line 10
    if-ne p0, p1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0

    .line 15
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 16
    return p0
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
