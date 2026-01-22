.class public final Ldpz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Liyw;


# instance fields
.field public final a:Lico;

.field private final b:Lizb;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lico;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1, v1}, Lico;-><init>([B[C)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Ldpz;->a:Lico;

    .line 11
    .line 12
    sget-object v0, Ldps;->a:Ldps;

    .line 13
    .line 14
    iput-object v0, p0, Ldpz;->b:Lizb;

    .line 15
    .line 16
    return-void
    .line 17
    .line 18
.end method


# virtual methods
.method public final a(Liyx;)Liyt;
    .locals 2

    .line 1
    iget-object v0, p1, Liyx;->c:Ljava/lang/Class;

    .line 2
    .line 3
    const-class v1, Ldpu;

    .line 4
    .line 5
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    new-instance p1, Ldpy;

    .line 12
    .line 13
    invoke-direct {p1, p0}, Ldpy;-><init>(Ldpz;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-class v1, Ldpt;

    .line 18
    .line 19
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    new-instance p1, Ldpx;

    .line 26
    .line 27
    invoke-direct {p1, p0}, Ldpx;-><init>(Ldpz;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-object p1

    .line 31
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 32
    .line 33
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const-string v0, "not supported: "

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final synthetic b(Liyx;)Liyt;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lhie;->o(Liyw;Liyx;)Liyt;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
    .line 6
    .line 7
    .line 8
    .line 9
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

.method public final c()Lizb;
    .locals 0

    .line 1
    iget-object p0, p0, Ldpz;->b:Lizb;

    .line 2
    .line 3
    return-object p0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
