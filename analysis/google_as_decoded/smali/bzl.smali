.class public final synthetic Lbzl;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbqk;


# instance fields
.field public final synthetic a:Lbyt;


# direct methods
.method public synthetic constructor <init>(Lbyt;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbzl;->a:Lbyt;

    .line 5
    .line 6
    return-void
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


# virtual methods
.method public final a(Ldyw;)V
    .locals 2

    .line 1
    check-cast p1, Lbzm;

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lbzl;->a:Lbyt;

    .line 6
    .line 7
    iget-object p1, p1, Lbzm;->d:Ljcf;

    .line 8
    .line 9
    const-string v0, "event"

    .line 10
    .line 11
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    check-cast p0, Lbzb;

    .line 15
    .line 16
    iget-object v0, p0, Lbzb;->f:Lobx;

    .line 17
    .line 18
    invoke-interface {v0}, Lobx;->a()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljch;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v1, p0, Lbzb;->c:Lokh;

    .line 27
    .line 28
    invoke-interface {v0, v1, p1}, Ljch;->a(Lokh;Ljcf;)Lman;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    if-nez p1, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    sget-object v0, Lbzb;->a:Llph;

    .line 36
    .line 37
    const-string v1, "logger"

    .line 38
    .line 39
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object p0, p0, Lbzb;->e:Lmaq;

    .line 43
    .line 44
    const-string v1, "ScreenContextEvent"

    .line 45
    .line 46
    invoke-static {v0, p1, v1, p0}, Ldoz;->j(Llph;Lman;Ljava/lang/String;Lmaq;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    :goto_0
    return-void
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
