.class final Lfek;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Lfet;


# direct methods
.method public constructor <init>(Lfet;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lfek;->a:Lfet;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Logp;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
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
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const-string v0, "instant(...)"

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lfek;->a:Lfet;

    .line 12
    .line 13
    new-instance p1, Leyi;

    .line 14
    .line 15
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v1, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, ""

    .line 23
    .line 24
    invoke-direct {p1, v0, v1}, Leyi;-><init>(Ljava/lang/String;Lj$/time/Instant;)V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lfet;->b:Leyk;

    .line 28
    .line 29
    sget-object p1, Lfen;->c:Lfen;

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lfet;->a(Lfen;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object p0, p0, Lfek;->a:Lfet;

    .line 36
    .line 37
    new-instance p1, Leyj;

    .line 38
    .line 39
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {v1, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {p1, v1}, Leyj;-><init>(Lj$/time/Instant;)V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, Lfet;->b:Leyk;

    .line 50
    .line 51
    :goto_0
    sget-object p0, Locn;->a:Locn;

    .line 52
    .line 53
    return-object p0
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
