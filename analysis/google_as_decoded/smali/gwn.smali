.class public final Lgwn;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ledl;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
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


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lnfm;

    .line 2
    .line 3
    const-string p0, "flags"

    .line 4
    .line 5
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance p0, Lgvy;

    .line 9
    .line 10
    iget-object v0, p1, Lnfm;->a:Ljava/lang/String;

    .line 11
    .line 12
    const-string v1, "appBlocklist(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    new-array v1, v1, [C

    .line 19
    .line 20
    const/16 v2, 0x2c

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    aput-char v2, v1, v3

    .line 24
    .line 25
    invoke-static {v0, v1}, Logy;->N(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Lhgz;->D(Ljava/util/Collection;)Llhz;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iget-wide v2, p1, Lnfm;->f:J

    .line 34
    .line 35
    long-to-int v2, v2

    .line 36
    iget-boolean v3, p1, Lnfm;->e:Z

    .line 37
    .line 38
    iget-boolean v4, p1, Lnfm;->d:Z

    .line 39
    .line 40
    iget-boolean v5, p1, Lnfm;->c:Z

    .line 41
    .line 42
    iget-boolean v6, p1, Lnfm;->b:Z

    .line 43
    .line 44
    move-object v0, p0

    .line 45
    invoke-direct/range {v0 .. v6}, Lgvy;-><init>(Llhz;IZZZZ)V

    .line 46
    .line 47
    .line 48
    return-object p0
    .line 49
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
