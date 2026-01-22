.class final Lfjg;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Lj$/time/Instant;

.field final synthetic b:Logw;


# direct methods
.method public constructor <init>(Lj$/time/Instant;Logw;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lfjg;->a:Lj$/time/Instant;

    .line 2
    .line 3
    iput-object p2, p0, Lfjg;->b:Logw;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Logp;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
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
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lewl;

    .line 2
    .line 3
    const-string v0, "it"

    .line 4
    .line 5
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Lewq;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    check-cast p1, Lewq;

    .line 14
    .line 15
    iget-object v0, p1, Lewq;->g:Lj$/time/Instant;

    .line 16
    .line 17
    iget-object v2, p0, Lfjg;->a:Lj$/time/Instant;

    .line 18
    .line 19
    invoke-virtual {v0, v2}, Lj$/time/Instant;->compareTo(Lj$/time/Instant;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-gez v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p1, Lewq;->f:Lewz;

    .line 26
    .line 27
    sget-object v2, Lewz;->b:Lewz;

    .line 28
    .line 29
    if-ne v0, v2, :cond_0

    .line 30
    .line 31
    iget-object v0, p1, Lewq;->b:Lewi;

    .line 32
    .line 33
    iget-object v0, v0, Lewi;->a:Levx;

    .line 34
    .line 35
    sget-object v2, Levx;->g:Levx;

    .line 36
    .line 37
    if-ne v0, v2, :cond_0

    .line 38
    .line 39
    iget-object p0, p0, Lfjg;->b:Logw;

    .line 40
    .line 41
    iget-object p0, p0, Logw;->a:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p0, Ljava/util/Set;

    .line 44
    .line 45
    iget-object p1, p1, Lewq;->b:Lewi;

    .line 46
    .line 47
    invoke-static {p1}, Lfjk;->i(Lewi;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    if-nez p0, :cond_0

    .line 56
    .line 57
    const/4 v1, 0x1

    .line 58
    :cond_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
