.class public final Lfcf;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lned;


# direct methods
.method public static b(Landroid/content/Context;)Lcom/google/android/apps/miphone/aiai/echo/persistence/EchoDatabase;
    .locals 3

    .line 1
    invoke-static {p0}, Logo;->b(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "context"

    .line 5
    .line 6
    invoke-static {p0, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v0, "getApplicationContext(...)"

    .line 14
    .line 15
    invoke-static {p0, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-class v0, Lcom/google/android/apps/miphone/aiai/echo/persistence/EchoDatabase;

    .line 19
    .line 20
    const-string v1, "echo_db"

    .line 21
    .line 22
    invoke-static {p0, v0, v1}, Lxf;->f(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)Lagm;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const/4 v0, 0x1

    .line 27
    new-array v0, v0, [Laij;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    sget-object v2, Lfcu;->a:Laij;

    .line 31
    .line 32
    aput-object v2, v0, v1

    .line 33
    .line 34
    invoke-virtual {p0, v0}, Lagm;->b([Laij;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lagm;->c()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lagm;->a()Lagp;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    check-cast p0, Lcom/google/android/apps/miphone/aiai/echo/persistence/EchoDatabase;

    .line 45
    .line 46
    invoke-static {p0}, Logl;->V(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    return-object p0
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


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
    .line 3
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
